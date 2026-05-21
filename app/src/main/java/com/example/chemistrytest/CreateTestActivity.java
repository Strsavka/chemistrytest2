package com.example.chemistrytest;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.chemistrytest.models.Question;
import com.example.chemistrytest.models.Test;
import com.google.android.material.textfield.TextInputEditText;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class CreateTestActivity extends AppCompatActivity {

    private EditText etTestTitle, etTestDescription;
    private LinearLayout questionsContainer;
    private Button btnAddQuestion, btnSaveTest;
    private int questionCounter = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_test);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        initViews();
    }

    private void initViews() {
        etTestTitle = findViewById(R.id.etTestTitle);
        etTestDescription = findViewById(R.id.etTestDescription);
        questionsContainer = findViewById(R.id.questionsContainer);
        btnAddQuestion = findViewById(R.id.btnAddQuestion);
        btnSaveTest = findViewById(R.id.btnSaveTest);

        btnAddQuestion.setOnClickListener(v -> addQuestionView());
        btnSaveTest.setOnClickListener(v -> saveTest());
    }

    private void addQuestionView() {
        LayoutInflater inflater = LayoutInflater.from(this);
        View questionView = inflater.inflate(R.layout.item_question_creation, questionsContainer, false);

        // Устанавливаем тег для идентификации вопроса
        questionView.setTag("question_" + questionCounter);
        questionCounter++;

        // Кнопка удаления вопроса
        Button btnRemove = questionView.findViewById(R.id.btnRemoveQuestion);
        btnRemove.setOnClickListener(v -> {
            questionsContainer.removeView(questionView);
        });

        // Настраиваем RadioButton, чтобы они работали как группа
        setupRadioGroup(questionView);

        questionsContainer.addView(questionView);
    }

    private void setupRadioGroup(View questionView) {
        RadioButton rb1 = questionView.findViewById(R.id.rbCorrect1);
        RadioButton rb2 = questionView.findViewById(R.id.rbCorrect2);
        RadioButton rb3 = questionView.findViewById(R.id.rbCorrect3);
        RadioButton rb4 = questionView.findViewById(R.id.rbCorrect4);

        // Создаем слушатель для обработки выбора RadioButton
        View.OnClickListener radioListener = v -> {
            // Сбрасываем выбор всех RadioButton
            rb1.setChecked(false);
            rb2.setChecked(false);
            rb3.setChecked(false);
            rb4.setChecked(false);

            // Устанавливаем выбранный RadioButton
            ((RadioButton) v).setChecked(true);
        };

        rb1.setOnClickListener(radioListener);
        rb2.setOnClickListener(radioListener);
        rb3.setOnClickListener(radioListener);
        rb4.setOnClickListener(radioListener);
    }

    private int getSelectedCorrectIndex(View questionView) {
        RadioButton rb1 = questionView.findViewById(R.id.rbCorrect1);
        RadioButton rb2 = questionView.findViewById(R.id.rbCorrect2);
        RadioButton rb3 = questionView.findViewById(R.id.rbCorrect3);
        RadioButton rb4 = questionView.findViewById(R.id.rbCorrect4);

        if (rb1.isChecked()) return 0;
        if (rb2.isChecked()) return 1;
        if (rb3.isChecked()) return 2;
        if (rb4.isChecked()) return 3;

        return -1;
    }

    private boolean isTestNameExists(String title) {
        SharedPreferences prefs = getSharedPreferences("MyTests", MODE_PRIVATE);
        String json = prefs.getString("tests", "");

        if (!json.isEmpty()) {
            Gson gson = new Gson();
            Type type = new TypeToken<List<Test>>(){}.getType();
            List<Test> existingTests = gson.fromJson(json, type);

            for (Test test : existingTests) {
                if (test.getTitle().equalsIgnoreCase(title)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void saveTest() {
        String title = etTestTitle.getText().toString().trim();
        String description = etTestDescription.getText().toString().trim();

        if (title.isEmpty()) {
            Toast.makeText(this, "Введите название теста", Toast.LENGTH_SHORT).show();
            return;
        }

        // Проверяем, существует ли тест с таким названием
        if (isTestNameExists(title)) {
            Toast.makeText(this, "Тест с таким названием уже существует!", Toast.LENGTH_LONG).show();
            return;
        }

        if (questionsContainer.getChildCount() == 0) {
            Toast.makeText(this, "Добавьте хотя бы один вопрос", Toast.LENGTH_SHORT).show();
            return;
        }

        List<Question> questionList = new ArrayList<>();

        // Собираем все вопросы из контейнера
        for (int i = 0; i < questionsContainer.getChildCount(); i++) {
            View questionView = questionsContainer.getChildAt(i);

            EditText etQuestion = questionView.findViewById(R.id.etQuestion);
            EditText etOption1 = questionView.findViewById(R.id.etOption1);
            EditText etOption2 = questionView.findViewById(R.id.etOption2);
            EditText etOption3 = questionView.findViewById(R.id.etOption3);
            EditText etOption4 = questionView.findViewById(R.id.etOption4);

            String questionText = etQuestion.getText().toString().trim();
            String[] options = new String[]{
                    etOption1.getText().toString().trim(),
                    etOption2.getText().toString().trim(),
                    etOption3.getText().toString().trim(),
                    etOption4.getText().toString().trim()
            };

            // Получаем индекс правильного ответа
            int correctIndex = getSelectedCorrectIndex(questionView);

            if (correctIndex == -1) {
                Toast.makeText(this, "Выберите правильный ответ для вопроса " + (i + 1), Toast.LENGTH_SHORT).show();
                return;
            }

            // Проверяем заполнение полей
            if (questionText.isEmpty()) {
                Toast.makeText(this, "Введите текст вопроса " + (i + 1), Toast.LENGTH_SHORT).show();
                return;
            }

            for (int j = 0; j < options.length; j++) {
                if (options[j].isEmpty()) {
                    Toast.makeText(this, "Заполните вариант ответа " + (j + 1) + " для вопроса " + (i + 1), Toast.LENGTH_SHORT).show();
                    return;
                }
            }

            Question question = new Question(questionText, options, correctIndex);
            questionList.add(question);
        }

        Test newTest = new Test(title, description, questionList);
        saveTestToPreferences(newTest);
    }

    private void saveTestToPreferences(Test test) {
        SharedPreferences prefs = getSharedPreferences("MyTests", MODE_PRIVATE);
        String json = prefs.getString("tests", "");

        Gson gson = new Gson();
        List<Test> testList;

        if (json.isEmpty()) {
            testList = new ArrayList<>();
        } else {
            Type type = new TypeToken<List<Test>>(){}.getType();
            testList = gson.fromJson(json, type);
        }

        testList.add(test);

        String updatedJson = gson.toJson(testList);
        prefs.edit().putString("tests", updatedJson).apply();

        Toast.makeText(this, "Тест \"" + test.getTitle() + "\" успешно сохранен!", Toast.LENGTH_LONG).show();
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}