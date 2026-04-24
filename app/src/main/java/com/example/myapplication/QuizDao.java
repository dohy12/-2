package com.example.myapplication;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface QuizDao {

    @Insert
    void insert(QuizEntity quiz);

    @Update
    void update(QuizEntity quiz);

    @Query("SELECT * FROM quiz")
    List<QuizEntity> getAll();

    @Query(
            "SELECT * FROM quiz " +
                    "WHERE type = :type " +
                    "ORDER BY score ASC, lastSolvedAt ASC, RANDOM() " +
                    "LIMIT 20"
    )
    List<QuizEntity> getByType(String type);
    @Query(
            "SELECT * FROM quiz " +
                    "WHERE era = :era AND type = :type " +
                    "ORDER BY score ASC, lastSolvedAt ASC, RANDOM() " +
                    "LIMIT 20"
    )
    List<QuizEntity> getByEraAndType(String era, String type);

    @Query(
            "SELECT * FROM quiz " +
                    "ORDER BY score ASC, lastSolvedAt ASC, RANDOM() " +
                    "LIMIT 20"
    )
    List<QuizEntity> getRandomAll();

    @Query(
            "SELECT * FROM quiz " +
                    "WHERE era = :era " +
                    "ORDER BY score ASC, lastSolvedAt ASC, RANDOM() " +
                    "LIMIT 20"
    )
    List<QuizEntity> getRandomByEra(String era);

    @Query("SELECT COUNT(*) FROM quiz")
    int getCount();
}