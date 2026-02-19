package com.thesis.babycryapp.ui.recordings

import android.content.Intent
import android.media.MediaPlayer
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.thesis.babycryapp.data.local.RecordingEntity
import com.thesis.babycryapp.data.local.UploadStatus
import com.thesis.babycryapp.databinding.ItemRecordingBinding
import com.thesis.babycryapp.ui.annotation.AnnotationActivity
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

class RecordingsAdapter(
    private val onAnnotateClick: (RecordingEntity) -> Unit,
    private val onDeleteClick: (RecordingEntity) -> Unit,
    private val onUploadClick: (RecordingEntity) -> Unit
) : ListAdapter<RecordingEntity, RecordingsAdapter.ViewHolder>(DiffCallback()) {

    // Track which item is currently playing
    private var activePlayer: MediaPlayer? = null
    private var activePlayingId: String? = null

    inner class ViewHolder(private val binding: ItemRecordingBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(recording: RecordingEntity) {
            val dateFormat = SimpleDateFormat("MMM dd, yyyy  HH:mm:ss", Locale.getDefault())
            binding.tvTimestamp.text = dateFormat.format(Date(recording.timestamp))
            binding.tvDuration.text = "%.1f sec".format(recording.durationSeconds)

            // Show annotation or custom note
            binding.tvAnnotation.text = when {
                recording.customNote?.isNotBlank() == true -> "📝 ${recording.customNote}"
                recording.annotation != null -> recording.annotation.displayName
                else -> "Tap to annotate →"
            }

            // Upload status badge
            binding.tvUploadStatus.text = when (recording.uploadStatus) {
                UploadStatus.UPLOADED  -> "☁️ Uploaded"
                UploadStatus.UPLOADING -> "⬆️ Uploading..."
                UploadStatus.FAILED    -> "❌ Upload failed"
                UploadStatus.PENDING   -> "⏳ Pending upload"
            }

            // Play/Pause button
            val isThisPlaying = activePlayingId == recording.cryId
            binding.btnPlay.text = if (isThisPlaying) "⏸ Pause" else "▶ Play"
            binding.btnPlay.setOnClickListener {
                togglePlayback(recording)
            }

            // Annotate opens AnnotationActivity
            binding.btnAnnotate.setOnClickListener {
                val ctx = binding.root.context
                ctx.startActivity(Intent(ctx, AnnotationActivity::class.java).apply {
                    putExtra(AnnotationActivity.EXTRA_CRY_ID, recording.cryId)
                })
            }

            // Upload button — only show if not yet uploaded
            binding.btnUpload.visibility = if (recording.uploadStatus == UploadStatus.UPLOADED)
                android.view.View.GONE else android.view.View.VISIBLE
            binding.btnUpload.setOnClickListener { onUploadClick(recording) }

            // Delete
            binding.btnDelete.setOnClickListener { onDeleteClick(recording) }
        }

        private fun togglePlayback(recording: RecordingEntity) {
            val file = File(recording.filePath)
            if (!file.exists()) return

            if (activePlayingId == recording.cryId) {
                // Stop current
                activePlayer?.stop()
                activePlayer?.release()
                activePlayer = null
                activePlayingId = null
                notifyDataSetChanged()
            } else {
                // Stop previous
                activePlayer?.stop()
                activePlayer?.release()

                // Start new
                activePlayer = MediaPlayer().apply {
                    setDataSource(file.absolutePath)
                    prepare()
                    start()
                    setOnCompletionListener {
                        activePlayer = null
                        activePlayingId = null
                        notifyDataSetChanged()
                    }
                }
                activePlayingId = recording.cryId
                notifyDataSetChanged()
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemRecordingBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    fun releasePlayer() {
        activePlayer?.release()
        activePlayer = null
        activePlayingId = null
    }

    class DiffCallback : DiffUtil.ItemCallback<RecordingEntity>() {
        override fun areItemsTheSame(a: RecordingEntity, b: RecordingEntity) = a.cryId == b.cryId
        override fun areContentsTheSame(a: RecordingEntity, b: RecordingEntity) = a == b
    }
}
