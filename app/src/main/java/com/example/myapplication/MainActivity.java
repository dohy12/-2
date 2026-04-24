package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    Spinner spinnerEra;

    Button btnStartOx;
    Button btnStartBlank;
    Button btnStartRandom;
    Button btnManageQuiz;
    Button btnImportCsv;

    String selectedEra = "전체";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerEra = findViewById(R.id.spinnerEra);

        btnStartOx = findViewById(R.id.btnStartOx);
        btnStartBlank = findViewById(R.id.btnStartBlank);
        btnStartRandom = findViewById(R.id.btnStartRandom);
        btnManageQuiz = findViewById(R.id.btnManageQuiz);
        btnImportCsv = findViewById(R.id.btnImportCsv);

        setupEraSpinner();
        setupButtons();

    }

    private void setupEraSpinner() {
        String[] eras = {
                "전체",
                "선사",
                "고조선",
                "삼국",
                "통일신라/발해",
                "고려",
                "조선",
                "근대",
                "일제강점기",
                "현대"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                eras
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerEra.setAdapter(adapter);

        spinnerEra.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedEra = eras[position];
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedEra = "전체";
            }
        });
    }


    private void setupButtons() {

        btnStartOx.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, QuizActivity.class);
            intent.putExtra("quizType", "OX");
            intent.putExtra("era", selectedEra);
            startActivity(intent);
        });

        btnStartBlank.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, QuizActivity.class);
            intent.putExtra("quizType", "BLANK");
            intent.putExtra("era", selectedEra);
            startActivity(intent);
        });

        btnStartRandom.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, QuizActivity.class);
            intent.putExtra("quizType", "RANDOM");
            intent.putExtra("era", selectedEra);
            startActivity(intent);
        });

        btnManageQuiz.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, QuizManageActivity.class);
            startActivity(intent);
        });

        btnImportCsv.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CsvImportActivity.class);
            startActivity(intent);
        });
    }
}