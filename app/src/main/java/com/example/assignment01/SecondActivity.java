package com.example.assignment01;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private TextView tvName, tvDob, tvEmail;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        // Correct view bindings
        tvName = findViewById(R.id.tvName);
        tvDob = findViewById(R.id.tvDob);
        tvEmail = findViewById(R.id.tvEmail);

        dbHelper = new DatabaseHelper(this);

        // Get data from Intent
        Intent intent = getIntent();
        String name = intent.getStringExtra("NAME");
        String dob = intent.getStringExtra("DOB");
        String email = intent.getStringExtra("EMAIL");

        if (name != null && dob != null && email != null) {

            // Display data
            tvName.setText(name);
            tvDob.setText(dob);
            tvEmail.setText(email);

            // Save to database
            dbHelper.insertUser(name, dob, email);

            Toast.makeText(this, "Data Saved Successfully", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "No data received", Toast.LENGTH_SHORT).show();
        }
    }
}
