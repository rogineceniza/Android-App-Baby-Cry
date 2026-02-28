package com.thesis.babycryapp.ui.settings

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SeekBar
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.api.services.drive.DriveScopes
import com.google.android.gms.common.api.Scope
import com.thesis.babycryapp.databinding.FragmentSettingsBinding
import com.thesis.babycryapp.service.CryDetectionService
import com.thesis.babycryapp.ui.auth.LoginActivity
import com.thesis.babycryapp.util.DetectionPrefs
import dagger.hilt.android.AndroidEntryPoint
import timber.log.Timber

@AndroidEntryPoint
class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    // ── Tap-to-unlock state ───────────────────────────────────────────────────
    private var tapCount = 0
    private val TAPS_NEEDED = 7

    // Prevents slider listeners from writing to prefs when we set values in code.
    private var suppressSave = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupAccountSection()
        setupTapToUnlock()
        applyDevVisibility()   // show immediately if already unlocked
        setupDevSettings()
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Account
    // ─────────────────────────────────────────────────────────────────────────

    private fun setupAccountSection() {
        val account = GoogleSignIn.getLastSignedInAccount(requireContext())
        binding.tvAccountEmail.text = account?.email ?: "Not signed in"

        binding.btnSignOut.setOnClickListener {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Sign Out")
                .setMessage("Are you sure you want to sign out? The monitoring service will stop.")
                .setPositiveButton("Sign Out") { _, _ -> performSignOut() }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }

    private fun performSignOut() {
        try {
            requireContext().stopService(
                Intent(requireContext(), CryDetectionService::class.java)
            )
        } catch (e: Exception) {
            Timber.w(e, "Could not stop monitoring service on sign-out")
        }
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestEmail()
            .requestScopes(Scope(DriveScopes.DRIVE_FILE))
            .build()
        val googleSignInClient = GoogleSignIn.getClient(requireContext(), gso)
        googleSignInClient.signOut().addOnCompleteListener {
            Timber.d("Google sign-out complete")
            startActivity(Intent(requireContext(), LoginActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            })
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Tap-to-unlock (like Android's own Developer Options)
    // Tap the version text 7 times to reveal Developer Settings.
    // ─────────────────────────────────────────────────────────────────────────

    private fun setupTapToUnlock() {
        binding.tvVersionInfo.setOnClickListener {
            if (DetectionPrefs.isDevUnlocked(requireContext())) return@setOnClickListener

            tapCount++
            val remaining = TAPS_NEEDED - tapCount

            when {
                tapCount >= TAPS_NEEDED -> {
                    DetectionPrefs.setDevUnlocked(requireContext(), true)
                    applyDevVisibility()
                    Toast.makeText(
                        requireContext(),
                        "🔓 Developer Settings unlocked!",
                        Toast.LENGTH_LONG
                    ).show()
                    tapCount = 0
                }
                remaining <= 3 -> Toast.makeText(
                    requireContext(),
                    "⚙️ $remaining more tap${if (remaining == 1) "" else "s"} to unlock Developer Settings",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun applyDevVisibility() {
        val unlocked = DetectionPrefs.isDevUnlocked(requireContext())
        val vis = if (unlocked) View.VISIBLE else View.GONE
        binding.tvDevSectionLabel.visibility = vis
        binding.cardDevSettings.visibility   = vis
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Developer Settings — sliders
    // ─────────────────────────────────────────────────────────────────────────

    private fun setupDevSettings() {
        loadSlidersFromPrefs()

        // ── RMS ──────────────────────────────────────────────────────────────
        binding.seekRms.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar, progress: Int, fromUser: Boolean) {
                val v = rmsFromProgress(progress)
                binding.tvRmsValue.text = "%.3f".format(v)
                if (!suppressSave) DetectionPrefs.setRmsThreshold(requireContext(), v)
            }
            override fun onStartTrackingTouch(sb: SeekBar) {}
            override fun onStopTrackingTouch(sb: SeekBar) {}
        })

        // ── ZCR Min ──────────────────────────────────────────────────────────
        binding.seekZcrMin.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar, progress: Int, fromUser: Boolean) {
                val v = zcrMinFromProgress(progress)
                binding.tvZcrMinValue.text = "%.3f".format(v)
                if (!suppressSave) DetectionPrefs.setZcrMin(requireContext(), v)
            }
            override fun onStartTrackingTouch(sb: SeekBar) {}
            override fun onStopTrackingTouch(sb: SeekBar) {}
        })

        // ── ZCR Max ──────────────────────────────────────────────────────────
        binding.seekZcrMax.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar, progress: Int, fromUser: Boolean) {
                val v = zcrMaxFromProgress(progress)
                binding.tvZcrMaxValue.text = "%.3f".format(v)
                if (!suppressSave) DetectionPrefs.setZcrMax(requireContext(), v)
            }
            override fun onStartTrackingTouch(sb: SeekBar) {}
            override fun onStopTrackingTouch(sb: SeekBar) {}
        })

        // ── Confirm Windows ───────────────────────────────────────────────────
        binding.seekConfirm.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar, progress: Int, fromUser: Boolean) {
                val v = confirmFromProgress(progress)
                binding.tvConfirmValue.text = "$v"
                if (!suppressSave) DetectionPrefs.setConfirmWindows(requireContext(), v)
            }
            override fun onStartTrackingTouch(sb: SeekBar) {}
            override fun onStopTrackingTouch(sb: SeekBar) {}
        })

        // ── Silence Windows ───────────────────────────────────────────────────
        binding.seekSilence.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar, progress: Int, fromUser: Boolean) {
                val v = silenceFromProgress(progress)
                binding.tvSilenceValue.text = "$v"
                if (!suppressSave) DetectionPrefs.setSilenceWindows(requireContext(), v)
            }
            override fun onStartTrackingTouch(sb: SeekBar) {}
            override fun onStopTrackingTouch(sb: SeekBar) {}
        })

        // ── Reset button ──────────────────────────────────────────────────────
        binding.btnResetDefaults.setOnClickListener {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Reset to Defaults")
                .setMessage(
                    "This will restore all cry detection settings to their original factory values.\n\n" +
                    "Restart monitoring after resetting for the changes to take effect."
                )
                .setPositiveButton("Reset") { _, _ ->
                    DetectionPrefs.resetToDefaults(requireContext())
                    loadSlidersFromPrefs()
                    Toast.makeText(requireContext(), "✅ Settings reset to defaults", Toast.LENGTH_SHORT).show()
                    Timber.d("Detection prefs reset to defaults")
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }

    // ── Load saved (or default) values into sliders ───────────────────────────

    private fun loadSlidersFromPrefs() {
        suppressSave = true
        try {
            val ctx = requireContext()
            val rms     = DetectionPrefs.getRmsThreshold(ctx)
            val zcrMin  = DetectionPrefs.getZcrMin(ctx)
            val zcrMax  = DetectionPrefs.getZcrMax(ctx)
            val confirm = DetectionPrefs.getConfirmWindows(ctx)
            val silence = DetectionPrefs.getSilenceWindows(ctx)

            with(binding) {
                seekRms.progress    = progressFromRms(rms)
                tvRmsValue.text     = "%.3f".format(rms)

                seekZcrMin.progress  = progressFromZcrMin(zcrMin)
                tvZcrMinValue.text   = "%.3f".format(zcrMin)

                seekZcrMax.progress  = progressFromZcrMax(zcrMax)
                tvZcrMaxValue.text   = "%.3f".format(zcrMax)

                seekConfirm.progress = progressFromConfirm(confirm)
                tvConfirmValue.text  = "$confirm"

                seekSilence.progress = progressFromSilence(silence)
                tvSilenceValue.text  = "$silence"
            }
        } finally {
            suppressSave = false
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Conversion helpers — wider ranges so each drag has noticeable effect
    //
    //  RMS      0..495  →  value = (progress + 5) / 1000f    (0.005 – 0.500)
    //  ZCR_MIN  0..490  →  value = (progress + 10) / 1000f   (0.010 – 0.500)
    //  ZCR_MAX  0..850  →  value = (progress + 150) / 1000f  (0.150 – 1.000)
    //  CONFIRM  0..29   →  value = progress + 1              (1 – 30)
    //  SILENCE  0..290  →  value = progress + 10             (10 – 300)
    // ─────────────────────────────────────────────────────────────────────────

    private fun rmsFromProgress(p: Int): Float   = (p + 5).toFloat() / 1000f
    private fun progressFromRms(v: Float): Int   = ((v * 1000f) - 5).toInt().coerceIn(0, 495)

    private fun zcrMinFromProgress(p: Int): Float  = (p + 10).toFloat() / 1000f
    private fun progressFromZcrMin(v: Float): Int  = ((v * 1000f) - 10).toInt().coerceIn(0, 490)

    private fun zcrMaxFromProgress(p: Int): Float  = (p + 150).toFloat() / 1000f
    private fun progressFromZcrMax(v: Float): Int  = ((v * 1000f) - 150).toInt().coerceIn(0, 850)

    private fun confirmFromProgress(p: Int): Int   = p + 1
    private fun progressFromConfirm(v: Int): Int   = (v - 1).coerceIn(0, 29)

    private fun silenceFromProgress(p: Int): Int   = p + 10
    private fun progressFromSilence(v: Int): Int   = (v - 10).coerceIn(0, 290)

    // ─────────────────────────────────────────────────────────────────────────

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
