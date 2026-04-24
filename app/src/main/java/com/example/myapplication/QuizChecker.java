package com.example.myapplication;

import java.util.List;

public class QuizChecker {

    public static boolean isCorrect(List<String> userAnswers, List<String> correctAnswers) {
        if (userAnswers == null || correctAnswers == null) return false;
        if (userAnswers.size() != correctAnswers.size()) return false;

        for (int i = 0; i < correctAnswers.size(); i++) {
            if (!normalize(userAnswers.get(i)).equals(normalize(correctAnswers.get(i)))) {
                return false;
            }
        }

        return true;
    }

    private static String normalize(String text) {
        if (text == null) return "";
        return text.replace(" ", "").trim().toLowerCase();
    }
}