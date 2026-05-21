package com.example.chemistrytest.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.chemistrytest.models.TestResult;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "chemistry_test.db";
    private static final int DATABASE_VERSION = 1;

    // Таблица результатов
    private static final String TABLE_RESULTS = "test_results";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_TEST_NAME = "test_name";
    private static final String COLUMN_CORRECT_ANSWERS = "correct_answers";
    private static final String COLUMN_TOTAL_QUESTIONS = "total_questions";
    private static final String COLUMN_PERCENTAGE = "percentage";
    private static final String COLUMN_GRADE = "grade";
    private static final String COLUMN_DATE = "date";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_RESULTS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_TEST_NAME + " TEXT NOT NULL, " +
                COLUMN_CORRECT_ANSWERS + " INTEGER NOT NULL, " +
                COLUMN_TOTAL_QUESTIONS + " INTEGER NOT NULL, " +
                COLUMN_PERCENTAGE + " INTEGER NOT NULL, " +
                COLUMN_GRADE + " TEXT NOT NULL, " +
                COLUMN_DATE + " TEXT NOT NULL)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RESULTS);
        onCreate(db);
    }

    // Сохранение результата теста
    public void saveTestResult(TestResult result) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TEST_NAME, result.getTestName());
        values.put(COLUMN_CORRECT_ANSWERS, result.getCorrectAnswers());
        values.put(COLUMN_TOTAL_QUESTIONS, result.getTotalQuestions());
        values.put(COLUMN_PERCENTAGE, result.getPercentage());
        values.put(COLUMN_GRADE, result.getGrade());
        values.put(COLUMN_DATE, result.getDate());
        db.insert(TABLE_RESULTS, null, values);
        db.close();
    }

    // Получение всех результатов
    public List<TestResult> getAllResults() {
        List<TestResult> results = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_RESULTS + " ORDER BY " + COLUMN_ID + " DESC";
        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                TestResult result = new TestResult();
                result.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                result.setTestName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TEST_NAME)));
                result.setCorrectAnswers(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_CORRECT_ANSWERS)));
                result.setTotalQuestions(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_TOTAL_QUESTIONS)));
                result.setPercentage(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PERCENTAGE)));
                result.setGrade(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_GRADE)));
                result.setDate(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATE)));
                results.add(result);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return results;
    }

    // Получение последних 10 результатов
    public List<TestResult> getLastResults(int limit) {
        List<TestResult> results = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_RESULTS + " ORDER BY " + COLUMN_ID + " DESC LIMIT " + limit;
        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                TestResult result = new TestResult();
                result.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                result.setTestName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TEST_NAME)));
                result.setCorrectAnswers(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_CORRECT_ANSWERS)));
                result.setTotalQuestions(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_TOTAL_QUESTIONS)));
                result.setPercentage(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PERCENTAGE)));
                result.setGrade(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_GRADE)));
                result.setDate(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATE)));
                results.add(result);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return results;
    }

    // Удаление результата по ID
    public void deleteResult(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_RESULTS, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    // Очистка всей истории
    public void clearHistory() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_RESULTS, null, null);
        db.close();
    }

    // Получение статистики по тесту
    public TestStats getTestStats(String testName) {
        TestStats stats = new TestStats();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT AVG(percentage) as avg_percentage, MAX(percentage) as max_percentage, COUNT(*) as attempts " +
                "FROM " + TABLE_RESULTS + " WHERE " + COLUMN_TEST_NAME + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{testName});

        if (cursor.moveToFirst()) {
            stats.setAveragePercentage(cursor.getInt(cursor.getColumnIndexOrThrow("avg_percentage")));
            stats.setMaxPercentage(cursor.getInt(cursor.getColumnIndexOrThrow("max_percentage")));
            stats.setAttempts(cursor.getInt(cursor.getColumnIndexOrThrow("attempts")));
        }
        cursor.close();
        db.close();
        return stats;
    }

    public static class TestStats {
        private int averagePercentage;
        private int maxPercentage;
        private int attempts;

        public int getAveragePercentage() { return averagePercentage; }
        public void setAveragePercentage(int averagePercentage) { this.averagePercentage = averagePercentage; }
        public int getMaxPercentage() { return maxPercentage; }
        public void setMaxPercentage(int maxPercentage) { this.maxPercentage = maxPercentage; }
        public int getAttempts() { return attempts; }
        public void setAttempts(int attempts) { this.attempts = attempts; }
    }
}