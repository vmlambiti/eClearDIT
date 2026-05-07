package com.example.ecleardit;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SubmitClearanceActivity extends AppCompatActivity {

    Button submitClearanceButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_submit_clearance);

        submitClearanceButton = findViewById(R.id.submitClearanceButton);

        submitClearanceButton.setOnClickListener(v -> {
            Toast.makeText(
                    SubmitClearanceActivity.this,
                    "Clearance Request Submitted",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}