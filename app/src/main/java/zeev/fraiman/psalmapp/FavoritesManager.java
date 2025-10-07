package zeev.fraiman.psalmapp;

// מחלקה לניהול רשימת המועדפים, השמורים ב-SharedPreferences.

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class FavoritesManager {
    private static final String PREFS_NAME = "psalms_favorites";
    private static final String FAVORITES_KEY = "favorites";

    private SharedPreferences prefs;
    private Gson gson;

    public FavoritesManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public List<Integer> getFavorites() {
        String json = prefs.getString(FAVORITES_KEY, null);
        if (json == null) {
            return new ArrayList<>();
        }
        Type type = new TypeToken<ArrayList<Integer>>() {}.getType();
        return gson.fromJson(json, type);
    }

    public void addFavorite(int chapterNum) {
        List<Integer> favorites = getFavorites();
        if (!favorites.contains(chapterNum)) {
            favorites.add(chapterNum);
            saveFavorites(favorites);
        }
    }

    public void removeFavorite(int chapterNum) {
        List<Integer> favorites = getFavorites();
        favorites.remove(Integer.valueOf(chapterNum));
        saveFavorites(favorites);
    }

    private void saveFavorites(List<Integer> favorites) {
        String json = gson.toJson(favorites);
        prefs.edit().putString(FAVORITES_KEY, json).apply();
    }
}