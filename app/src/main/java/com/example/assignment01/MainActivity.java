package com.example.assignment01;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etEmail, etMonth, etDay, etYear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Name & Email
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);

        // DOB fields
        etMonth = findViewById(R.id.etMonth);
        etDay = findViewById(R.id.etDay);
        etYear = findViewById(R.id.etYear);

        Button btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String dob = etDay.getText().toString().trim() + "/"
                    + etMonth.getText().toString().trim() + "/"
                    + etYear.getText().toString().trim();

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("NAME", name);
            intent.putExtra("DOB", dob);
            intent.putExtra("EMAIL", email);
            startActivity(intent);
        });
    }
}
