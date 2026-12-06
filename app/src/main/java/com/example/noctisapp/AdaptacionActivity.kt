package com.example.noctisapp
import android.app.Activity
import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class AdaptacionActivity : AppCompatActivity() {

    private lateinit var tvTimer: TextView
    private var timer: CountDownTimer? = null
    private var timeLeftInMillis: Long = 20 * 60 * 1000L // 20 min por defecto
    private var isTimerRunning = false

    companion object {
        private const val TAG = "NOCTIS_CICLO"
        private const val KEY_TIME_LEFT = "key_time_left"
        private const val KEY_IS_RUNNING = "key_is_running"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "AdaptacionActivity -> onCreate")
        setContentView(R.layout.activity_adaptacion)

        tvTimer = findViewById(R.id.tvTimer)
        val btnStart: Button = findViewById(R.id.btnStart)
        val btnPause: Button = findViewById(R.id.btnPause)
        val btnCancel: Button = findViewById(R.id.btnCancel)

        // Recuperar estado tras rotación o leer el Intent inicial
        if (savedInstanceState != null) {
            timeLeftInMillis = savedInstanceState.getLong(KEY_TIME_LEFT)
            isTimerRunning = savedInstanceState.getBoolean(KEY_IS_RUNNING)
            if (isTimerRunning) startTimer()
        } else {
            timeLeftInMillis = intent.getLongExtra("EXTRA_DURATION_MS", 20 * 60 * 1000L)
        }

        updateTimerText()

        btnStart.setOnClickListener {
            if (!isTimerRunning) startTimer()
        }

        btnPause.setOnClickListener {
            if (isTimerRunning) pauseTimer()
        }

        btnCancel.setOnClickListener {
            pauseTimer()
            setResult(Activity.RESULT_CANCELED)
            finish()
        }
    }

    private fun startTimer() {
        timer = object : CountDownTimer(timeLeftInMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeLeftInMillis = millisUntilFinished
                updateTimerText()
            }

            override fun onFinish() {
                isTimerRunning = false
                setResult(Activity.RESULT_OK)
                finish()
            }
        }.start()
        isTimerRunning = true
    }

    private fun pauseTimer() {
        timer?.cancel()
        isTimerRunning = false
    }

    private fun updateTimerText() {
        val minutes = (timeLeftInMillis / 1000) / 60
        val seconds = (timeLeftInMillis / 1000) % 60
        tvTimer.text = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds)
    }

    // Guardar estado antes de destruir por giro de pantalla (H1.4)
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putLong(KEY_TIME_LEFT, timeLeftInMillis)
        outState.putBoolean(KEY_IS_RUNNING, isTimerRunning)
    }

    override fun onStart() { super.onStart(); Log.d(TAG, "AdaptacionActivity -> onStart") }
    override fun onResume() { super.onResume(); Log.d(TAG, "AdaptacionActivity -> onResume") }
    override fun onPause() { super.onPause(); Log.d(TAG, "AdaptacionActivity -> onPause") }
    override fun onStop() { super.onStop(); Log.d(TAG, "AdaptacionActivity -> onStop") }
    override fun onDestroy() {
        super.onDestroy()
        timer?.cancel() // Evita fugas de memoria al destruir
        Log.d(TAG, "AdaptacionActivity -> onDestroy")
    }
}