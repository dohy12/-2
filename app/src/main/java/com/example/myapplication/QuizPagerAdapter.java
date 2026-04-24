package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class QuizPagerAdapter extends RecyclerView.Adapter<QuizPagerAdapter.QuizViewHolder> {

    public interface OnAnswerListener {
        void onAnswer(QuizEntity quiz, boolean correct);
    }

    private final List<QuizEntity> quizList;
    private final OnAnswerListener listener;

    public QuizPagerAdapter(List<QuizEntity> quizList, OnAnswerListener listener) {
        this.quizList = quizList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public QuizViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_quiz, parent, false);
        return new QuizViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull QuizViewHolder holder, int position) {
        QuizEntity quiz = quizList.get(position);

        holder.txtQuestion.setText(quiz.question);
        holder.txtResult.setText("");
        holder.editAnswer.setText("");

        if ("BLANK".equals(quiz.type)) {
            holder.layoutOx.setVisibility(View.GONE);
            holder.layoutBlank.setVisibility(View.VISIBLE);
        } else {
            holder.layoutOx.setVisibility(View.VISIBLE);
            holder.layoutBlank.setVisibility(View.GONE);
        }

        holder.btnO.setOnClickListener(v -> {
            if (quiz.answered) return;

            quiz.answered = true;

            boolean correct = "O".equals(quiz.answers.get(0));
            holder.txtResult.setText(correct ? "정답!" : "오답! 정답: " + quiz.answers.get(0));

            listener.onAnswer(quiz, correct);
        });

        holder.btnX.setOnClickListener(v -> {
            if (quiz.answered) return;

            quiz.answered = true;

            boolean correct = "X".equals(quiz.answers.get(0));
            holder.txtResult.setText(correct ? "정답!" : "오답! 정답: " + quiz.answers.get(0));

            listener.onAnswer(quiz, correct);
        });

        holder.btnSubmitBlank.setOnClickListener(v -> {
            if (quiz.answered) return;

            quiz.answered = true;

            String userAnswer = holder.editAnswer.getText().toString();
            boolean correct = false;

            for (String answer : quiz.answers) {
                if (normalize(answer).equals(normalize(userAnswer))) {
                    correct = true;
                    break;
                }
            }

            holder.txtResult.setText(correct ? "정답!" : "오답! 정답: " + quiz.answers.get(0));
            listener.onAnswer(quiz, correct);
        });
    }

    @Override
    public int getItemCount() {
        return quizList.size();
    }

    private static String normalize(String text) {
        if (text == null) return "";
        return text.replace(" ", "").trim().toLowerCase();
    }

    static class QuizViewHolder extends RecyclerView.ViewHolder {

        TextView txtQuestion;
        TextView txtResult;

        LinearLayout layoutOx;
        LinearLayout layoutBlank;

        Button btnO;
        Button btnX;
        Button btnSubmitBlank;

        EditText editAnswer;

        public QuizViewHolder(@NonNull View itemView) {
            super(itemView);

            txtQuestion = itemView.findViewById(R.id.txtQuestion);
            txtResult = itemView.findViewById(R.id.txtResult);

            layoutOx = itemView.findViewById(R.id.layoutOx);
            layoutBlank = itemView.findViewById(R.id.layoutBlank);

            btnO = itemView.findViewById(R.id.btnO);
            btnX = itemView.findViewById(R.id.btnX);
            btnSubmitBlank = itemView.findViewById(R.id.btnSubmitBlank);

            editAnswer = itemView.findViewById(R.id.editAnswer);
        }
    }
}