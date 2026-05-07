package com.example.ecleardit;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

public class StudentDashboardActivity extends AppCompatActivity {

    DrawerLayout drawerLayout;
    ImageView menuButton;

    TextView navSubmitClearance, navCertificateRequest, navTrackingStatus,
            navStaffApproval, navSettings, navUpdateProfile, navLogout;

    CardView homeSubmitClearanceCard, homeCertificateCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_dashboard);

        drawerLayout = findViewById(R.id.drawerLayout);
        menuButton = findViewById(R.id.menuButton);

        navSubmitClearance = findViewById(R.id.navSubmitClearance);
        navCertificateRequest = findViewById(R.id.navCertificateRequest);
        navTrackingStatus = findViewById(R.id.navTrackingStatus);
        navStaffApproval = findViewById(R.id.navStaffApproval);
        navSettings = findViewById(R.id.navSettings);
        navUpdateProfile = findViewById(R.id.navUpdateProfile);
        navLogout = findViewById(R.id.navLogout);

        homeSubmitClearanceCard = findViewById(R.id.homeSubmitClearanceCard);
        homeCertificateCard = findViewById(R.id.homeCertificateCard);

        menuButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });

        navSubmitClearance.setOnClickListener(v -> {
            startActivity(new Intent(StudentDashboardActivity.this, SubmitClearanceActivity.class));
            drawerLayout.closeDrawer(GravityCompat.START);
        });

        navCertificateRequest.setOnClickListener(v -> {
            startActivity(new Intent(StudentDashboardActivity.this, CertificateRequestActivity.class));
            drawerLayout.closeDrawer(GravityCompat.START);
        });

        navTrackingStatus.setOnClickListener(v -> {
            startActivity(new Intent(StudentDashboardActivity.this, TrackingStatusActivity.class));
            drawerLayout.closeDrawer(GravityCompat.START);
        });

        navStaffApproval.setOnClickListener(v -> {
            startActivity(new Intent(StudentDashboardActivity.this, StaffApprovalActivity.class));
            drawerLayout.closeDrawer(GravityCompat.START);
        });

        navSettings.setOnClickListener(v -> {
            startActivity(new Intent(StudentDashboardActivity.this, SettingsActivity.class));
            drawerLayout.closeDrawer(GravityCompat.START);
        });

        navUpdateProfile.setOnClickListener(v -> {
            startActivity(new Intent(StudentDashboardActivity.this, UpdateProfileActivity.class));
            drawerLayout.closeDrawer(GravityCompat.START);
        });

        navLogout.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDashboardActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        homeSubmitClearanceCard.setOnClickListener(v -> {
            startActivity(new Intent(StudentDashboardActivity.this, SubmitClearanceActivity.class));
        });

        homeCertificateCard.setOnClickListener(v -> {
            startActivity(new Intent(StudentDashboardActivity.this, CertificateRequestActivity.class));
        });
    }
}