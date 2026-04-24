package com.example.myapplication;

import android.content.Context;

import androidx.room.Room;

public class DatabaseProvider {

    private static AppDatabase db;

    public static AppDatabase getDatabase(Context context) {
        if (db == null) {
            db = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "history_quiz_db"
            ).build();
        }

        return db;
    }
}