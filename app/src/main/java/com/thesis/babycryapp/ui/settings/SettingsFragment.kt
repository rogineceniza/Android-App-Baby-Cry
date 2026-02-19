package com.thesis.babycryapp.ui.settings

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.api.services.drive.DriveScopes
import com.google.android.gms.common.api.Scope
import com.thesis.babycryapp.databinding.FragmentSettingsBinding
import com.thesis.babycryapp.service.CryDetectionService
import com.thesis.babycryapp.ui.auth.LoginActivity
import dagger.hilt.android.AndroidEntryPoint
import timber.log.Timber

@AndroidEntryPoint
class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupAccountSection()
    }

    private fun setupAccountSection() {
        // Show current signed-in account email
        val account = GoogleSignIn.getLastSignedInAccount(requireContext())
        binding.tvAccountEmail.text = account?.email ?: "Not signed in"

        // Sign-out button
        binding.btnSignOut.setOnClickListener {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Sign Out")
                .setMessage("Are you sure you want to sign out? The monitoring service will stop.")
                .setPositiveButton("Sign Out") { _, _ ->
                    performSignOut()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }

    private fun performSignOut() {
        // Stop the monitoring service first
        try {
            requireContext().stopService(
                Intent(requireContext(), CryDetectionService::class.java)
            )
        } catch (e: Exception) {
            Timber.w(e, "Could not stop monitoring service on sign-out")
        }

        // Sign out from Google
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestEmail()
            .requestScopes(Scope(DriveScopes.DRIVE_FILE))
            .build()
        val googleSignInClient = GoogleSignIn.getClient(requireContext(), gso)
        googleSignInClient.signOut().addOnCompleteListener {
            Timber.d("Google sign-out complete")
            // Navigate to login screen
            val intent = Intent(requireContext(), LoginActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
