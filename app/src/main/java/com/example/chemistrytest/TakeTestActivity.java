package com.example.chemistrytest;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.chemistrytest.models.Question;
import com.example.chemistrytest.models.Test;

public class TakeTestActivity extends AppCompatActivity {

    private TextView tvQuestionProgress, tvScore, tvQuestion;
    private RadioGroup radioGroupAnswers;
    private RadioButton rbAnswer1, rbAnswer2, rbAnswer3, rbAnswer4;
    private Button btnNext;

    private Test test;
    private int currentQuestionIndex = 0;
    private int correctAnswers = 0;
    private int[] userAnswers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_take_test);

        test = (Test) getIntent().getSerializableExtra("test");
        if (test == null) {
            Toast.makeText(this, "Ошибка загрузки теста", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        userAnswers = new int[test.getQuestionCount()];
        for (int i = 0; i < userAnswers.length; i++) {
            userAnswers[i] = -1;
        }

        Toolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setTitle(test.getTitle());
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        initViews();
        displayQuestion();
    }

    private void initViews() {
        tvQuestionProgress = findViewById(R.id.tvQuestionProgress);
        tvScore = findViewById(R.id.tvScore);
        tvQuestion = findViewById(R.id.tvQuestion);
        radioGroupAnswers = findViewById(R.id.radioGroupAnswers);
        rbAnswer1 = findViewById(R.id.rbAnswer1);
        rbAnswer2 = findViewById(R.id.rbAnswer2);
        rbAnswer3 = findViewById(R.id.rbAnswer3);
        rbAnswer4 = findViewById(R.id.rbAnswer4);
        btnNext = findViewById(R.id.btnNext);

        btnNext.setOnClickListener(v -> {
            saveAnswer();
            if (currentQuestionIndex < test.getQuestionCount() - 1) {
                currentQuestionIndex++;
                displayQuestion();
            } else {
                showResults();
            }
        });
    }

    private void displayQuestion() {
        Question question = test.getQuestions().get(currentQuestionIndex);

        tvQuestionProgress.setText("Вопрос " + (currentQuestionIndex + 1) + "/" + test.getQuestionCount());
        tvScore.setText(correctAnswers + "/" + test.getQuestionCount());
        tvQuestion.setText(question.getQuestionText());

        String[] options = question.getOptions();
        rbAnswer1.setText(options[0]);
        rbAnswer2.setText(options[1]);
        rbAnswer3.setText(options[2]);
        rbAnswer4.setText(options[3]);

        // Если уже был выбран ответ на этот вопрос, показываем его
        if (userAnswers[currentQuestionIndex] != -1) {
            int selectedId = getRadioButtonId(userAnswers[currentQuestionIndex]);
            radioGroupAnswers.check(selectedId);
        } else {
            radioGroupAnswers.clearCheck();
        }

        // Меняем текст кнопки на последнем вопросе
        if (currentQuestionIndex == test.getQuestionCount() - 1) {
            btnNext.setText("Завершить тест");
        } else {
            btnNext.setText("Следующий вопрос");
        }
    }

    private void saveAnswer() {
        int selectedId = radioGroupAnswers.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(this, "Выберите ответ", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedIndex = getSelectedIndex(selectedId);

        // Сохраняем ответ пользователя
        userAnswers[currentQuestionIndex] = selectedIndex;

        // Получаем текущий вопрос
        Question question = test.getQuestions().get(currentQuestionIndex);

        // Проверяем правильность ответа
        if (selectedIndex == question.getCorrectAnswerIndex()) {
            // Если ответ правильный и ранее не был учтен
            if (userAnswers[currentQuestionIndex] != -1 &&
                    currentQuestionIndex < userAnswers.length) {
                // Пересчитываем правильные ответы
                correctAnswers = 0;
                for (int i = 0; i <= currentQuestionIndex; i++) {
                    if (userAnswers[i] != -1 &&
                            userAnswers[i] == test.getQuestions().get(i).getCorrectAnswerIndex()) {
                        correctAnswers++;
                    }
                }
            }
        }

        // Обновляем отображение счета
        tvScore.setText(correctAnswers + "/" + test.getQuestionCount());
    }

    private int getSelectedIndex(int radioButtonId) {
        if (radioButtonId == R.id.rbAnswer1) return 0;
        if (radioButtonId == R.id.rbAnswer2) return 1;
        if (radioButtonId == R.id.rbAnswer3) return 2;
        if (radioButtonId == R.id.rbAnswer4) return 3;
        return -1;
    }

    private int getRadioButtonId(int index) {
        switch (index) {
            case 0: return R.id.rbAnswer1;
            case 1: return R.id.rbAnswer2;
            case 2: return R.id.rbAnswer3;
            case 3: return R.id.rbAnswer4;
            default: return -1;
        }
    }

    private void showResults() {
        Intent intent = new Intent(TakeTestActivity.this, TestResultActivity.class);
        intent.putExtra("correct_answers", correctAnswers);
        intent.putExtra("total_questions", test.getQuestionCount());
        intent.putExtra("test_title", test.getTitle());
        startActivity(intent);
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}