package com.example.noctisapp

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var tvStatus: TextView

    // Launcher para recibir el resultado de AdaptacionActivity (H1.5)
    private val adaptationLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            tvStatus.text = getString(R.string.status_completed)
        } else {
            tvStatus.text = getString(R.string.status_cancelled)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvStatus = findViewById(R.id.tvAdaptationStatus)
        val btnMyNight: Button = findViewById(R.id.btnMyNight)
        val btnEyeAdaptation: Button = findViewById(R.id.btnEyeAdaptation)
        val btnAbout: Button = findViewById(R.id.btnAbout)

        // Navegar a Mi Noche
        btnMyNight.setOnClickListener {
            startActivity(Intent(this, MiNocheActivity::class.java))
        }

        // Navegar a Adaptación ocular pasando 20 minutos (H1.5)
        btnEyeAdaptation.setOnClickListener {
            val intent = Intent(this, AdaptacionActivity::class.java).apply {
                putExtra("EXTRA_DURATION_MS", 20 * 60 * 1000L)
            }
            adaptationLauncher.launch(intent)
        }

        // Intent implícito para abrir web externa (H1.5)
        btnAbout.setOnClickListener {
            val url = getString(R.string.about_url)
            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(browserIntent)
        }
    }
}
