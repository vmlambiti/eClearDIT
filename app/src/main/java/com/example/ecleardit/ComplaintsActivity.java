package com.example.ecleardit;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ComplaintsActivity extends AppCompatActivity {

    Spinner categorySpinner;
    Button sendComplaintButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_complaints);

        categorySpinner = findViewById(R.id.categorySpinner);
        sendComplaintButton = findViewById(R.id.sendComplaintButton);

        String[] categories = {
                "System Issue",
                "Clearance Problem",
                "Certificate Request Problem",
                "Login Issue",
                "Profile Issue",
                "Suggestion",
                "Other"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                categories
        );

        categorySpinner.setAdapter(adapter);

        sendComplaintButton.setOnClickListener(v ->
                Toast.makeText(
                        ComplaintsActivity.this,
                        "Complaint Sent Successfully",
                        Toast.LENGTH_SHORT
                ).show());
    }
}