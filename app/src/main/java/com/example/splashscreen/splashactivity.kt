package com.example.splashscreen

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    @Suppress("DEPRECATION")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splashactivity)

        // FULLSCREEN (API 24)
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_FULLSCREEN

        // VIEW
        val logo: ImageView = findViewById(R.id.logoview)
        val title: TextView = findViewById(R.id.titleView)
        val subtitle: TextView = findViewById(R.id.subtitleView)

        // ANIMATION
        val wipeInUp = AnimationUtils.loadAnimation(this, R.anim.wipe_in_up)
        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in).apply {
            startOffset = 300
        }

        logo.startAnimation(wipeInUp)
        title.startAnimation(fadeIn)
        subtitle.startAnimation(fadeIn)

        // DELAY → MAIN ACTIVITY
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this@SplashActivity, MainActivity::class.java))
            finish()
        }, 2000)
    }
}
