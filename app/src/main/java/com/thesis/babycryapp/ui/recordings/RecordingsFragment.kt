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
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import timber.log.Timber

@AndroidEntryPoint
class RecordingsFragment : Fragment() {

    private var _binding: FragmentRecordingsBinding? = null
    private val viewModel: RecordingsViewModel by viewModels()
    private lateinit var adapter: RecordingsAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentRecordingsBinding.inflate(inflater, container, false)
        return _binding!!.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeRecordings()
    }

    private fun setupRecyclerView() {
        adapter = RecordingsAdapter(
            onAnnotateClick = { _ -> /* Handled inside adapter via AnnotationActivity intent */ },
            onDeleteClick = { recording ->
                // Stop any active playback before deleting to prevent stale callbacks
                adapter.releasePlayer()
                viewModel.deleteRecording(recording)
                val ctx = context
                if (isAdded && ctx != null) {
                    Toast.makeText(ctx, "Recording deleted", Toast.LENGTH_SHORT).show()
                }
            }
        )
        _binding!!.recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@RecordingsFragment.adapter
        }
    }

    private fun observeRecordings() {
        // IMPORTANT: Use viewLifecycleOwner.lifecycleScope, NOT lifecycleScope.
        // This ensures the coroutine is cancelled when the Fragment VIEW is destroyed,
        // preventing adapter.submitList() calls on a detached RecyclerView.
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.recordings.collect { recordings ->
                val b = _binding ?: return@collect
                try {
                    adapter.submitList(recordings.toList())
                } catch (e: Exception) {
                    Timber.e(e, "submitList crashed")
                }
                b.tvEmpty.visibility = if (recordings.isEmpty()) View.VISIBLE else View.GONE
                b.tvCount.text = "${recordings.size} recordings"
            }
        }
    }

    override fun onDestroyView() {
        adapter.releasePlayer()
        super.onDestroyView()
        _binding = null
    }
}
