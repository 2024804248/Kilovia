package com.example.kilovia;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "KiloviaBills.db";
    private static final int DB_VERSION = 1;
    public static final String TABLE = "bills";
    public DatabaseHelper(Context context) { super(context, DB_NAME, null, DB_VERSION); }
    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " (id INTEGER PRIMARY KEY AUTOINCREMENT, month TEXT NOT NULL, usage INTEGER NOT NULL, charges REAL NOT NULL, rebate REAL NOT NULL, finalCost REAL NOT NULL)");
    }
    @Override public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) { db.execSQL("DROP TABLE IF EXISTS " + TABLE); onCreate(db); }
    public boolean insertBill(String month, int usage, double charges, double rebate, double finalCost) {
        ContentValues v = new ContentValues(); v.put("month", month); v.put("usage", usage); v.put("charges", charges); v.put("rebate", rebate); v.put("finalCost", finalCost);
        return getWritableDatabase().insert(TABLE, null, v) != -1;
    }
    public Cursor getAllBills() { return getReadableDatabase().rawQuery("SELECT id, month, finalCost FROM " + TABLE + " ORDER BY id DESC", null); }
    public Cursor getBill(int id) { return getReadableDatabase().rawQuery("SELECT * FROM " + TABLE + " WHERE id=?", new String[]{String.valueOf(id)}); }
    public boolean updateBill(int id, String month, int usage, double charges, double rebate, double finalCost) {
        ContentValues v = new ContentValues(); v.put("month", month); v.put("usage", usage); v.put("charges", charges); v.put("rebate", rebate); v.put("finalCost", finalCost);
        return getWritableDatabase().update(TABLE, v, "id=?", new String[]{String.valueOf(id)}) > 0;
    }
    public boolean deleteBill(int id) { return getWritableDatabase().delete(TABLE, "id=?", new String[]{String.valueOf(id)}) > 0; }
}
