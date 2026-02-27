package com.thesis.babycryapp.ui.annotation

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.thesis.babycryapp.data.local.CryType
import com.thesis.babycryapp.databinding.ActivityAnnotationBinding
import com.thesis.babycryapp.ui.main.MainActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import timber.log.Timber
import java.io.File

@AndroidEntryPoint
class AnnotationActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_CRY_ID = "cry_id"
    }

    private lateinit var binding: ActivityAnnotationBinding
    private val viewModel: AnnotationViewModel by viewModels()
    private var mediaPlayer: MediaPlayer? = null
    private var isPlaying = false
    private var cryId: String = ""
    private var hasLoaded = false       // guard: load recording info only once
    private var labelSelected = false   // tracks whether the user has picked a label

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAnnotationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        cryId = intent.getStringExtra(EXTRA_CRY_ID) ?: run { finish(); return }

        setupToolbar()
        loadRecordingOnce()
        setupAnnotationButtons()
        setupCustomDescriptionField()
        setupPlayback()
        setupUploadButton()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener { navigateToMain() }
    }

    /** Load recording info exactly once — avoids re-triggering UI on every state update */
    private fun loadRecordingOnce() {
        lifecycleScope.launch {
            viewModel.loadRecording(cryId)
            viewModel.recording.collect { recording ->
                recording ?: return@collect
                if (!hasLoaded) {
                    hasLoaded = true
                    binding.tvTimestamp.text  = viewModel.formatTimestamp(recording.timestamp)
                    binding.tvDuration.text   = "Duration: ${"%.1f".format(recording.durationSeconds)}s"
                    binding.tvNoiseLevel.text = "Background noise: ${"%.0f".format(recording.backgroundNoiseDb)} dB"
                    binding.tvUploadStatus.text = "Upload: ${recording.uploadStatus.name}"

                    // Restore existing annotation highlight if any
                    recording.annotation?.let { type ->
                        highlightSelectedButton(type)
                        markLabelSelected(type.displayName)
                    }
                    val customNote = recording.customNote?.takeIf { it.isNotBlank() }
                    if (customNote != null) {
                        binding.etCustomAnnotation.setText(customNote)
                        markLabelSelected(customNote)
                    }

                    // Enable play if file exists
                    val file = File(recording.filePath)
                    binding.btnPlay.isEnabled = file.exists()
                    if (!file.exists()) binding.btnPlay.text = "⚠ File not found"
                }
            }
        }
    }

    // ─── Annotation Buttons ────────────────────────────────────────────────────

    private fun setupAnnotationButtons() {
        mapOf(
            binding.btnHunger     to CryType.HUNGER,
            binding.btnSleepy     to CryType.SLEEPY,
            binding.btnPain       to CryType.PAIN,
            binding.btnDiscomfort to CryType.DISCOMFORT,
            binding.btnGas        to CryType.GAS,
            binding.btnUnknown    to CryType.UNKNOWN
        ).forEach { (button, type) ->
            button.setOnClickListener {
                highlightSelectedButton(type)
                markLabelSelected(type.displayName)
                // Clear any custom text so the type label wins
                binding.etCustomAnnotation.text?.clear()
                lifecycleScope.launch {
                    viewModel.saveAnnotation(cryId, type, null)
                }
            }
        }
    }

    // ─── Custom Description Field ──────────────────────────────────────────────

    private fun setupCustomDescriptionField() {
        // Enable Save button only while there is text in the field
        binding.etCustomAnnotation.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val hasText = !s.isNullOrBlank()
                binding.btnSaveCustom.isEnabled = hasText
                binding.tvCustomHint.text = when {
                    hasText -> "✅ Ready — tap Save to confirm."
                    else    -> "✏️  Type above, then tap Save."
                }
            }
        })

        binding.btnSaveCustom.setOnClickListener {
            val text = binding.etCustomAnnotation.text.toString().trim()
            if (text.isEmpty()) {
                binding.etCustomAnnotation.error = "Please enter a description"
                return@setOnClickListener
            }
            // Lock the button so it can't be tapped twice
            binding.btnSaveCustom.isEnabled = false
            binding.btnSaveCustom.text = "✅ Saved!"
            binding.tvCustomHint.text = "Description saved."

            // Deselect the cry-type buttons (custom note overrides them)
            resetCryTypeButtons()
            markLabelSelected(text)

            lifecycleScope.launch {
                viewModel.saveAnnotation(cryId, CryType.UNKNOWN, text)
            }
        }
    }

    private fun resetCryTypeButtons() {
        listOf(
            binding.btnHunger, binding.btnSleepy, binding.btnPain,
            binding.btnDiscomfort, binding.btnGas, binding.btnUnknown
        ).forEach { it.alpha = 1.0f }  // restore full opacity (no type highlighted)
    }

    private fun highlightSelectedButton(type: CryType) {
        // Dim all, then highlight the chosen one
        listOf(
            binding.btnHunger, binding.btnSleepy, binding.btnPain,
            binding.btnDiscomfort, binding.btnGas, binding.btnUnknown
        ).forEach { it.alpha = 0.4f }
        when (type) {
            CryType.HUNGER     -> binding.btnHunger
            CryType.SLEEPY     -> binding.btnSleepy
            CryType.PAIN       -> binding.btnPain
            CryType.DISCOMFORT -> binding.btnDiscomfort
            CryType.GAS        -> binding.btnGas
            CryType.UNKNOWN    -> binding.btnUnknown
        }.alpha = 1.0f
    }

    /**
     * Called whenever a valid label is set (type button OR custom text saved).
     * - Shows the green "Labeled: …" banner
     * - Hides the orange warning banner
     * - Enables the Upload button
     */
    private fun markLabelSelected(label: String) {
        labelSelected = true
        binding.tvCurrentLabel.text = "✅ Labeled: $label"
        binding.tvCurrentLabel.visibility = View.VISIBLE
        binding.bannerLabelRequired.visibility = View.GONE
        binding.btnUploadNow.isEnabled = true
        binding.btnUploadNow.text = "☁ Upload to Drive"
    }

    // ─── Upload Button ─────────────────────────────────────────────────────────

    private fun setupUploadButton() {
        // btnUploadNow starts disabled in XML — only enabled by markLabelSelected()
        binding.btnUploadNow.setOnClickListener {
            if (!labelSelected) {
                Toast.makeText(this, "Please label this cry first!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            binding.btnUploadNow.isEnabled = false
            binding.btnUploadNow.text = "Uploading…"
            binding.tvUploadStatus.text = "Upload: Uploading to Drive…"

            lifecycleScope.launch {
                val success = viewModel.uploadNow(cryId)
                // Guard: activity may be finishing/destroyed by the time the coroutine resumes
                if (isFinishing || isDestroyed) return@launch
                if (success) {
                    // Show a clear success popup so the user knows the upload worked
                    androidx.appcompat.app.AlertDialog.Builder(this@AnnotationActivity)
                        .setTitle("✅ Uploaded!")
                        .setMessage("Your recording has been successfully uploaded to Google Drive. Thank you for contributing to the research!")
                        .setCancelable(false)
                        .setPositiveButton("Done") { dialog, _ ->
                            dialog.dismiss()
                            if (!isFinishing && !isDestroyed) navigateToMain()
                        }
                        .show()
                } else {
                    binding.tvUploadStatus.text = "Upload: ⚠ Failed — will retry later"
                    binding.btnUploadNow.isEnabled = true
                    binding.btnUploadNow.text = "☁ Retry Upload"
                }
            }
        }
    }

    // ─── Playback ──────────────────────────────────────────────────────────────

    private fun setupPlayback() {
        binding.btnPlay.setOnClickListener {
            val recording = viewModel.recording.value ?: return@setOnClickListener
            val file = File(recording.filePath)
            if (!file.exists()) {
                Toast.makeText(this, "Audio file not found", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            togglePlayback(file)
        }
    }

    private fun togglePlayback(file: File) {
        if (isPlaying) {
            mediaPlayer?.pause()
            isPlaying = false
            binding.btnPlay.text = "▶ Play Recording"
            binding.playbackProgress.visibility = View.GONE
        } else {
            try {
                mediaPlayer?.release()
                mediaPlayer = MediaPlayer().also { player ->
                    player.setDataSource(file.absolutePath)
                    player.prepare()
                    player.start()
                    player.setOnCompletionListener {
                        isPlaying = false
                        binding.btnPlay.text = "▶ Play Recording"
                        binding.playbackProgress.visibility = View.GONE
                    }
                }
                isPlaying = true
                binding.btnPlay.text = "⏸ Pause"
                binding.playbackProgress.visibility = View.VISIBLE
                Timber.d("Playing: ${file.name}")
            } catch (e: Exception) {
                Timber.e(e, "Playback failed")
                Toast.makeText(this, "Could not play audio", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // ─── Navigation ────────────────────────────────────────────────────────────

    private fun navigateToMain() {
        mediaPlayer?.release()
        mediaPlayer = null
        startActivity(Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        })
        finish()
    }

    override fun onDestroy() {
        mediaPlayer?.release()
        mediaPlayer = null
        super.onDestroy()
    }
}
