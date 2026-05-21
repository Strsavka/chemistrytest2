package com.example.chemistrytest.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.chemistrytest.R;
import com.example.chemistrytest.models.Test;

import java.util.List;

public class TestAdapter extends RecyclerView.Adapter<TestAdapter.TestViewHolder> {

    private List<Test> tests;
    private OnTestClickListener listener;
    private boolean showDeleteButton;

    public interface OnTestClickListener {
        void onTestClick(Test test);
        void onTestDelete(Test test, int position);
    }

    public TestAdapter(List<Test> tests, OnTestClickListener listener, boolean showDeleteButton) {
        this.tests = tests;
        this.listener = listener;
        this.showDeleteButton = showDeleteButton;
    }

    @NonNull
    @Override
    public TestViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_test, parent, false);
        return new TestViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TestViewHolder holder, int position) {
        Test test = tests.get(position);
        holder.bind(test, listener, position, showDeleteButton);
    }

    @Override
    public int getItemCount() {
        return tests.size();
    }

    static class TestViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDescription, tvQuestionsCount;
        Button btnStart, btnDelete;

        TestViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTestTitle);
            tvDescription = itemView.findViewById(R.id.tvTestDescription);
            tvQuestionsCount = itemView.findViewById(R.id.tvQuestionsCount);
            btnStart = itemView.findViewById(R.id.btnStartTest);
            btnDelete = itemView.findViewById(R.id.btnDeleteTest);
        }

        void bind(final Test test, final OnTestClickListener listener, final int position, boolean showDeleteButton) {
            tvTitle.setText(test.getTitle());
            tvDescription.setText(test.getDescription());
            tvQuestionsCount.setText(test.getQuestionCount() + " вопросов");

            btnStart.setOnClickListener(v -> listener.onTestClick(test));

            if (showDeleteButton) {
                btnDelete.setVisibility(View.VISIBLE);
                btnDelete.setOnClickListener(v -> listener.onTestDelete(test, position));
            } else {
                btnDelete.setVisibility(View.GONE);
            }
        }
    }
}