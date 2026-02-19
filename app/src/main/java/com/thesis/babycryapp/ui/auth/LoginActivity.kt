package com.thesis.babycryapp.ui.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.android.gms.common.api.Scope
import com.google.api.services.drive.DriveScopes
import com.thesis.babycryapp.R
import com.thesis.babycryapp.data.remote.GoogleDriveHelper
import com.thesis.babycryapp.databinding.ActivityLoginBinding
import com.thesis.babycryapp.ui.main.MainActivity
import com.thesis.babycryapp.worker.UploadWorker
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var googleSignInClient: GoogleSignInClient

    @Inject
    lateinit var driveHelper: GoogleDriveHelper

    private val signInLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        try {
            val account = task.getResult(ApiException::class.java)
            handleSignInSuccess(account)
        } catch (e: ApiException) {
            Timber.e(e, "Google Sign-In failed: ${e.statusCode}")
            showError("Sign-in failed. Please try again.")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)

        // Check if already signed in
        val existingAccount = GoogleSignIn.getLastSignedInAccount(this)
        if (existingAccount != null && hasRequiredScopes(existingAccount)) {
            navigateToMain()
            return
        }

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupGoogleSignIn()
        setupUI()
    }

    private fun setupGoogleSignIn() {
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestEmail()
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestScopes(Scope(DriveScopes.DRIVE_FILE))
            .build()
        googleSignInClient = GoogleSignIn.getClient(this, gso)
    }

    private fun setupUI() {
        binding.btnSignIn.setOnClickListener {
            binding.progressBar.visibility = View.VISIBLE
            binding.btnSignIn.isEnabled = false
            signInLauncher.launch(googleSignInClient.signInIntent)
        }
    }

    private fun handleSignInSuccess(account: GoogleSignInAccount) {
        binding.progressBar.visibility = View.VISIBLE
        binding.tvStatus.text = "Setting up your research folder..."

        lifecycleScope.launch {
            try {
                driveHelper.initialize(account.email ?: "")
                val folderId = driveHelper.getOrCreateResearchFolder()
                Timber.d("Research folder ready: $folderId")

                // Start periodic upload worker
                UploadWorker.enqueuePeriodicUpload(applicationContext)

                navigateToMain()
            } catch (e: Exception) {
                Timber.e(e, "Setup failed")
                showError("Failed to set up Drive folder. Check your internet connection.")
                binding.progressBar.visibility = View.GONE
                binding.btnSignIn.isEnabled = true
            }
        }
    }

    private fun hasRequiredScopes(account: GoogleSignInAccount): Boolean {
        return GoogleSignIn.hasPermissions(account, Scope(DriveScopes.DRIVE_FILE))
    }

    private fun navigateToMain() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    private fun showError(message: String) {
        binding.tvStatus.text = message
        binding.tvStatus.setTextColor(getColor(R.color.error_red))
    }
}
