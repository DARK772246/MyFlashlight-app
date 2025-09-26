package com.example.myflashlightapp

import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Color
import android.hardware.camera2.CameraAccessException
import android.hardware.camera2.CameraManager
import android.os.Bundle
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var cameraManager: CameraManager
    private var cameraId: String? = null
    private var isFlashlightOn = false
    private lateinit var toggleButton: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        toggleButton = findViewById(R.id.toggleButton)

        val hasFlash = applicationContext.packageManager
            .hasSystemFeature(PackageManager.FEATURE_CAMERA_FLASH)

        if (!hasFlash) {
            Toast.makeText(this, "Is device par flashlight available nahi hai.", Toast.LENGTH_SHORT).show()
            toggleButton.isEnabled = false
            return
        }

        cameraManager = getSystemService(Context.CAMERA_SERVICE) as CameraManager
        try {
            cameraId = cameraManager.cameraIdList[0]
        } catch (e: CameraAccessException) {
            e.printStackTrace()
        }

        toggleButton.setOnClickListener {
            if (isFlashlightOn) {
                turnOffFlashlight()
            } else {
                turnOnFlashlight()
            }
        }
    }

    private fun turnOnFlashlight() {
        try {
            cameraId?.let {
                cameraManager.setTorchMode(it, true)
                isFlashlightOn = true
                // Jab ON ho, to icon ko safed (white) kar dein
                toggleButton.setColorFilter(Color.WHITE)
            }
        } catch (e: CameraAccessException) {
            e.printStackTrace()
        }
    }

    private fun turnOffFlashlight() {
        try {
            cameraId?.let {
                cameraManager.setTorchMode(it, false)
                isFlashlightOn = false
                // Jab OFF ho, to icon ko wapas original (black) kar dein
                toggleButton.clearColorFilter()
            }
        } catch (e: CameraAccessException) {
            e.printStackTrace()
        }
    }
}