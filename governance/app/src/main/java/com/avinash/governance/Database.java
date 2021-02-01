package com.avinash.governance;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.strictmode.SqliteObjectLeakedViolation;
import android.util.Log;

public class Database extends SQLiteOpenHelper {
    private static String DBNAME = "Governance";
    private static int VERSION = 1;

    //private String TAG="DBACCESS";
    public Database(Context context) {
        super(context, DBNAME, null, VERSION);
    }

    private void dropTables(SQLiteDatabase db) {
        db.execSQL("drop table Governance");
    }

    private void createTablesLand(SQLiteDatabase db) {
        db.execSQL("create table Landlord(UserId varchar,Password varchar)");
        //Log.i(TAG, "createTables: message table created ####");
    }

    private void insertTableLanad(SQLiteDatabase db, String uid, String password) {
        db.execSQL("insert into Landlord(UserId,Password) values('" + uid + "','" + password + "')");
        //Log.i(TAG, "createTables: message records insertion done #####");
    }

    private void createTablesTen(SQLiteDatabase db) {
        db.execSQL("create table Tenents(UserId varchar, password varchar)");
    }

    private void insertTableTent(SQLiteDatabase db, String uid, String password) {
        db.execSQL("insert into Tenents(UserId,Password) values('" + uid + "','" + password + "')");
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        //Log.i(TAG, "onCreate: ### Creating message Database ###");
        createTablesLand(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int i, int i1) {
        //Log.i(TAG, "onUpgrade: Upgrading message db ######");
        dropTables(db);
        createTablesLand(db);
        insertTableLanad(db, "userid", "password");
        createTablesTen(db);
        insertTableTent(db, "userid", "password");
    }
}
