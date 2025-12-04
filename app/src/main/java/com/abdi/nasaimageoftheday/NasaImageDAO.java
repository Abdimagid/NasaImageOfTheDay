package com.abdi.nasaimageoftheday;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

/**
 * This class handles all database actions for NASA images.
 * It is used to save items, load saved items, and delete items.
 */
public class NasaImageDAO {

    private DBHelper dbHelper;

    /**
     * Makes a new DAO object so the app can work with the database.
     */
    public NasaImageDAO(Context context) {
        dbHelper = new DBHelper(context);
    }

    /**
     * Saves one NASA image into the favourites table.
     * @return the row ID of the saved record
     */
    public long insert(NasaImage image) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DBHelper.COL_DATE, image.getDate());
        values.put(DBHelper.COL_TITLE, image.getTitle());
        values.put(DBHelper.COL_URL, image.getUrl());
        values.put(DBHelper.COL_HDURL, image.getHdUrl());
        values.put(DBHelper.COL_EXPLANATION, image.getExplanation());

        long id = db.insert(DBHelper.TABLE_FAVOURITES, null, values);
        db.close();
        return id;
    }

    /**
     * Loads every saved NASA image from the database and returns them in a list.
     */
    public List<NasaImage> getAll() {
        List<NasaImage> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.query(DBHelper.TABLE_FAVOURITES, null, null, null, null, null, DBHelper.COL_DATE + " DESC");

        while (c.moveToNext()) {
            NasaImage img = new NasaImage();
            img.setId(c.getLong(c.getColumnIndexOrThrow(DBHelper.COL_ID)));
            img.setDate(c.getString(c.getColumnIndexOrThrow(DBHelper.COL_DATE)));
            img.setTitle(c.getString(c.getColumnIndexOrThrow(DBHelper.COL_TITLE)));
            img.setUrl(c.getString(c.getColumnIndexOrThrow(DBHelper.COL_URL)));
            img.setHdUrl(c.getString(c.getColumnIndexOrThrow(DBHelper.COL_HDURL)));
            img.setExplanation(c.getString(c.getColumnIndexOrThrow(DBHelper.COL_EXPLANATION)));
            list.add(img);
        }

        c.close();
        db.close();
        return list;
    }

    /**
     * Deletes one saved NASA image using its database ID.
     */
    public void delete(long id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(DBHelper.TABLE_FAVOURITES, DBHelper.COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }
}
