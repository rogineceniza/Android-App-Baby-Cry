package com.thesis.babycryapp.data.remote

import android.content.Context
import com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAccountCredential
import com.google.api.client.http.FileContent
import com.google.api.client.http.javanet.NetHttpTransport
import com.google.api.client.json.gson.GsonFactory
import com.google.api.services.drive.Drive
import com.google.api.services.drive.DriveScopes
import com.google.api.services.drive.model.File
import com.google.api.services.drive.model.Permission
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import timber.log.Timber
import java.io.ByteArrayInputStream
import java.io.InputStream
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GoogleDriveHelper @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        const val FOLDER_NAME = "BabyCry_Research"
        const val APP_NAME = "BabyCry Research App"
        val SCOPES = listOf(DriveScopes.DRIVE_FILE)
    }

    private var driveService: Drive? = null
    private var cachedFolderId: String? = null

    fun initialize(accountName: String) {
        val credential = GoogleAccountCredential.usingOAuth2(context, SCOPES).apply {
            selectedAccountName = accountName
        }
        driveService = Drive.Builder(
            NetHttpTransport(),
            GsonFactory.getDefaultInstance(),
            credential
        ).setApplicationName(APP_NAME).build()
        Timber.d("Drive service initialized for: $accountName")
    }

    fun isInitialized() = driveService != null

    /**
     * Gets or creates the BabyCry_Research folder in the user's Drive.
     * Returns the folder ID.
     */
    suspend fun getOrCreateResearchFolder(): String = withContext(Dispatchers.IO) {
        cachedFolderId?.let { return@withContext it }

        val service = driveService ?: throw IllegalStateException("Drive not initialized")

        // Search for existing folder
        val result = service.files().list()
            .setQ("name='$FOLDER_NAME' and mimeType='application/vnd.google-apps.folder' and trashed=false")
            .setFields("files(id, name)")
            .execute()

        val existingFolder = result.files?.firstOrNull()
        if (existingFolder != null) {
            Timber.d("Found existing folder: ${existingFolder.id}")
            cachedFolderId = existingFolder.id
            return@withContext existingFolder.id
        }

        // Create new folder
        val folderMetadata = File().apply {
            name = FOLDER_NAME
            mimeType = "application/vnd.google-apps.folder"
        }
        val folder = service.files().create(folderMetadata)
            .setFields("id")
            .execute()

        Timber.d("Created new folder: ${folder.id}")
        cachedFolderId = folder.id
        folder.id
    }

    /**
     * Uploads a WAV file to the research folder.
     * Returns the Drive file ID.
     */
    suspend fun uploadWavFile(
        folderId: String,
        fileName: String,
        localFile: java.io.File
    ): String = withContext(Dispatchers.IO) {
        val service = driveService ?: throw IllegalStateException("Drive not initialized")

        val fileMetadata = File().apply {
            name = fileName
            parents = listOf(folderId)
        }
        val mediaContent = FileContent("audio/wav", localFile)

        val uploadedFile = service.files().create(fileMetadata, mediaContent)
            .setFields("id, name, size")
            .execute()

        Timber.d("Uploaded WAV: ${uploadedFile.name} (${uploadedFile.size} bytes)")
        uploadedFile.id
    }

    /**
     * Uploads a JSON metadata file to the research folder.
     * Returns the Drive file ID.
     */
    suspend fun uploadMetadataJson(
        folderId: String,
        fileName: String,
        jsonContent: String
    ): String = withContext(Dispatchers.IO) {
        val service = driveService ?: throw IllegalStateException("Drive not initialized")

        val fileMetadata = File().apply {
            name = fileName
            parents = listOf(folderId)
        }
        val inputStream: InputStream = ByteArrayInputStream(jsonContent.toByteArray(Charsets.UTF_8))
        val mediaContent = com.google.api.client.http.InputStreamContent("application/json", inputStream)

        val uploadedFile = service.files().create(fileMetadata, mediaContent)
            .setFields("id, name")
            .execute()

        Timber.d("Uploaded metadata JSON: ${uploadedFile.name}")
        uploadedFile.id
    }

    /**
     * Checks if the research folder has been shared with the given email.
     */
    suspend fun isFolderSharedWith(folderId: String, email: String): Boolean = withContext(Dispatchers.IO) {
        try {
            val service = driveService ?: return@withContext false
            val permissions = service.permissions().list(folderId)
                .setFields("permissions(emailAddress,role)")
                .execute()

            permissions.permissions?.any { perm ->
                perm.emailAddress?.equals(email, ignoreCase = true) == true &&
                        perm.role in listOf("writer", "owner", "reader")
            } ?: false
        } catch (e: Exception) {
            Timber.e(e, "Error checking folder sharing")
            false
        }
    }

    /**
     * Shares the folder with the research email (requires drive scope, not drive.file).
     * For thesis testing mode, this may fail if using drive.file scope only.
     */
    suspend fun shareFolderWithResearcher(folderId: String, researchEmail: String): Boolean =
        withContext(Dispatchers.IO) {
            try {
                val service = driveService ?: return@withContext false
                val permission = Permission().apply {
                    type = "user"
                    role = "writer"
                    emailAddress = researchEmail
                }
                service.permissions().create(folderId, permission)
                    .setSendNotificationEmail(true)
                    .execute()
                Timber.d("Folder shared with: $researchEmail")
                true
            } catch (e: Exception) {
                Timber.e(e, "Error sharing folder - user may need to share manually")
                false
            }
        }

    fun getFolderDeepLink(folderId: String) =
        "https://drive.google.com/drive/folders/$folderId"

    fun clearCache() {
        cachedFolderId = null
        driveService = null
    }
}
