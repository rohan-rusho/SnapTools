package com.ap34p6u6ltra.snaptools

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import com.ap34p6u6ltra.snaptools.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding
    private val appName = "SnapTools"
    private var currentIndex = 0
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Logo Pop-up Animation
        val popUpAnimation = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)
        binding.ivLogo.startAnimation(popUpAnimation)
        binding.ivLogo.animate().scaleX(1.2f).scaleY(1.2f).setDuration(500).withEndAction {
            binding.ivLogo.animate().scaleX(1.0f).scaleY(1.0f).setDuration(300).start()
        }.start()

        // Typing Animation Style for App Name
        startTypingAnimation()

        // Transition to MainActivity after delay
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, 3000)
    }

    private fun startTypingAnimation() {
        if (currentIndex <= appName.length) {
            binding.tvAppName.text = appName.substring(0, currentIndex)
            currentIndex++
            handler.postDelayed({ startTypingAnimation() }, 150)
        }
    }
}