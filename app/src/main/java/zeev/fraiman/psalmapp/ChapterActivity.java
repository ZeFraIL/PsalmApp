package zeev.fraiman.psalmapp;

// אקטיביטי המציג את כל הפסוקים של פרק נבחר.

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ChapterActivity extends AppCompatActivity {

    private RecyclerView versesRv;
    private VerseAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chapter);

        int chapterNum = getIntent().getIntExtra("chapter_num", 0);
        if (chapterNum > 0) {
            setTitle("פרק " + chapterNum);
            PsalmsDataManager dm = new PsalmsDataManager(this);
            List<PsalmVerse> verses = dm.getChapter(chapterNum);

            versesRv = findViewById(R.id.versesRv);
            versesRv.setLayoutManager(new LinearLayoutManager(this));
            adapter = new VerseAdapter(this, verses);
            versesRv.setAdapter(adapter);
        }
    }
}