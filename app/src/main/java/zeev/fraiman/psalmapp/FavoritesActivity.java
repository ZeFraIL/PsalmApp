package zeev.fraiman.psalmapp;

// אקטיביטי המציג רשימה של פרקים מועדפים.

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class FavoritesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);
    }
}