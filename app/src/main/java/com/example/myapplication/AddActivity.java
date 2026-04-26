package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class AddActivity extends AppCompatActivity {

    EditText etTitle, etDeadline, etCategory;
    Button btnSave;

    TaskRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        etTitle = findViewById(R.id.etTitle);
        etDeadline = findViewById(R.id.etDeadline);
        etCategory = findViewById(R.id.etCategory);
        btnSave = findViewById(R.id.btnSave);

        repository = new TaskRepository(this);


        btnSave.setOnClickListener(v -> saveTask());
    }

    private void saveTask() {
        String title = etTitle.getText().toString();
        String deadline = etDeadline.getText().toString();
        String category = etCategory.getText().toString();

        if (title.isEmpty()) {
            Toast.makeText(this, "Введите название дела", Toast.LENGTH_SHORT).show();
            return;
        }

        repository.addTask(title, deadline, category);

        Toast.makeText(this, "Дело добавлено", Toast.LENGTH_SHORT).show();
        finish();
    }
}