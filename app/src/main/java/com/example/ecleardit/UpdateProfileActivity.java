package com.example.ecleardit;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class UpdateProfileActivity extends AppCompatActivity {

    Spinner courseSpinner;
    Button updateProfileButton, changePhotoButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_profile);

        courseSpinner = findViewById(R.id.courseSpinner);
        updateProfileButton = findViewById(R.id.updateProfileButton);
        changePhotoButton = findViewById(R.id.changePhotoButton);

        String[] courses = {
                "COE",
                "BEE",
                "ETE",
                "EE",
                "ETU",
                "ME"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                courses
        );

        courseSpinner.setAdapter(adapter);

        updateProfileButton.setOnClickListener(v ->
                Toast.makeText(
                        UpdateProfileActivity.this,
                        "Profile Updated Successfully",
                        Toast.LENGTH_SHORT
                ).show());

        changePhotoButton.setOnClickListener(v ->
                Toast.makeText(
                        UpdateProfileActivity.this,
                        "Photo Change Feature Coming Soon",
                        Toast.LENGTH_SHORT
                ).show());
    }
}