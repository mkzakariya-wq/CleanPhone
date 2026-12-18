package com.ista.cleanphone

import android.os.Bundle
import android.widget.TextView
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.concurrent.TimeUnit
import androidx.work.Constraints
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf

class MainActivity : AppCompatActivity() {

    private lateinit var tvResult: TextView
    private var id = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        tvResult = findViewById(R.id.tvResult)

        val btnClean = findViewById<Button>(R.id.btnClean)

        val constraints = Constraints.Builder()
            .setRequiresCharging(true)
            .setRequiresBatteryNotLow(true)
            .build()

        btnClean.setOnClickListener {

            val request = OneTimeWorkRequestBuilder<CleanCacheWorker>()
                .setInputData(workDataOf("folder" to "images"))
                .setConstraints(constraints)
                .setInitialDelay(5, TimeUnit.SECONDS)
                .build()
            id = request.id.toString()
            WorkManager.getInstance(this).enqueue(request)

            val btnCancel = findViewById<Button>(R.id.btnCancel)

            btnCancel.setOnClickListener {
                WorkManager.getInstance(this)
                .cancelWorkById(java.util.UUID.fromString(id))
            }
        }
    }

    override fun onResume() {
        super.onResume()
        val prefs = getSharedPreferences(
            "CleanPhonePrefs",
            MODE_PRIVATE
        )
        val result = prefs.getString(
            "lastResult",
            "aucun"
        )
        tvResult.text = "Dernier nettoyage : $result"
    }
}
