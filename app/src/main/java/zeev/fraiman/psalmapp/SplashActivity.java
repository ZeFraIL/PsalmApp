package zeev.fraiman.psalmapp;

// מסך פתיחה. מטרתו להציג את הלוגו והכותרת, ובזמן הזה לטעון את ספר תהילים לקובץ מסד הנתונים.

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SplashActivity extends AppCompatActivity {

    private static final long SPLASH_DELAY = 5000; // ms
    private MediaPlayer mp;
    private SharedPreferences prefs;
    private Intent go;
    private CountDownTimer cdt;
    private ImageView ivLogo;
    private TextView tvQuote;
    private Button bStart;

    private final List<String> quotes = Collections.unmodifiableList(Arrays.asList(
            "שִׁיר הַמַּעֲלוֹת: מִמַּעֲמַקִּים קְרָאתִיךָ ה׳",
            "ה׳ רֹעִי, לֹא אֶחְסָר",
            "תְּהִלָּה לְדָוִד: אֶרְחָמְךָ ה׳ חִזְקִי"
    ));

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        prefs = getSharedPreferences("psalms_prefs", MODE_PRIVATE);
        if (prefs.getInt("db_version", 1) < PsalmsDBHelper.DB_VER) {
            prefs.edit().putBoolean("txt_loaded", false).apply();
            prefs.edit().putInt("db_version", PsalmsDBHelper.DB_VER).apply();
        }

        playSoundIfAllowed();

        initComponents();
        cdt.start();

        bStart.setOnClickListener(v -> {
            cdt.cancel();
            startActivity(go);
        });
    }

    private void initComponents() {
        bStart = findViewById(R.id.bStart);
        ivLogo = findViewById(R.id.ivLogo);
        tvQuote = findViewById(R.id.tvQuote);
        int i = (int) (Math.random() * quotes.size());
        tvQuote.setText(quotes.get(i));
        ivLogo.animate().alpha(0f).setDuration(SPLASH_DELAY).start();
        go = new Intent(this, MainActivity.class);
        cdt = new CountDownTimer(SPLASH_DELAY, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
            }

            @Override
            public void onFinish() {
                startActivity(go);
            }
        };

        if (!prefs.getBoolean("txt_loaded", false)) {
            loadRawTextToDB();
        } else {
            tvQuote.setText("המידע כבר נטען");
        }
    }

    private void playSoundIfAllowed() {
        boolean allowed = prefs.getBoolean("sound_splash", true);
        if (!allowed) return;

        mp = MediaPlayer.create(this, R.raw.psalm_melody);
        mp.setVolume(0.4f, 0.4f);
        mp.setLooping(false);
    }

    private int hebrewToNumber(String hebrew) {
        int total = 0;
        for (char c : hebrew.toCharArray()) {
            switch (c) {
                case 'א': total += 1; break;
                case 'ב': total += 2; break;
                case 'ג': total += 3; break;
                case 'ד': total += 4; break;
                case 'ה': total += 5; break;
                case 'ו': total += 6; break;
                case 'ז': total += 7; break;
                case 'ח': total += 8; break;
                case 'ט': total += 9; break;
                case 'י': total += 10; break;
                case 'כ': case 'ך': total += 20; break;
                case 'ל': total += 30; break;
                case 'מ': case 'ם': total += 40; break;
                case 'נ': case 'ן': total += 50; break;
                case 'ס': total += 60; break;
                case 'ע': total += 70; break;
                case 'פ': case 'ף': total += 80; break;
                case 'צ': case 'ץ': total += 90; break;
                case 'ק': total += 100; break;
                case 'ר': total += 200; break;
                case 'ש': total += 300; break;
                case 'ת': total += 400; break;
            }
        }
        return total;
    }

    private void loadRawTextToDB() {
        new Thread(() -> {
            try {
                runOnUiThread(() -> tvQuote.setText("טוען מידע..."));
                Context appContext = getApplicationContext();
                PsalmsDataManager dm = new PsalmsDataManager(appContext);
                int verseCount = 0;

                try (BufferedReader br = new BufferedReader(
                        new InputStreamReader(appContext.getResources().openRawResource(R.raw.tehilim), "UTF-8"))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        line = line.trim();
                        if (line.isEmpty() || !line.contains(",")) {
                            continue; 
                        }

                        String[] parts = line.split(" ", 2);
                        if (parts.length < 2) {
                            continue; 
                        }

                        String[] verseMarkers = parts[0].split(",");
                        if (verseMarkers.length < 2) {
                            continue; 
                        }
                        
                        int chapter = hebrewToNumber(verseMarkers[0]);
                        int verse = hebrewToNumber(verseMarkers[1]);
                        String text = parts[1];
                        String strippedText = StringUtils.stripNikud(text);
                        
                        if (chapter > 0 && verse > 0) {
                            dm.insertVerse(chapter, verse, text, strippedText);
                            verseCount++;
                        }
                    }
                }

                final int finalVerseCount = verseCount;
                Log.d("SplashActivity", "Load complete. " + finalVerseCount + " verses inserted.");
                
                prefs.edit().putBoolean("txt_loaded", true).apply();
                runOnUiThread(() -> tvQuote.setText("טעינה הושלמה! " + finalVerseCount + " פסוקים נטענו."));

            } catch (Exception e) {
                Log.e("SplashActivity", "Error loading data to DB", e);
                final String errorMessage = e.toString();
                runOnUiThread(() -> tvQuote.setText("שגיאה: " + errorMessage));
                e.printStackTrace();
            }
        }).start();
    }
}