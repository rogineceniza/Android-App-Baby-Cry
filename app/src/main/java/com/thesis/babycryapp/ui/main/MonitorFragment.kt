package com.thesis.babycryapp.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.thesis.babycryapp.R
import com.thesis.babycryapp.databinding.FragmentMonitorBinding
import com.thesis.babycryapp.service.CryDetectionService
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MonitorFragment : Fragment() {

    private var _binding: FragmentMonitorBinding? = null
    private val binding get() = _binding!!
    // Share the Activity's ViewModel — this is the same instance that receives
    // CryDetectionService broadcasts in MainActivity, and whose observeCounts()
    // coroutine stays alive for the full Activity lifecycle (not just this fragment).
    private val viewModel: MainViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentMonitorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        observeViewModel()
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    updateUI(state)
                }
            }
        }
    }

    private fun updateUI(state: MonitoringUiState) {
        binding.tvTotalCount.text    = state.totalRecordings.toString()
        binding.tvUploadedCount.text = state.uploadedRecordings.toString()
        binding.tvNoiseLevel.text    = "%.0f dB".format(state.noiseDb)

        // ── Live waveform amplitude ───────────────────────────────────────────
        binding.audioLevelView.setLevel(state.amplitude)

        // ── ML cry confidence bar ─────────────────────────────────────────────
        val scorePercent = (state.cryScore * 100).toInt().coerceIn(0, 100)
        binding.cryConfidenceBar.progress = scorePercent
        binding.tvCryScore.text = "$scorePercent%"

        // Colour the bar: green < 40%, yellow 40–60%, red > 60%
        val barColor = when {
            scorePercent >= 60 -> requireContext().getColor(R.color.accent_red)
            scorePercent >= 40 -> requireContext().getColor(R.color.accent_yellow)
            else               -> requireContext().getColor(R.color.accent_blue)
        }
        binding.cryConfidenceBar.progressTintList =
            android.content.res.ColorStateList.valueOf(barColor)

        // ── Status dot + label ────────────────────────────────────────────────
        when (state.serviceState) {
            CryDetectionService.STATE_CALIBRATING -> {
                binding.tvStatus.text = "🔄 Calibrating microphone..."
                binding.statusDot.setBackgroundResource(R.drawable.circle_yellow)
                binding.audioLevelView.setLevel(0f)
                binding.audioLevelView.setRecording(false)
            }
            CryDetectionService.STATE_MONITORING -> {
                binding.tvStatus.text = "👂 Monitoring"
                binding.statusDot.setBackgroundResource(R.drawable.circle_green)
                binding.audioLevelView.setRecording(false)
            }
            CryDetectionService.STATE_RECORDING -> {
                binding.tvStatus.text = "🔴 Recording Cry!"
                binding.statusDot.setBackgroundResource(R.drawable.circle_red)
                binding.audioLevelView.setRecording(true)
            }
            else -> {
                binding.tvStatus.text = "👂 Monitoring"
                binding.statusDot.setBackgroundResource(R.drawable.circle_green)
                binding.audioLevelView.setRecording(false)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
