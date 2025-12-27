package com.example.studentnotesapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvNotes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnAddNote = findViewById(R.id.btnAddNote);
        tvNotes = findViewById(R.id.tvNotes);

        btnAddNote.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddNoteActivity.class);
            startActivity(intent);
        });
    }

    // 🔑 THIS IS IMPORTANT
    @Override
    protected void onResume() {
        super.onResume();

        SharedPreferences prefs = getSharedPreferences("NOTES_DB", MODE_PRIVATE);
        String notes = prefs.getString("notes", "");

        if (notes.isEmpty()) {
            tvNotes.setText("No notes yet");
        } else {
            tvNotes.setText(notes);
        }
    }
}
