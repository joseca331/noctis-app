package com.example.noctisapp

import android.os.Bundle
import android.view.animation.AlphaAnimation
import android.view.animation.Animation
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class MiNocheActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mi_noche)

        // Animación de titileo en la estrella (H2.2)
        val ivStar: ImageView = findViewById(R.id.ivTwinklingStar)
        val twinkle = AlphaAnimation(1.0f, 0.2f).apply {
            duration = 900
            repeatMode = Animation.REVERSE
            repeatCount = Animation.INFINITE
        }
        ivStar.startAnimation(twinkle)
    }
}
