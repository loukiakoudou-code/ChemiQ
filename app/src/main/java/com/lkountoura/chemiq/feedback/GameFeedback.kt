package com.lkountoura.chemiq.feedback

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import com.lkountoura.chemiq.usecase.settingsUseCase.ObserveSettingsUseCase
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class GameFeedback @Inject constructor(
    @param:ApplicationContext val context: Context,
    val observeSettingsUseCase: ObserveSettingsUseCase,
) {

    private val toneGenerator = ToneGenerator(AudioManager.STREAM_MUSIC, 80)

    suspend fun playCorrect() {
        val settings = observeSettingsUseCase.execute().first()

        if (settings.soundEnabled) {
            toneGenerator.startTone(ToneGenerator.TONE_PROP_ACK, 150)
        }
        if (settings.vibrationEnabled) {
            vibrate(milliseconds = 40)
        }
    }

    suspend fun playWrong() {
        val settings = observeSettingsUseCase.execute().first()

        if (settings.soundEnabled) {
            toneGenerator.startTone(ToneGenerator.TONE_PROP_NACK, 300)
        }
        if (settings.vibrationEnabled) {
            vibrate(milliseconds = 250)
        }
    }

    fun release() {
        toneGenerator.release()
    }

    private fun vibrate(milliseconds: Long) {
        val vibrator = context.getSystemService(Vibrator::class.java)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(
                VibrationEffect.createOneShot(milliseconds, VibrationEffect.DEFAULT_AMPLITUDE)
            )
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(milliseconds)
        }
    }
}