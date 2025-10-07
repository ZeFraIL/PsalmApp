package zeev.fraiman.psalmapp;

// מחלקה זו מנהלת את יצירת מסד הנתונים (SQLite) ושדרוגו.

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class PsalmsDBHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "psalms.db";
    // Версия БД увеличена до 2, чтобы вызвать onUpgrade
    public static final int DB_VER = 2;

    public static final String TABLE = "verses";
    public static final String COL_ID = "_id";
    public static final String COL_CHAPTER = "chapter";
    public static final String COL_VERSE = "verse";
    public static final String COL_TEXT = "text";
    // Новая колонка для текста без огласовок
    public static final String COL_TEXT_STRIPPED = "text_stripped";

    public PsalmsDBHelper(Context ctx) {
        super(ctx, DB_NAME, null, DB_VER);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABLE + "(" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COL_CHAPTER + " INTEGER," +
                COL_VERSE + " INTEGER," +
                COL_TEXT + " TEXT," +
                COL_TEXT_STRIPPED + " TEXT)";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }
}