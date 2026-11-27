package com.example.additionapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText number1, number2, result;
    Button addButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        number1 = findViewById(R.id.number1);
        number2 = findViewById(R.id.number2);
        result = findViewById(R.id.result);
        addButton = findViewById(R.id.addButton);

        addButton.setOnClickListener(v -> {
            String first = number1.getText().toString().trim();
            String second = number2.getText().toString().trim();

            if (first.isEmpty() || second.isEmpty()) {
                Toast.makeText(this, "Enter both numbers",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double a = Double.parseDouble(first);
                double b = Double.parseDouble(second);
                double sum = a + b;
                result.setText(String.valueOf(sum));
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Enter valid numbers",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
