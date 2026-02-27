package com.thesis.babycryapp.ui.recordings

import android.content.Intent
import android.media.MediaPlayer
import android.os.Handler
import android.os.Looper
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
    private val onDeleteClick: (RecordingEntity) -> Unit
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



            // Delete
            binding.btnDelete.setOnClickListener { onDeleteClick(recording) }
        }

        private fun togglePlayback(recording: RecordingEntity) {
            val file = File(recording.filePath)
            if (!file.exists()) return

            if (activePlayingId == recording.cryId) {
                // Stop current — button click is always on main thread
                activePlayer?.stop()
                activePlayer?.release()
                activePlayer = null
                activePlayingId = null
                val pos = currentList.indexOfFirst { it.cryId == recording.cryId }
                if (pos >= 0) notifyItemChanged(pos)
            } else {
                // Stop previous player if any
                val previousId = activePlayingId
                activePlayer?.stop()
                activePlayer?.release()

                // Capture id before entering the listener lambda to avoid races
                val thisCryId = recording.cryId

                // Start new player
                activePlayer = MediaPlayer().apply {
                    setDataSource(file.absolutePath)
                    prepare()
                    start()
                    setOnCompletionListener {
                        // Completion fires on a background audio thread — post to main thread
                        Handler(Looper.getMainLooper()).post {
                            if (activePlayingId == thisCryId) {
                                activePlayer = null
                                activePlayingId = null
                                val pos = currentList.indexOfFirst { it.cryId == thisCryId }
                                if (pos >= 0) notifyItemChanged(pos)
                            }
                        }
                    }
                }

                // Refresh previous item (remove ⏸ icon) and new item (show ⏸ icon)
                val prevPos = currentList.indexOfFirst { it.cryId == previousId }
                if (prevPos >= 0) notifyItemChanged(prevPos)

                activePlayingId = recording.cryId
                val newPos = currentList.indexOfFirst { it.cryId == recording.cryId }
                if (newPos >= 0) notifyItemChanged(newPos)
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
