package avin.avinashsingh.ourproductdeatils;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import androidx.annotation.Nullable;


public class Database_Connection extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "AllDetails.db";
    public static final String Chines = "chines";
    public static final String Indian = "indian";
    public static final String Others = "other";
    public static final String CONTACTS_COLUMN_ID = "id";
    public static final String Col_Company = "companyname";
    public static final String Col_Price = "price";
    public static final String Product_Name = "productname";


    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("create table if not exists chines" + "(id integer primary key, companyproduct text,price number)");
        db.execSQL("create table if not exists indian" + "(id integer primary key, companyproduct text,price number)");
        db.execSQL("create table if not exists other" + "(id integer primary key, companyproduct text,price number)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS chines");
        db.execSQL("DROP TABLE IF EXISTS indian");
        db.execSQL("DROP TABLE IF EXISTS other");
        onCreate(db);
    }

    public boolean insertchines(String Product, int price) {
        SQLiteDatabase db = this.getWritableDatabase();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("companyproduct", Product);
            contentValues.put("price", price);
            db.insert(Chines, null, contentValues);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getchinesData() {
        SQLiteDatabase db = this.getReadableDatabase();
        StringBuffer buffer = new StringBuffer();
        int n = 0;
        Cursor cursor = db.rawQuery("select * from chines", null);
        while (cursor.moveToNext()) {
            String name = cursor.getString(cursor.getColumnIndex("companyproduct"));
            int cid = cursor.getInt(cursor.getColumnIndex("price"));
            int id = cursor.getInt(cursor.getColumnIndex("id"));
            n += 1;
            buffer.append(cid + "-" + name + "-" + id + "\n");
        }
        buffer.append(n);
        return buffer.toString();
    }

    public String getchinesHome() {
        SQLiteDatabase db = this.getReadableDatabase();
        StringBuffer buffer = new StringBuffer();
        int n = 0;
        int tot = 0;
        Cursor cursor = db.rawQuery("select * from chines", null);
        while (cursor.moveToNext()) {
            int cid = cursor.getInt(cursor.getColumnIndex("price"));
            n += 1;
            tot += cid;
        }
        buffer.append(n);
        buffer.append("-");
        buffer.append(tot);
        return buffer.toString();
    }

    public boolean deletechina(int name) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete("chines", "id" + "=" + name, null) > 0;
    }

    public boolean insertIndia(String Product, int price) {
        SQLiteDatabase db = this.getWritableDatabase();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("companyproduct", Product);
            contentValues.put("price", price);
            db.insert(Indian, null, contentValues);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getIndiaData() {
        SQLiteDatabase db = this.getReadableDatabase();
        StringBuffer buffer = new StringBuffer();
        int n = 0;
        Cursor cursor = db.rawQuery("select * from indian", null);
        while (cursor.moveToNext()) {
            String name = cursor.getString(cursor.getColumnIndex("companyproduct"));
            int cid = cursor.getInt(cursor.getColumnIndex("price"));
            int id = cursor.getInt(cursor.getColumnIndex("id"));
            n += 1;
            buffer.append(cid + "-" + name + "-" + id + "\n");
        }
        buffer.append(n);
        return buffer.toString();
    }

    public String getIndiaHome() {
        SQLiteDatabase db = this.getReadableDatabase();
        StringBuffer buffer = new StringBuffer();
        int n = 0;
        int tot = 0;
        Cursor cursor = db.rawQuery("select * from indian", null);
        while (cursor.moveToNext()) {
            int cid = cursor.getInt(cursor.getColumnIndex("price"));
            n += 1;
            tot += cid;
        }
        buffer.append(n);
        buffer.append("-");
        buffer.append(tot);
        return buffer.toString();
    }

    public boolean deleteIndiandata(int name) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete("indian", "id" + "=" + name, null) > 0;
    }

    public boolean insertOthers(String Product, int price) {
        SQLiteDatabase db = this.getWritableDatabase();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("companyproduct", Product);
            contentValues.put("price", price);
            db.insert(Others, null, contentValues);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getOthersData() {
        SQLiteDatabase db = this.getReadableDatabase();
        StringBuffer buffer = new StringBuffer();
        int n = 0;
        Cursor cursor = db.rawQuery("select * from other", null);
        while (cursor.moveToNext()) {
            String name = cursor.getString(cursor.getColumnIndex("companyproduct"));
            int cid = cursor.getInt(cursor.getColumnIndex("price"));
            int id = cursor.getInt(cursor.getColumnIndex("id"));
            n += 1;
            buffer.append(cid + "-" + name + "-" + id + "\n");
        }
        buffer.append(n);
        return buffer.toString();
    }

    public String getOthersHome() {
        SQLiteDatabase db = this.getReadableDatabase();
        StringBuffer buffer = new StringBuffer();
        int n = 0;
        int tot = 0;
        Cursor cursor = db.rawQuery("select * from other", null);
        while (cursor.moveToNext()) {
            int cid = cursor.getInt(cursor.getColumnIndex("price"));
            n += 1;
            tot += cid;
        }
        buffer.append(n);
        buffer.append("-");
        buffer.append(tot);
        return buffer.toString();
    }

    public boolean deleteothers(int name) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete("other", "id" + "=" + name, null) > 0;
    }

    public Database_Connection(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    public Database_Connection(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    public Database_Connection(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version, @Nullable DatabaseErrorHandler errorHandler) {
        super(context, name, factory, version, errorHandler);
    }
}
