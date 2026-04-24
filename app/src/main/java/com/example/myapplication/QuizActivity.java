package com.example.myapplication;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class QuizActivity extends AppCompatActivity {

    ViewPager2 viewPagerQuiz;

    String quizType;
    String era;

    AppDatabase db;
    QuizDao quizDao;
    ExecutorService executor = Executors.newSingleThreadExecutor();

    List<QuizEntity> quizList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        viewPagerQuiz = findViewById(R.id.viewPagerQuiz);

        quizType = getIntent().getStringExtra("quizType");
        era = getIntent().getStringExtra("era");

        if (quizType == null) quizType = "OX";
        if (era == null) era = "전체";

        db = DatabaseProvider.getDatabase(this);
        quizDao = db.quizDao();

        loadQuizFromDb();
    }

    private void loadQuizFromDb() {
        executor.execute(() -> {

            if ("RANDOM".equals(quizType)) {
                if ("전체".equals(era)) {
                    quizList = quizDao.getRandomAll();
                } else {
                    quizList = quizDao.getRandomByEra(era);
                }
            } else {
                if ("전체".equals(era)) {
                    quizList = quizDao.getByType(quizType);
                } else {
                    quizList = quizDao.getByEraAndType(era, quizType);
                }
            }

            runOnUiThread(() -> {
                if (quizList == null || quizList.isEmpty()) {
                    Toast.makeText(this, "문제가 없습니다", Toast.LENGTH_SHORT).show();
                    finish();
                    return;
                }

                QuizPagerAdapter adapter = new QuizPagerAdapter(quizList, (quiz, correct) -> {
                    updateScoreAndSave(quiz, correct);
                });

                viewPagerQuiz.setAdapter(adapter);
                viewPagerQuiz.setOrientation(ViewPager2.ORIENTATION_HORIZONTAL);
            });
        });
    }

    private void updateScoreAndSave(QuizEntity quiz, boolean correct) {
        int change;

        if (correct) {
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

        executor.execute(() -> quizDao.update(quiz));
    }
}