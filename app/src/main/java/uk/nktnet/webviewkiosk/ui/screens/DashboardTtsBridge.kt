package uk.nktnet.webviewkiosk.ui.screens

import android.content.Context
import android.speech.tts.TextToSpeech
import android.webkit.JavascriptInterface
import java.util.Locale

class DashboardTtsBridge(context: Context) {

    private var tts: TextToSpeech? = null
    private var siap = false

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val hasil = tts?.setLanguage(Locale("id", "ID"))
                siap = hasil != TextToSpeech.LANG_MISSING_DATA &&
                       hasil != TextToSpeech.LANG_NOT_SUPPORTED
            }
        }
    }

    @JavascriptInterface
    fun speak(teks: String) {
        if (siap && teks.isNotBlank()) {
            tts?.speak(
                teks,
                TextToSpeech.QUEUE_FLUSH,
                null,
                "tirawan_audio"
            )
        }
    }

    @JavascriptInterface
    fun stop() {
        tts?.stop()
    }
}
