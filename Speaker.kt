
package com.edith.assistant

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class Speaker(context: Context) {

    private var ready = false
    private lateinit var tts: TextToSpeech

    init {
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts.language = Locale.getDefault()
                ready = true
            }
        }
    }

    fun say(text: String) {
        if (ready) {
            tts.speak(
                text,
                TextToSpeech.QUEUE_FLUSH,
                null,
                "edith"
            )
        }
    }

    fun shutdown() {
        if (::tts.isInitialized) {
            tts.stop()
            tts.shutdown()
        }
    }
}
