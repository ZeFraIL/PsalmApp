package zeev.fraiman.psalmapp;

import android.content.Context;
import android.speech.tts.TextToSpeech;
import java.util.Locale;

public class TextToSpeechManager {
    private TextToSpeech tts;

    public TextToSpeechManager(Context ctx) {
        tts = new TextToSpeech(ctx, status -> {
            if (status == TextToSpeech.SUCCESS)
                tts.setLanguage(new Locale("he"));
        });
    }

    public void speak(String text) {
        if (text == null) return;
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null);
    }

    public void shutdown() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
    }
}