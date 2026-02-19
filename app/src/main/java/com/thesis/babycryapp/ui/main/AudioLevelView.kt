package com.thesis.babycryapp.ui.main

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View
import kotlin.math.abs
import kotlin.math.sin

/**
 * Real-time audio waveform visualizer.
 *
 * Displays a scrolling bar-graph waveform that responds to live microphone amplitude.
 * - Bars scroll left as new audio arrives (like a real oscilloscope)
 * - Color changes: blue (monitoring) → red (recording a cry)
 * - When amplitude is near zero, shows a subtle idle animation so the user
 *   knows the view is alive even in silence
 */
class AudioLevelView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    // ── Appearance ────────────────────────────────────────────────────────────
    private val BAR_COUNT   = 48          // number of bars visible at once
    private val BAR_GAP_RATIO = 0.35f    // gap between bars as fraction of bar width

    private val colorMonitoring = Color.parseColor("#4F8EF7")   // blue
    private val colorRecording  = Color.parseColor("#FF4444")   // red
    private val colorIdle       = Color.parseColor("#2A3050")   // dark blue-grey
    private val colorBg         = Color.parseColor("#12141F")

    private val bgPaint  = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = colorBg }
    private val barPaint = Paint(Paint.ANTI_ALIAS_FLAG)

    // ── State ─────────────────────────────────────────────────────────────────
    private var isRecording = false
    private var currentLevel = 0f          // latest amplitude (0–1)
    private val history = FloatArray(BAR_COUNT) { 0f }  // ring buffer of past levels
    private var historyHead = 0            // index of the oldest bar

    // Idle animation phase (advances when level is near zero)
    private var idlePhase = 0f

    // ── Animation ─────────────────────────────────────────────────────────────
    private val animRunnable = object : Runnable {
        override fun run() {
            idlePhase += 0.08f
            invalidate()
            postDelayed(this, 33)   // ~30 fps
        }
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        post(animRunnable)
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        removeCallbacks(animRunnable)
    }

    // ── Public API ────────────────────────────────────────────────────────────

    /**
     * Push a new amplitude sample (0.0–1.0) into the scrolling history.
     * Call this every time you receive a new amplitude from the service.
     */
    fun setLevel(newLevel: Float) {
        currentLevel = newLevel.coerceIn(0f, 1f)
        // Push into ring buffer so bars scroll left
        history[historyHead] = currentLevel
        historyHead = (historyHead + 1) % BAR_COUNT
    }

    fun setRecording(recording: Boolean) {
        if (isRecording != recording) {
            isRecording = recording
            invalidate()
        }
    }

    // ── Drawing ───────────────────────────────────────────────────────────────

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()
        if (w == 0f || h == 0f) return

        // Background
        canvas.drawRoundRect(0f, 0f, w, h, 16f, 16f, bgPaint)

        val totalBarWidth = w / BAR_COUNT
        val barWidth = totalBarWidth * (1f - BAR_GAP_RATIO)
        val gap      = totalBarWidth * BAR_GAP_RATIO
        val centerY  = h / 2f
        val maxHalf  = h * 0.46f   // max half-height of a bar

        val isSilent = currentLevel < 0.02f

        for (i in 0 until BAR_COUNT) {
            // Map bar index to ring-buffer position (oldest bar on left)
            val bufIdx = (historyHead + i) % BAR_COUNT
            val level  = history[bufIdx]

            // Idle animation: gentle sine wave when silent
            val barHalf = if (isSilent) {
                val idleAmp = maxHalf * 0.06f
                idleAmp * abs(sin((i * 0.4f + idlePhase).toDouble()).toFloat()) + maxHalf * 0.04f
            } else {
                // Active: scale bar height by level, add a small sine ripple for life
                val ripple = 0.12f * sin((i * 0.5f + idlePhase).toDouble()).toFloat()
                (maxHalf * level * (1f + ripple)).coerceIn(maxHalf * 0.04f, maxHalf)
            }

            // Color
            barPaint.color = when {
                isRecording -> colorRecording
                isSilent    -> colorIdle
                else        -> colorMonitoring
            }
            // Fade older bars slightly for a depth effect
            val ageFraction = i.toFloat() / BAR_COUNT   // 0 = oldest, 1 = newest
            barPaint.alpha = (100 + (155 * ageFraction)).toInt().coerceIn(80, 255)

            val left  = i * totalBarWidth + gap / 2f
            val right = left + barWidth
            canvas.drawRoundRect(
                left, centerY - barHalf,
                right, centerY + barHalf,
                barWidth / 2f, barWidth / 2f,
                barPaint
            )
        }

        // Draw a thin center line for reference
        val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#1E2235")
            strokeWidth = 1f
        }
        canvas.drawLine(0f, centerY, w, centerY, linePaint)
    }
}
