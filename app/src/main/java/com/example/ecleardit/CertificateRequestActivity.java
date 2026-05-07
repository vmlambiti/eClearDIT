package com.example.ecleardit;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CertificateRequestActivity extends AppCompatActivity {

    Spinner certificateSpinner;
    Button requestCertificateButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_certificate_request);

        certificateSpinner = findViewById(R.id.certificateSpinner);
        requestCertificateButton = findViewById(R.id.requestCertificateButton);

        String[] certificateTypes = {
                "Academic Certificate",
                "Completion Certificate",
                "Transcript",
                "Recommendation Letter"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                certificateTypes
        );

        certificateSpinner.setAdapter(adapter);

        requestCertificateButton.setOnClickListener(v -> {
            Toast.makeText(
                    CertificateRequestActivity.this,
                    "Certificate Request Submitted",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}