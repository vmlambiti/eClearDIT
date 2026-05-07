package com.example.ecleardit;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class HelpActivity extends AppCompatActivity {

    Button contactSupportButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_help);

        contactSupportButton = findViewById(R.id.contactSupportButton);

        contactSupportButton.setOnClickListener(v ->
                Toast.makeText(
                        HelpActivity.this,
                        "Support feature will be connected later",
                        Toast.LENGTH_SHORT
                ).show()
        );
    }
}