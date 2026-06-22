package com.prototype.to_dolist;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "TodoDB";
    private static final int DATABASE_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String query =
                "CREATE TABLE tasks (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "item TEXT," +
                        "completed INTEGER DEFAULT 0" +
                        ")";

        db.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion,
                          int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS tasks");
        onCreate(db);
    }

    // Add Task
    public void addTask(String item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("item", item);
        db.insert("tasks", null, values);
        db.close();
    }

    // Get All Tasks
    public ArrayList<Task> getAllTasks() {
        ArrayList<Task> taskList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM tasks ORDER BY id DESC",
                null
        );
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(
                        cursor.getColumnIndexOrThrow("id"));
                String item = cursor.getString(
                        cursor.getColumnIndexOrThrow("item"));
                boolean completed =
                        cursor.getInt(
                                cursor.getColumnIndexOrThrow("completed")
                        ) == 1;
                taskList.add(
                        new Task(
                                id,
                                item,
                                completed
                        )
                );
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return taskList;
    }

    // Delete Task
    public void deleteTask(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(
                "tasks",
                "id=?",
                new String[]{
                        String.valueOf(id)
                }
        );
        db.close();
    }

    // Edit Task
    public void updateTask(int id,
                           String item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("item", item);
        db.update("tasks", values, "id=?", new String[]{
                        String.valueOf(id)
                }
        );
        db.close();
    }

    // Update Checkbox
    public void updateStatus(int id, boolean completed) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(
                "completed",
                completed ? 1 : 0
        );
        db.update("tasks", values, "id=?", new String[]{
                String.valueOf(id)
                }
        );
        db.close();
    }
}