package com.example.ecleardit;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class StaffApprovalActivity extends AppCompatActivity {

    Button approveButton1, rejectButton1, approveButton2, rejectButton2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_staff_approval);

        approveButton1 = findViewById(R.id.approveButton1);
        rejectButton1 = findViewById(R.id.rejectButton1);
        approveButton2 = findViewById(R.id.approveButton2);
        rejectButton2 = findViewById(R.id.rejectButton2);

        approveButton1.setOnClickListener(v ->
                Toast.makeText(this, "Request Approved", Toast.LENGTH_SHORT).show());

        rejectButton1.setOnClickListener(v ->
                Toast.makeText(this, "Request Rejected", Toast.LENGTH_SHORT).show());

        approveButton2.setOnClickListener(v ->
                Toast.makeText(this, "Request Approved", Toast.LENGTH_SHORT).show());

        rejectButton2.setOnClickListener(v ->
                Toast.makeText(this, "Request Rejected", Toast.LENGTH_SHORT).show());
    }
}