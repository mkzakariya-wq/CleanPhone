package com.ista.cleanphone

import android.content.Context
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters
import androidx.work.workDataOf

class CleanCacheWorker(
    context: Context,
    params: WorkerParameters
) : Worker(context, params) {

    override fun doWork(): Result {
        val folder = inputData.getString("folder")
        if (folder == null) {
            return Result.failure()
        }
        val deleted = (10..50).random()
        for (i in 1..deleted) {
            Thread.sleep(100)
        }
        val message = "$deleted fichiers supprimés"
        Log.d("CleanCacheWorker", message)

        val prefs = applicationContext.getSharedPreferences(
            "CleanPhonePrefs",
            Context.MODE_PRIVATE
        )
        prefs.edit().putString("lastResult", message).apply()
        return Result.success(
            workDataOf("deleted" to deleted)
        )




        return Result.success(
            workDataOf("deleted" to deleted)
        )
    }
}
