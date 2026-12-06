package com.iesca.noctis

import android.app.Activity
import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class AdaptacionActivity : AppCompatActivity() {

    private val TAG = "NOCTIS_CICLO"
    private lateinit var tvTiempo: TextView
    private lateinit var etMinutos: EditText
    private lateinit var btnAplicar: Button
    private lateinit var btnIniciarPausar: Button
    private lateinit var btnCancelar: Button

    private var timer: CountDownTimer? = null
    private var tiempoRestanteMs: Long = 0L
    private var enMarcha: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "AdaptacionActivity -> onCreate")
        setContentView(R.layout.activity_adaptacion)

        tvTiempo = findViewById(R.id.tvTiempo)
        etMinutos = findViewById(R.id.etMinutos)
        btnAplicar = findViewById(R.id.btnAplicar)
        btnIniciarPausar = findViewById(R.id.btnIniciarPausar)
        btnCancelar = findViewById(R.id.btnCancelar)

        if (savedInstanceState != null) {
            tiempoRestanteMs = savedInstanceState.getLong("TIEMPO_MS", 0L)
            enMarcha = savedInstanceState.getBoolean("EN_MARCHA", false)
        } else {
            val minutos = intent.getIntExtra("DURACION_MINUTOS", 20)
            tiempoRestanteMs = minutos * 60 * 1000L
        }

        actualizarTextoTiempo()
        if (enMarcha) iniciarTemporizador()

        // Aplicar nuevos minutos desde el EditText
        btnAplicar.setOnClickListener {
            val nuevosMin = etMinutos.text.toString().toIntOrNull()
            if (nuevosMin != null && nuevosMin > 0) {
                pausarTemporizador()
                tiempoRestanteMs = nuevosMin * 60 * 1000L
                actualizarTextoTiempo()
            }
        }

        btnIniciarPausar.setOnClickListener {
            if (enMarcha) pausarTemporizador() else iniciarTemporizador()
        }

        btnCancelar.setOnClickListener {
            timer?.cancel()
            setResult(Activity.RESULT_CANCELED)
            finish()
        }
    }

    private fun iniciarTemporizador() {
        timer = object : CountDownTimer(tiempoRestanteMs, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                tiempoRestanteMs = millisUntilFinished
                actualizarTextoTiempo()
            }

            override fun onFinish() {
                enMarcha = false
                tiempoRestanteMs = 0L
                actualizarTextoTiempo()
                setResult(Activity.RESULT_OK)
                finish()
            }
        }.start()

        enMarcha = true
        btnIniciarPausar.text = getString(R.string.btn_pausar)
    }

    private fun pausarTemporizador() {
        timer?.cancel()
        enMarcha = false
        btnIniciarPausar.text = getString(R.string.btn_iniciar)
    }

    private fun actualizarTextoTiempo() {
        val minutos = (tiempoRestanteMs / 1000) / 60
        val segundos = (tiempoRestanteMs / 1000) % 60
        tvTiempo.text = String.format(Locale.getDefault(), "%02d:%02d", minutos, segundos)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.d(TAG, "AdaptacionActivity -> onSaveInstanceState")
        outState.putLong("TIEMPO_MS", tiempoRestanteMs)
        outState.putBoolean("EN_MARCHA", enMarcha)
    }

    override fun onStart() { super.onStart(); Log.d(TAG, "AdaptacionActivity -> onStart") }
    override fun onResume() { super.onResume(); Log.d(TAG, "AdaptacionActivity -> onResume") }
    override fun onPause() { super.onPause(); Log.d(TAG, "AdaptacionActivity -> onPause") }
    override fun onStop() { super.onStop(); Log.d(TAG, "AdaptacionActivity -> onStop") }
    override fun onDestroy() {
        super.onDestroy()
        timer?.cancel()
        Log.d(TAG, "AdaptacionActivity -> onDestroy")
    }
}
