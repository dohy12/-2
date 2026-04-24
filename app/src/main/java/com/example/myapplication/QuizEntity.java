package com.example.myapplication;

import java.util.List;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import androidx.room.Ignore;

@Entity(tableName = "quiz")
public class QuizEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String question;
    public String type;
    public String era;
    public String category;
    public List<String> answers;

    public int score;
    public long lastSolvedAt;

    public String explanation;

    @Ignore
    public boolean answered = false;


}