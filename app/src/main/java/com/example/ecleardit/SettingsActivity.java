package com.example.ecleardit;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class SettingsActivity extends AppCompatActivity {

    CardView notificationsCard, themesCard, helpCard, complaintsCard,
            privacyPolicyCard, receiptReportCard, aboutCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        notificationsCard = findViewById(R.id.notificationsCard);
        themesCard = findViewById(R.id.themesCard);
        helpCard = findViewById(R.id.helpCard);
        complaintsCard = findViewById(R.id.complaintsCard);
        privacyPolicyCard = findViewById(R.id.privacyPolicyCard);
        receiptReportCard = findViewById(R.id.receiptReportCard);
        aboutCard = findViewById(R.id.aboutCard);

        notificationsCard.setOnClickListener(v ->
                startActivity(new Intent(SettingsActivity.this, NotificationsActivity.class)));

        themesCard.setOnClickListener(v ->
                startActivity(new Intent(SettingsActivity.this, ThemesActivity.class)));

        helpCard.setOnClickListener(v ->
                startActivity(new Intent(SettingsActivity.this, HelpActivity.class)));

        complaintsCard.setOnClickListener(v ->
                startActivity(new Intent(SettingsActivity.this, ComplaintsActivity.class)));

        privacyPolicyCard.setOnClickListener(v ->
                startActivity(new Intent(SettingsActivity.this, PrivacyPolicyActivity.class)));

        receiptReportCard.setOnClickListener(v ->
                startActivity(new Intent(SettingsActivity.this, ReceiptReportActivity.class)));

        aboutCard.setOnClickListener(v ->
                startActivity(new Intent(SettingsActivity.this, AboutActivity.class)));
    }
}