package com.thesis.babycryapp.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat
import com.google.android.gms.auth.api.signin.GoogleSignIn
import timber.log.Timber

/**
 * Automatically restarts the CryDetectionService after device reboot.
 * Requires RECEIVE_BOOT_COMPLETED permission in manifest.
 */
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED ||
            intent.action == "android.intent.action.QUICKBOOT_POWERON") {

            // Only start if user is signed in
            val account = GoogleSignIn.getLastSignedInAccount(context)
            if (account != null) {
                Timber.d("Boot detected — restarting monitoring service")
                val serviceIntent = Intent(context, CryDetectionService::class.java)
                ContextCompat.startForegroundService(context, serviceIntent)
            } else {
                Timber.d("Boot detected — no signed-in account, skipping auto-start")
            }
        }
    }
}
