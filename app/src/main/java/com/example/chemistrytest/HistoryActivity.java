package com.example.chemistrytest;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

import com.example.chemistrytest.database.DatabaseHelper;
import com.example.chemistrytest.models.TestResult;

import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    private LinearLayout historyContainer;
    private Button btnClearHistory;
    private DatabaseHelper databaseHelper;
    private TextView tvEmptyHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("История прохождений");

        databaseHelper = new DatabaseHelper(this);

        initViews();
        loadHistory();
    }

    private void initViews() {
        historyContainer = findViewById(R.id.historyContainer);
        btnClearHistory = findViewById(R.id.btnClearHistory);
        tvEmptyHistory = findViewById(R.id.tvEmptyHistory);

        btnClearHistory.setOnClickListener(v -> showClearHistoryDialog());
    }

    private void loadHistory() {
        List<TestResult> results = databaseHelper.getAllResults();

        if (results.isEmpty()) {
            tvEmptyHistory.setVisibility(View.VISIBLE);
            historyContainer.setVisibility(View.GONE);
            btnClearHistory.setVisibility(View.GONE);
            return;
        }

        tvEmptyHistory.setVisibility(View.GONE);
        historyContainer.setVisibility(View.VISIBLE);
        btnClearHistory.setVisibility(View.VISIBLE);

        historyContainer.removeAllViews();

        for (TestResult result : results) {
            View card = getLayoutInflater().inflate(R.layout.item_history_card, historyContainer, false);

            TextView tvTestName = card.findViewById(R.id.tvTestName);
            TextView tvScore = card.findViewById(R.id.tvScore);
            TextView tvPercentage = card.findViewById(R.id.tvPercentage);
            TextView tvGrade = card.findViewById(R.id.tvGrade);
            TextView tvDate = card.findViewById(R.id.tvDate);
            Button btnDelete = card.findViewById(R.id.btnDeleteResult);

            tvTestName.setText(result.getTestName());
            tvScore.setText(result.getCorrectAnswers() + "/" + result.getTotalQuestions());
            tvPercentage.setText(result.getPercentage() + "%");
            tvGrade.setText(result.getGrade());
            tvDate.setText(result.getDate());

            // Устанавливаем цвет оценки
            int gradeColor;
            if (result.getPercentage() >= 90) gradeColor = getResources().getColor(R.color.success);
            else if (result.getPercentage() >= 75) gradeColor = getResources().getColor(R.color.primary);
            else if (result.getPercentage() >= 50) gradeColor = getResources().getColor(R.color.warning);
            else gradeColor = getResources().getColor(R.color.error);
            tvGrade.setTextColor(gradeColor);

            final int resultId = result.getId();
            btnDelete.setOnClickListener(v -> showDeleteConfirmationDialog(resultId));

            historyContainer.addView(card);
        }
    }

    private void showDeleteConfirmationDialog(int resultId) {
        new AlertDialog.Builder(this)
                .setTitle("Удаление записи")
                .setMessage("Вы уверены, что хотите удалить этот результат?")
                .setPositiveButton("Удалить", (dialog, which) -> {
                    databaseHelper.deleteResult(resultId);
                    loadHistory();
                    Toast.makeText(this, "Запись удалена", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Отмена", null)
                .show();
    }

    private void showClearHistoryDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Очистка истории")
                .setMessage("Вы уверены, что хотите удалить всю историю прохождений?")
                .setPositiveButton("Очистить", (dialog, which) -> {
                    databaseHelper.clearHistory();
                    loadHistory();
                    Toast.makeText(this, "История очищена", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Отмена", null)
                .show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}