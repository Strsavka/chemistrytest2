package com.example.chemistrytest;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class NotesMenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes_menu);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Конспекты по химии");

        setupNoteButtons();
    }

    private void setupNoteButtons() {
        LinearLayout container = findViewById(R.id.notesContainer);

        String[][] notes = {
                {"📗 Блок 1: Вещество", "Строение атома, периодический закон, химическая связь, классификация веществ", "block1"},
                {"⚡ Блок 2: Химическая реакция", "Типы реакций, ТЭД, ионный обмен, ОВР", "block2"},
                {"🧪 Блок 3: Неорганическая химия", "Свойства металлов и неметаллов, генетическая связь", "block3"},
                {"🔬 Блок 4: Методы познания", "Качественные реакции, лабораторные правила, расчётные задачи", "block4"}
        };

        for (String[] note : notes) {
            View card = getLayoutInflater().inflate(R.layout.item_note_card, container, false);

            TextView tvTitle = card.findViewById(R.id.tvNoteTitle);
            TextView tvDescription = card.findViewById(R.id.tvNoteDescription);
            Button btnRead = card.findViewById(R.id.btnReadNote);

            tvTitle.setText(note[0]);
            tvDescription.setText(note[1]);

            final String topicId = note[2];
            btnRead.setOnClickListener(v -> {
                Intent intent = new Intent(NotesMenuActivity.this, NoteActivity.class);
                intent.putExtra("topic_id", topicId);
                startActivity(intent);
            });

            container.addView(card);
        }
    }

    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}