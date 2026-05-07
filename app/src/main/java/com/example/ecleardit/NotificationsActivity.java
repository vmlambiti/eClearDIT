package com.example.ecleardit;

import android.os.Bundle;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class NotificationsActivity extends AppCompatActivity {

    Switch requestUpdatesSwitch, certificateUpdatesSwitch, systemAlertsSwitch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifications);

        requestUpdatesSwitch = findViewById(R.id.requestUpdatesSwitch);
        certificateUpdatesSwitch = findViewById(R.id.certificateUpdatesSwitch);
        systemAlertsSwitch = findViewById(R.id.systemAlertsSwitch);

        requestUpdatesSwitch.setOnCheckedChangeListener((buttonView, isChecked) ->
                Toast.makeText(this, "Request updates " + (isChecked ? "enabled" : "disabled"), Toast.LENGTH_SHORT).show());

        certificateUpdatesSwitch.setOnCheckedChangeListener((buttonView, isChecked) ->
                Toast.makeText(this, "Certificate updates " + (isChecked ? "enabled" : "disabled"), Toast.LENGTH_SHORT).show());

        systemAlertsSwitch.setOnCheckedChangeListener((buttonView, isChecked) ->
                Toast.makeText(this, "System alerts " + (isChecked ? "enabled" : "disabled"), Toast.LENGTH_SHORT).show());
    }
}