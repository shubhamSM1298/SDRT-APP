package com.example.sdrt;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class DBHelper extends SQLiteOpenHelper {

    private Context context;

    public DBHelper(@Nullable Context context) {

        super(context, "Lib.db", null, 1);
    }

    @Override
    public void onCreate(@NonNull SQLiteDatabase Admin) {
        Admin.execSQL("create Table teachers(id INTEGER primary key AUTOINCREMENT,name TEXT ,address TEXT,phone TEXT,email TEXT,gender TEXT,password TEXT)");
        Admin.execSQL("create Table students(id INTEGER primary key AUTOINCREMENT,name TEXT,address TEXT,contact TEXT,email TEXT,gender TEXT,bookid TEXT,password TEXT)");
        Admin.execSQL("create Table books(id INTEGER primary key AUTOINCREMENT,name TEXT,auther TEXT,year TEXT,pages TEXT)");
        Admin.execSQL("create Table stubook(Bookid TEXT,name TEXT,date TEXT)");
        Admin.execSQL("create Table LoginCredentials(name TEXT,password TEXT)");
    }

    @Override
    public void onUpgrade(@NonNull SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("drop Table if exists teachers");
        sqLiteDatabase.execSQL("drop Table if exists students");
        sqLiteDatabase.execSQL("drop table if exists books");
        sqLiteDatabase.execSQL("drop table if exists stubook");
    }

    public Cursor viewBook() {
        SQLiteDatabase sq = this.getWritableDatabase();
        Cursor cr = sq.rawQuery("Select*from books", null);
        return cr;
    }

    public boolean AddTeacher(String name,  String address, String phone, String email, String gender, String pass) {
        SQLiteDatabase ds = this.getWritableDatabase();
        ContentValues ct = new ContentValues();

        ct.put("name", name);
        ct.put("address", address);
        ct.put("phone", phone);
        ct.put("email", email);
        ct.put("gender", gender);
        ct.put("password", pass);
        long result = ds.insert("teachers", null, ct);
        return result != -1;
    }

    public boolean AddStudent(String name, String address, String Contact, String Email, String gender, String pass) {
        SQLiteDatabase ds = this.getWritableDatabase();
        ContentValues ct = new ContentValues();
        ct.put("name", name);
        ct.put("address", address);
        ct.put("contact", Contact);
        ct.put("email", Email);
        ct.put("gender", gender);
        ct.put("password", pass);
        long result = ds.insert("students", null, ct);
        return result != -1;
    }

    public Cursor getTeachers() {
        SQLiteDatabase sd = this.getWritableDatabase();
        Cursor csr = sd.rawQuery("Select * from teachers", null);
        return csr;
    }
    public Cursor borrowbook() {
        SQLiteDatabase sd = this.getWritableDatabase();
        Cursor csr = sd.rawQuery("Select*from attendance ", null);
        return csr;
    }
    public Cursor getStudents() {
        SQLiteDatabase sd = this.getWritableDatabase();
        Cursor csr = sd.rawQuery("Select*from students", null);
        return csr;
    }


    void addBook(String title, String author, Integer year, int pages){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("name", title);
        cv.put("auther", author);
        cv.put("year",year);
        cv.put("pages", pages);
        long result = db.insert("books",null, cv);
        if(result == -1){
            Toast.makeText(context, "Failed", Toast.LENGTH_SHORT).show();
        }else {
            Toast.makeText(context, "Added Successfully!", Toast.LENGTH_SHORT).show();
        }
    }

    boolean issueBook(String title, String author, String year){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("name", title);
        cv.put("Bookid", author);
        cv.put("date",year);
        long result = db.insert("stubook",null, cv);
        return result != -1;
    }
    public Cursor getName() {
        SQLiteDatabase sd = this.getWritableDatabase();
        Cursor csr = sd.rawQuery("Select*from stubook", null);
        return csr;
    }
    Cursor readAllData(){
        String query = "SELECT * FROM Books";
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = null;
        if(db != null){
            cursor = db.rawQuery(query, null);
        }
        return cursor;
    }

    void updateData(String row_id, String title, String author, String pages){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", title);
        cv.put("auther", author);
        cv.put("pages", pages);

        long result = db.update("books", cv, "id=?", new String[]{row_id});
        if(result == -1){
            Toast.makeText(context, "Failed", Toast.LENGTH_SHORT).show();
        }else {
            Toast.makeText(context, "Updated Successfully!", Toast.LENGTH_SHORT).show();
        }

    }

    void deleteOneRow(String row_id){
        SQLiteDatabase db = this.getWritableDatabase();
        long result = db.delete("books", "id=?", new String[]{row_id});
        if(result == -1){
            Toast.makeText(context, "Failed to Delete.", Toast.LENGTH_SHORT).show();
        }else{
            Toast.makeText(context, "Successfully Deleted.", Toast.LENGTH_SHORT).show();
        }
    }

    void deleteAllData(){
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM books");
    }

}