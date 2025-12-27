package com.example.studentnotesapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddNoteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        EditText etNote = findViewById(R.id.etNote);
        Button btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {
            String note = etNote.getText().toString().trim();

            if (note.isEmpty()) {
                Toast.makeText(this, "Please enter a note", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences prefs = getSharedPreferences("NOTES_DB", MODE_PRIVATE);
            String oldNotes = prefs.getString("notes", "");
            String newNotes = oldNotes + "• " + note + "\n";

            prefs.edit().putString("notes", newNotes).apply();

            Toast.makeText(this, "Note saved", Toast.LENGTH_SHORT).show();

            finish(); // 🔑 THIS sends user back to MainActivity
        });
    }
}
