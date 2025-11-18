package com.example.applicationsrs;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText nameEditText = findViewById(R.id.nameEditText);
        Button submitButton = findViewById(R.id.submitButton);
        TextView resultTextView = findViewById(R.id.resultTextView);

        submitButton.setOnClickListener(v -> {
            String name = nameEditText.getText().toString().trim();

            if (name.isEmpty()) {
                resultTextView.setText("Пожалуйста, введите имя!");
            } else {
                String greeting = String.format("Привет, %s! 👋",name);
                resultTextView.setText(greeting);
            }
        });
    }
}