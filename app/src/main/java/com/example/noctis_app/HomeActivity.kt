package com.iesca.noctis

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var tvResultado: TextView

    // Recibe si la adaptación se completó o se canceló
    private val adaptacionLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            tvResultado.text = getString(R.string.resultado_completada)
        } else {
            tvResultado.text = getString(R.string.resultado_cancelada)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Ajusta los R.id si en tus layouts tienen otro nombre
        val btnMiNoche = findViewById<Button>(R.id.btnMiNoche)
        val btnAdaptacion = findViewById<Button>(R.id.btnAdaptacion)
        val btnAcercaDe = findViewById<Button>(R.id.btnAcercaDe)
        tvResultado = findViewById(R.id.tvResultado)

        tvResultado.text = getString(R.string.resultado_pendiente)

        btnMiNoche.setOnClickListener {
            startActivity(Intent(this, MiNocheActivity::class.java))
        }

        btnAdaptacion.setOnClickListener {
            val intent = Intent(this, AdaptacionActivity::class.java).apply {
                putExtra("DURACION_MINUTOS", 20)
            }
            adaptacionLauncher.launch(intent)
        }

        btnAcercaDe.setOnClickListener {
            val url = getString(R.string.url_acerca_de) // https://darksky.org
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }
    }
}
