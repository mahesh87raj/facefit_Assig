package com.example.facefit.ui.camera

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import com.example.facefit.model.FilterType
import com.google.mlkit.vision.face.Face
import com.google.mlkit.vision.face.FaceLandmark

class FaceOverlayView(context: Context, attrs: AttributeSet?) : View(context, attrs) {

    private var faces: List<Face> = emptyList()
    private var currentFilter: FilterType = FilterType.NONE
    private val paint = Paint().apply {
        style = Paint.Style.FILL
        isAntiAlias = true
    }

    private var previewWidth: Int = 0
    private var previewHeight: Int = 0

    fun updateFaces(faces: List<Face>, previewWidth: Int, previewHeight: Int) {
        this.faces = faces
        this.previewWidth = previewWidth
        this.previewHeight = previewHeight
        postInvalidate() // UI update from background thread
    }

    fun setFilter(filterType: FilterType) {
        this.currentFilter = filterType
        postInvalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        if (previewWidth == 0 || previewHeight == 0) return

        val scaleX = width.toFloat() / previewWidth
        val scaleY = height.toFloat() / previewHeight

        for (face in faces) {
            // Front camera mirroring logic: 
            // x_view = width - (x_camera * scaleX)
            
            val bounds = face.boundingBox
            val left = width - (bounds.right * scaleX)
            val top = bounds.top * scaleY
            val right = width - (bounds.left * scaleX)
            val bottom = bounds.bottom * scaleY

            drawFilter(canvas, face, left, top, right, bottom, scaleX, scaleY)
        }
    }

    private fun drawFilter(
        canvas: Canvas, 
        face: Face, 
        left: Float, 
        top: Float, 
        right: Float, 
        bottom: Float,
        scaleX: Float,
        scaleY: Float
    ) {
        val faceWidth = right - left
        val faceHeight = bottom - top
        val centerX = left + faceWidth / 2f
        val centerY = top + faceHeight / 2f

        canvas.save()
        // Apply face rotation (Roll)
        canvas.rotate(face.headEulerAngleZ, centerX, centerY)

        when (currentFilter) {
            FilterType.ROSE_CROWN -> {
                paint.color = Color.parseColor("#FF69B4") // Hot Pink
                val crownWidth = faceWidth * 1.2f
                val crownHeight = faceHeight * 0.3f
                val crownRect = RectF(
                    centerX - crownWidth / 2f,
                    top - crownHeight * 0.5f,
                    centerX + crownWidth / 2f,
                    top + crownHeight * 0.5f
                )
                canvas.drawOval(crownRect, paint)
                // Small flowers
                paint.color = Color.RED
                canvas.drawCircle(crownRect.centerX(), crownRect.top, 20f, paint)
                canvas.drawCircle(crownRect.left, crownRect.centerY(), 20f, paint)
                canvas.drawCircle(crownRect.right, crownRect.centerY(), 20f, paint)
            }
            FilterType.GLASSES -> {
                val leftEye = face.getLandmark(FaceLandmark.LEFT_EYE)
                val rightEye = face.getLandmark(FaceLandmark.RIGHT_EYE)

                if (leftEye != null && rightEye != null) {
                    val lx = width - (leftEye.position.x * scaleX)
                    val ly = leftEye.position.y * scaleY
                    val rx = width - (rightEye.position.x * scaleX)
                    val ry = rightEye.position.y * scaleY

                    paint.color = Color.BLACK
                    paint.style = Paint.Style.STROKE
                    paint.strokeWidth = 10f
                    
                    val glassRadius = faceWidth * 0.15f
                    canvas.drawCircle(lx, ly, glassRadius, paint)
                    canvas.drawCircle(rx, ry, glassRadius, paint)
                    canvas.drawLine(lx + glassRadius, ly, rx - glassRadius, ry, paint)
                    paint.style = Paint.Style.FILL
                }
            }
            FilterType.CAT_EARS -> {
                paint.color = Color.DKGRAY
                val earSize = faceWidth * 0.3f
                // Left Ear
                canvas.drawRect(left, top - earSize / 2, left + earSize, top + earSize / 2, paint)
                // Right Ear
                canvas.drawRect(right - earSize, top - earSize / 2, right, top + earSize / 2, paint)
            }
            FilterType.DOG_EARS -> {
                paint.color = Color.parseColor("#8B4513")
                val earWidth = faceWidth * 0.25f
                val earHeight = faceHeight * 0.5f
                canvas.drawRoundRect(left - earWidth/2, top, left + earWidth/2, top + earHeight, 30f, 30f, paint)
                canvas.drawRoundRect(right - earWidth/2, top, right + earWidth/2, top + earHeight, 30f, 30f, paint)
            }
            FilterType.MASK -> {
                paint.color = Color.parseColor("#80FFFFFF") // Semi-transparent white
                val maskRect = RectF(left, centerY, right, bottom)
                canvas.drawRoundRect(maskRect, 20f, 20f, paint)
                paint.color = Color.BLUE
                paint.style = Paint.Style.STROKE
                paint.strokeWidth = 5f
                canvas.drawRoundRect(maskRect, 20f, 20f, paint)
                paint.style = Paint.Style.FILL
            }
            FilterType.NONE -> {}
        }
        canvas.restore()
    }
}