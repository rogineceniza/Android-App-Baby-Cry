package com.thesis.babycryapp.ui.recordings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.thesis.babycryapp.databinding.FragmentRecordingsBinding
import com.thesis.babycryapp.worker.UploadWorker
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class RecordingsFragment : Fragment() {

    private var _binding: FragmentRecordingsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: RecordingsViewModel by viewModels()
    private lateinit var adapter: RecordingsAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentRecordingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeRecordings()
    }

    private fun setupRecyclerView() {
        adapter = RecordingsAdapter(
            onAnnotateClick = { recording ->
                // Handled inside adapter via AnnotationActivity intent
            },
            onDeleteClick = { recording ->
                val ctx = context?.applicationContext ?: return@RecordingsAdapter
                viewModel.deleteRecording(recording)
                Toast.makeText(ctx, "Recording deleted", Toast.LENGTH_SHORT).show()
            },
            onUploadClick = { recording ->
                val ctx = context?.applicationContext ?: return@RecordingsAdapter
                viewModel.uploadRecordingNow(recording)
                Toast.makeText(ctx, "☁ Upload started for ${recording.cryId.take(8)}...", Toast.LENGTH_SHORT).show()
            }
        )
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@RecordingsFragment.adapter
        }
    }

    private fun observeRecordings() {
        lifecycleScope.launch {
            viewModel.recordings.collect { recordings ->
                adapter.submitList(recordings)
                binding.tvEmpty.visibility = if (recordings.isEmpty()) View.VISIBLE else View.GONE
                binding.tvCount.text = "${recordings.size} recordings"
            }
        }
    }

    override fun onDestroyView() {
        adapter.releasePlayer()
        super.onDestroyView()
        _binding = null
    }
}
