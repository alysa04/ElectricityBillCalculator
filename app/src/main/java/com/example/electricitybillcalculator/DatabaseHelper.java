package com.example.electricitybillcalculator;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "ElectricityBill.db";
    public static final String TABLE_NAME = "bill";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(
                "CREATE TABLE " + TABLE_NAME +
                        "(id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "month TEXT," +
                        "unit INTEGER," +
                        "rebate REAL," +
                        "total REAL," +
                        "finalcost REAL)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion,
                          int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public boolean insertData(String month,
                              int unit,
                              double rebate,
                              double total,
                              double finalcost) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();

        cv.put("month", month);
        cv.put("unit", unit);
        cv.put("rebate", rebate);
        cv.put("total", total);
        cv.put("finalcost", finalcost);

        long result =
                db.insert(TABLE_NAME,
                        null,
                        cv);

        return result != -1;
    }

    public Cursor getAllData() {

        SQLiteDatabase db =
                this.getWritableDatabase();

        return db.rawQuery(
                "SELECT * FROM " + TABLE_NAME,
                null);
    }

    public Cursor getOneData(String id) {

        SQLiteDatabase db =
                this.getWritableDatabase();

        return db.rawQuery(
                "SELECT * FROM "
                        + TABLE_NAME
                        + " WHERE id=?",
                new String[]{id});
    }

    public Integer deleteData(String id) {

        SQLiteDatabase db =
                this.getWritableDatabase();

        return db.delete(
                TABLE_NAME,
                "id=?",
                new String[]{id});
    }

    public boolean updateData(String id,
                              String month,
                              int unit,
                              double rebate,
                              double total,
                              double finalcost) {

        SQLiteDatabase db =
                this.getWritableDatabase();

        ContentValues cv =
                new ContentValues();

        cv.put("month", month);
        cv.put("unit", unit);
        cv.put("rebate", rebate);
        cv.put("total", total);
        cv.put("finalcost", finalcost);

        db.update(TABLE_NAME,
                cv,
                "id=?",
                new String[]{id});

        return true;
    }
}