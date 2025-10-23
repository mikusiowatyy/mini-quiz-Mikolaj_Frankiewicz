package com.example.mini_quiz;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import com.example.mini_quiz.R;

import java.util.*;

public class MainActivity extends AppCompatActivity {

    TextView tvTitle, tvQuestion, tvScore;
    Button btnStart, btnA, btnB, btnC, btnReset;

    int score = 0;
    int current = 0;

    class Question {
        String text, a, b, c, correct;
        Question(String t, String A, String B, String C, String ok) {
            text = t; a = A; b = B; c = C; correct = ok;
        }
    }

    List<Question> allQuestions = Arrays.asList(
            new Question("Stolica Włoch to:", "Rzym", "Paryż", "Madryt", "Rzym"),
            new Question("Ile dni ma rok przestępny?", "365", "366", "364", "366"),
            new Question("Największa planeta to:", "Mars", "Ziemia", "Jowisz", "Jowisz"),
            new Question("Mistrz Formuły 1 z poprzedniego roku to:", "Kubica", "Verstappen", "Leclerc", "Verstappen"),
            new Question("Symbol chemiczny wody to:", "H2O", "O2", "CO2", "H2O"),
            new Question("Stolica Polski to:", "Warszawa", "Kraków", "Gdańsk", "Warszawa"),
            new Question("Ile to 6+7?", "3", "677777", "5", "677777")
    );

    List<Question> quizQuestions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvTitle = findViewById(R.id.tvTitle);
        tvQuestion = findViewById(R.id.tvQuestion);
        tvScore = findViewById(R.id.tvScore);
        btnStart = findViewById(R.id.btnStart);
        btnA = findViewById(R.id.btnA);
        btnB = findViewById(R.id.btnB);
        btnC = findViewById(R.id.btnC);
        btnReset = findViewById(R.id.btnReset);

        btnStart.setOnClickListener(v -> startQuiz());
        btnReset.setOnClickListener(v -> resetQuiz());

        View.OnClickListener listener = v -> {
            Button b = (Button) v;
            checkAnswer(b.getText().toString());
        };
        btnA.setOnClickListener(listener);
        btnB.setOnClickListener(listener);
        btnC.setOnClickListener(listener);
    }

    void startQuiz() {
        Collections.shuffle(allQuestions);
        quizQuestions = allQuestions.subList(0, 5);
        current = 0;
        score = 0;
        tvScore.setText("Wynik: 0");
        btnStart.setVisibility(View.GONE);
        btnReset.setVisibility(View.VISIBLE);
        showQuestion();
    }

    void showQuestion() {
        if (current < quizQuestions.size()) {
            Question q = quizQuestions.get(current);
            tvQuestion.setText(q.text);
            btnA.setText(q.a);
            btnB.setText(q.b);
            btnC.setText(q.c);
            tvQuestion.setVisibility(View.VISIBLE);
            btnA.setVisibility(View.VISIBLE);
            btnB.setVisibility(View.VISIBLE);
            btnC.setVisibility(View.VISIBLE);
        } else {
            Toast.makeText(this, "Koniec quizu! Twój wynik: " + score + " / 5", Toast.LENGTH_LONG).show();
            hideQuestion();
        }
    }

    void checkAnswer(String answer) {
        Question q = quizQuestions.get(current);
        if (answer.equals(q.correct)) score++;
        tvScore.setText("Wynik: " + score);
        current++;
        showQuestion();
    }

    void hideQuestion() {
        tvQuestion.setVisibility(View.GONE);
        btnA.setVisibility(View.GONE);
        btnB.setVisibility(View.GONE);
        btnC.setVisibility(View.GONE);
    }

    void resetQuiz() {
        hideQuestion();
        tvScore.setText("Wynik: 0");
        btnStart.setVisibility(View.VISIBLE);
        btnReset.setVisibility(View.GONE);
        score = 0;
        current = 0;
    }
}
