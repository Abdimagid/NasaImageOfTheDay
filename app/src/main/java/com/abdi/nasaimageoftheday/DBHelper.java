package com.abdi.nasaimageoftheday;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "nasa.db";
    public static final int DATABASE_VERSION = 1;

    public static final String TABLE_FAVOURITES = "favourites";
    public static final String COL_ID = "_id";
    public static final String COL_DATE = "date";
    public static final String COL_TITLE = "title";
    public static final String COL_URL = "url";
    public static final String COL_HDURL = "hdurl";
    public static final String COL_EXPLANATION = "explanation";

    private static final String SQL_CREATE =
            "CREATE TABLE favourites (_id INTEGER PRIMARY KEY AUTOINCREMENT, date TEXT, title TEXT, url TEXT, hdurl TEXT, explanation TEXT);";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQL_CREATE);
    }

    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS favourites");
        onCreate(db);
    }
}
