package zeev.fraiman.psalmapp;

// מחלקה זו היא המתווך בין האפליקציה למסד הנתונים. היא מספקת פונקציות להוספת מידע ולחיפוש.

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class PsalmsDataManager {
    private final PsalmsDBHelper helper;

    public PsalmsDataManager(Context ctx) {
        helper = new PsalmsDBHelper(ctx);
    }

    // Метод обновлен для вставки и оригинального, и очищенного текста
    public void insertVerse(int chapter, int verse, String text, String strippedText) {
        SQLiteDatabase db = helper.getWritableDatabase();
        db.execSQL("INSERT INTO " + PsalmsDBHelper.TABLE + " (" +
                        PsalmsDBHelper.COL_CHAPTER + "," +
                        PsalmsDBHelper.COL_VERSE + "," +
                        PsalmsDBHelper.COL_TEXT + "," +
                        PsalmsDBHelper.COL_TEXT_STRIPPED + ") VALUES (?,?,?,?)",
                new Object[]{chapter, verse, text, strippedText});
    }

    /* שליפת פרק שלם */
    public List<PsalmVerse> getChapter(int chapterNum) {
        List<PsalmVerse> list = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + PsalmsDBHelper.TABLE +
                        " WHERE " + PsalmsDBHelper.COL_CHAPTER + "=?" +
                        " ORDER BY " + PsalmsDBHelper.COL_VERSE,
                new String[]{String.valueOf(chapterNum)});
        while (c.moveToNext()) {
            int v = c.getInt(c.getColumnIndexOrThrow(PsalmsDBHelper.COL_VERSE));
            String txt = c.getString(c.getColumnIndexOrThrow(PsalmsDBHelper.COL_TEXT));
            list.add(new PsalmVerse(chapterNum, v, txt));
        }
        c.close();
        return list;
    }

    // Поиск теперь идет по колонке с очищенным текстом
    public List<Integer> searchChaptersByText(String word) {
        List<Integer> res = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        // Запрос изменен на поиск по COL_TEXT_STRIPPED
        Cursor c = db.rawQuery("SELECT DISTINCT " + PsalmsDBHelper.COL_CHAPTER +
                        " FROM " + PsalmsDBHelper.TABLE +
                        " WHERE " + PsalmsDBHelper.COL_TEXT_STRIPPED + " LIKE ?",
                new String[]{"%" + word + "%"});
        while (c.moveToNext()) {
            res.add(c.getInt(0));
        }
        c.close();
        return res;
    }
}