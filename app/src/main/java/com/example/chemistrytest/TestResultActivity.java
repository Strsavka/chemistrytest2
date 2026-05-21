package com.example.chemistrytest;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.chemistrytest.database.DatabaseHelper;
import com.example.chemistrytest.models.TestResult;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class TestResultActivity extends AppCompatActivity {

    private TextView tvScore, tvPercentage, tvGrade, tvFeedback;
    private Button btnRetry, btnHome, btnViewHistory;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_test_result);

        databaseHelper = new DatabaseHelper(this);

        int correctAnswers = getIntent().getIntExtra("correct_answers", 0);
        int totalQuestions = getIntent().getIntExtra("total_questions", 0);
        String testTitle = getIntent().getStringExtra("test_title");

        initViews();
        displayResults(correctAnswers, totalQuestions, testTitle);
        setupClickListeners();

        // Сохраняем результат в базу данных
        saveResultToDatabase(testTitle, correctAnswers, totalQuestions);
    }

    private void initViews() {
        tvScore = findViewById(R.id.tvScore);
        tvPercentage = findViewById(R.id.tvPercentage);
        tvGrade = findViewById(R.id.tvGrade);
        tvFeedback = findViewById(R.id.tvFeedback);
        btnRetry = findViewById(R.id.btnRetry);
        btnHome = findViewById(R.id.btnHome);
        btnViewHistory = findViewById(R.id.btnViewHistory);
    }

    private void displayResults(int correct, int total, String testTitle) {
        tvScore.setText(correct + "/" + total);

        int percentage = (int) ((correct / (double) total) * 100);
        tvPercentage.setText(percentage + "%");

        String grade;
        String feedback;
        int gradeColor;

        if (percentage >= 90) {
            grade = "Отлично!";
            feedback = "Вы прекрасно знаете химию!";
            gradeColor = getResources().getColor(R.color.success);
        } else if (percentage >= 75) {
            grade = "Хорошо!";
            feedback = "Неплохой результат, но есть куда расти";
            gradeColor = getResources().getColor(R.color.primary);
        } else if (percentage >= 50) {
            grade = "Удовлетворительно";
            feedback = "Стоит повторить материал";
            gradeColor = getResources().getColor(R.color.warning);
        } else {
            grade = "Нужно подучить";
            feedback = "Попробуйте еще раз после изучения темы";
            gradeColor = getResources().getColor(R.color.error);
        }

        tvGrade.setText(grade);
        tvGrade.setTextColor(gradeColor);
        tvFeedback.setText(feedback);
    }

    private void saveResultToDatabase(String testName, int correctAnswers, int totalQuestions) {
        int percentage = (int) ((correctAnswers / (double) totalQuestions) * 100);

        String grade;
        if (percentage >= 90) grade = "Отлично";
        else if (percentage >= 75) grade = "Хорошо";
        else if (percentage >= 50) grade = "Удовлетворительно";
        else grade = "Нужно повторить";

        String currentDate = new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(new Date());

        TestResult result = new TestResult(testName, correctAnswers, totalQuestions, percentage, grade, currentDate);
        databaseHelper.saveTestResult(result);
    }

    private void setupClickListeners() {
        btnRetry.setOnClickListener(v -> finish());

        btnHome.setOnClickListener(v -> {
            Intent intent = new Intent(TestResultActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });

        btnViewHistory.setOnClickListener(v -> {
            Intent intent = new Intent(TestResultActivity.this, HistoryActivity.class);
            startActivity(intent);
        });
    }
}