package avin.avinash.productdetails;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;


public class Database_Connection extends SQLiteOpenHelper{

    public static final String DATABASE_NAME = "AllDetails.db";
    public static final String Chines = "chines";
    public static final String Indian = "indian";
    public static final String Others = "others";
    public static final String CONTACTS_COLUMN_ID = "id";
    public static final String Col_Company = "companyname";
    public static final String Col_Price = "price";
    public static final String Product_Name = "productname";


    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("create table if not exists chines" + "(id integer primary key, companyname text,companyproduct text,price number)");
        db.execSQL("create table if not exists indian" + "(id integer primary key, companyname text,companyproduct text,price number)");
        db.execSQL("create table if not exists other" + "(id integer primary key, companyname text,companyproduct text,price number)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS chines");
        db.execSQL("DROP TABLE IF EXISTS indian");
        db.execSQL("DROP TABLE IF EXISTS other");
        onCreate(db);
    }

    public boolean insertchines(String Companyname, String Product, long price){
        SQLiteDatabase db = this.getWritableDatabase();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(Col_Company, Companyname);
            contentValues.put(Product_Name, Product);
            contentValues.put(Col_Price, price);
            db.insert(Chines, null, contentValues);
            return true;
        } catch (Exception e){
            return false;
        }
    }

    public Cursor getchinesData(){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor res = db.rawQuery("select * from chines",null);
        return res;
    }

    public Database_Connection(Context context){
        super(context, DATABASE_NAME, null,1);
    }

    public Database_Connection(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    public Database_Connection(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version, @Nullable DatabaseErrorHandler errorHandler) {
        super(context, name, factory, version, errorHandler);
    }
}
