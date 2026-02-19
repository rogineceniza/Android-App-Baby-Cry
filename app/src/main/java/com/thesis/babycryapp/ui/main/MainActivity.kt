package com.thesis.babycryapp.ui.main

import android.Manifest
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.PowerManager
import android.provider.Settings
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.thesis.babycryapp.R
import com.thesis.babycryapp.data.remote.GoogleDriveHelper
import com.thesis.babycryapp.databinding.ActivityMainBinding
import com.thesis.babycryapp.service.CryDetectionService
import com.thesis.babycryapp.worker.UploadWorker
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    @Inject
    lateinit var driveHelper: GoogleDriveHelper

    private val stateReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            val noiseDb   = intent.getFloatExtra(CryDetectionService.EXTRA_NOISE_DB, -60f)
            val cryScore  = intent.getFloatExtra(CryDetectionService.EXTRA_CRY_SCORE, -1f)
            val amplitude = intent.getFloatExtra(CryDetectionService.EXTRA_AMPLITUDE, -1f)
            val state     = intent.getStringExtra(CryDetectionService.EXTRA_STATE)

            if (state != null) {
                viewModel.updateServiceState(state, noiseDb, if (cryScore >= 0) cryScore else noiseDb)
            }
            if (amplitude >= 0) {
                viewModel.updateAmplitude(amplitude)
            }
            if (cryScore >= 0 && state == null) {
                // Score-only broadcast (every inference window)
                viewModel.updateServiceState(
                    viewModel.uiState.value.serviceState,
                    noiseDb,
                    cryScore
                )
            }
        }
    }

    private val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val audioGranted = permissions[Manifest.permission.RECORD_AUDIO] == true
        if (audioGranted) {
            checkBatteryOptimizationThenStart()
        } else {
            showPermissionDeniedDialog()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupNavigation()

        // Re-initialize Drive with the signed-in account (fixes upload bug after restart)
        reinitializeDrive()

        // Auto-start monitoring immediately — no button needed
        requestPermissionsAndStartMonitoring()

        // Start periodic upload worker
        UploadWorker.enqueuePeriodicUpload(this)
    }

    private fun reinitializeDrive() {
        val account = GoogleSignIn.getLastSignedInAccount(this)
        if (account != null) {
            lifecycleScope.launch {
                try {
                    driveHelper.initialize(account.email ?: "")
                    driveHelper.getOrCreateResearchFolder()
                    Timber.d("Drive re-initialized for: ${account.email}")
                } catch (e: Exception) {
                    Timber.e(e, "Drive re-init failed")
                }
            }
        }
    }

    private fun requestPermissionsAndStartMonitoring() {
        val permissions = mutableListOf(Manifest.permission.RECORD_AUDIO)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissions.add(Manifest.permission.POST_NOTIFICATIONS)
        }
        val allGranted = permissions.all {
            ContextCompat.checkSelfPermission(this, it) == PackageManager.PERMISSION_GRANTED
        }
        if (allGranted) {
            checkBatteryOptimizationThenStart()
        } else {
            permissionLauncher.launch(permissions.toTypedArray())
        }
    }

    private fun checkBatteryOptimizationThenStart() {
        val pm = getSystemService(Context.POWER_SERVICE) as PowerManager
        if (!pm.isIgnoringBatteryOptimizations(packageName)) {
            MaterialAlertDialogBuilder(this)
                .setTitle("Enable Overnight Monitoring")
                .setMessage(
                    "To monitor your baby all night without interruption, please disable " +
                    "battery optimization for this app. This keeps the microphone active " +
                    "even when the screen is off."
                )
                .setPositiveButton("Disable Now") { _, _ ->
                    startActivity(Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS).apply {
                        data = Uri.parse("package:$packageName")
                    })
                    startMonitoringService()
                }
                .setNegativeButton("Skip") { _, _ -> startMonitoringService() }
                .setCancelable(false)
                .show()
        } else {
            startMonitoringService()
        }
    }

    private fun startMonitoringService() {
        val intent = Intent(this, CryDetectionService::class.java)
        ContextCompat.startForegroundService(this, intent)
        Timber.d("Monitoring service started automatically")
    }

    private fun setupNavigation() {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController
        binding.bottomNavigation.setupWithNavController(navController)
    }

    private fun showPermissionDeniedDialog() {
        MaterialAlertDialogBuilder(this)
            .setTitle("Microphone Required")
            .setMessage("This app needs microphone access to detect baby cries. Please grant the permission in Settings.")
            .setPositiveButton("Open Settings") { _, _ ->
                startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                    data = Uri.parse("package:$packageName")
                })
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onResume() {
        super.onResume()
        val filter = IntentFilter(CryDetectionService.ACTION_STATE_CHANGED)
        ContextCompat.registerReceiver(
            this, stateReceiver, filter,
            ContextCompat.RECEIVER_NOT_EXPORTED
        )
    }

    override fun onPause() {
        super.onPause()
        try { unregisterReceiver(stateReceiver) } catch (e: Exception) { }
    }
}
