package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class TaskRepository {

    private final DBHelper dbHelper;

    public TaskRepository(Context context) {
        dbHelper = new DBHelper(context);
    }

    public void addTask(String title, String deadline, String category){

        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues cv = new ContentValues();

        cv.put("title", title);
        cv.put("deadline", deadline);
        cv.put("category", category);

        db.insert("tasks", null, cv);

    }

    public List<Task> getAllTasks() {
        List<Task> tasks = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(
                DBHelper.TABLE_TASKS,
                null,
                null,
                null,
                null,
                null,
                DBHelper.COL_ID + " DESC"
        );

        if (cursor.moveToFirst()) {
            int idIndex = cursor.getColumnIndex(DBHelper.COL_ID);
            int titleIndex = cursor.getColumnIndex(DBHelper.COL_TITLE);
            int deadlineIndex = cursor.getColumnIndex(DBHelper.COL_DEADLINE);
            int categoryIndex = cursor.getColumnIndex(DBHelper.COL_CATEGORY);

            do {
                tasks.add(new Task(
                        cursor.getInt(idIndex),
                        cursor.getString(titleIndex),
                        cursor.getString(deadlineIndex),
                        cursor.getString(categoryIndex)
                ));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return tasks;
    }

    public void deleteAllTasks() {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(DBHelper.TABLE_TASKS, null, null);
        db.close();
    }
}