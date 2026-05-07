package com.example.ecleardit;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ReceiptReportActivity extends AppCompatActivity {

    Button downloadReceiptButton, generateReportButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_receipt_report);

        downloadReceiptButton = findViewById(R.id.downloadReceiptButton);
        generateReportButton = findViewById(R.id.generateReportButton);

        downloadReceiptButton.setOnClickListener(v ->
                Toast.makeText(
                        ReceiptReportActivity.this,
                        "Receipt Download Feature Coming Soon",
                        Toast.LENGTH_SHORT
                ).show());

        generateReportButton.setOnClickListener(v ->
                Toast.makeText(
                        ReceiptReportActivity.this,
                        "Report Generation Feature Coming Soon",
                        Toast.LENGTH_SHORT
                ).show());
    }
}