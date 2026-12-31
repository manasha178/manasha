package com.example.plotiva;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class QuizActivity extends AppCompatActivity {

    private static final String[][] QUESTIONS = {
            {"Choose the noun in: 'Maya writes stories.'", "writes", "Maya", "slowly", "1"},
            {"What is the Tamil meaning of 'Courage'?", "தைரியம்", "பொறுமை", "அமைதி", "0"},
            {"Choose the past tense of 'go'.", "goed", "gone", "went", "2"},
            {"What does 'Curious' mean in Tamil?", "ஆர்வமுள்ள", "சோகமான", "கோபமான", "0"},
            {"Pick the adjective: 'It is a bright day.'", "day", "bright", "is", "1"},
            {"What is the Tamil meaning of 'Honest'?", "வேகமான", "நேர்மையான", "புதிய", "1"}
    };

    private int currentIndex = 0;
    private int score = 0;

    private TextView scoreView;
    private TextView questionView;
    private MaterialButton opt1, opt2, opt3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        scoreView = findViewById(R.id.tv_quiz_score);
        questionView = findViewById(R.id.tv_quiz_question);
        opt1 = findViewById(R.id.btn_option_1);
        opt2 = findViewById(R.id.btn_option_2);
        opt3 = findViewById(R.id.btn_option_3);

        opt1.setOnClickListener(v -> checkAnswer(0));
        opt2.setOnClickListener(v -> checkAnswer(1));
        opt3.setOnClickListener(v -> checkAnswer(2));

        MaterialButton speakingBtn = findViewById(R.id.btn_open_speaking);
        speakingBtn.setOnClickListener(v ->
                startActivity(new Intent(QuizActivity.this, SpeakingPracticeActivity.class))
        );

        showQuestion();
    }

    private void showQuestion() {
        if (currentIndex >= QUESTIONS.length) {
            questionView.setText("Quiz Completed! Final Score: " + score + " / " + QUESTIONS.length);
            opt1.setEnabled(false);
            opt2.setEnabled(false);
            opt3.setEnabled(false);
            return;
        }
        String[] q = QUESTIONS[currentIndex];
        scoreView.setText("Score: " + score + " / " + QUESTIONS.length);
        questionView.setText("Q" + (currentIndex + 1) + ". " + q[0]);
        opt1.setText(q[1]);
        opt2.setText(q[2]);
        opt3.setText(q[3]);
    }

    private void checkAnswer(int selected) {
        int correct = Integer.parseInt(QUESTIONS[currentIndex][4]);
        if (selected == correct) {
            score++;
            Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Try the next one!", Toast.LENGTH_SHORT).show();
        }
        currentIndex++;
        showQuestion();
    }
}
