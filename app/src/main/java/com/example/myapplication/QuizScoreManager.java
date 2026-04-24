package com.example.myapplication;

public class QuizScoreManager {

    public static void updateScore(QuizEntity quiz, boolean isCorrect) {
        int change;

        if (isCorrect) {
            if ("BLANK".equals(quiz.type)) {
                change = 5;
            } else {
                change = 2;
            }
        } else {
            change = -3;
        }

        quiz.score = Math.max(-100, Math.min(100, quiz.score + change));
        quiz.lastSolvedAt = System.currentTimeMillis();
    }
}