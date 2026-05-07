package com.example.ecleardit;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class ThemesActivity extends AppCompatActivity {

    RadioButton lightThemeRadio, darkThemeRadio, systemThemeRadio;
    Button saveThemeButton;

    SharedPreferences sharedPreferences;

    private static final String PREF_NAME = "theme_pref";
    private static final String THEME_KEY = "selected_theme";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_themes);

        lightThemeRadio = findViewById(R.id.lightThemeRadio);
        darkThemeRadio = findViewById(R.id.darkThemeRadio);
        systemThemeRadio = findViewById(R.id.systemThemeRadio);
        saveThemeButton = findViewById(R.id.saveThemeButton);

        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);

        String savedTheme = sharedPreferences.getString(THEME_KEY, "system");

        if (savedTheme.equals("light")) {
            lightThemeRadio.setChecked(true);
        } else if (savedTheme.equals("dark")) {
            darkThemeRadio.setChecked(true);
        } else {
            systemThemeRadio.setChecked(true);
        }

        saveThemeButton.setOnClickListener(v -> {
            if (lightThemeRadio.isChecked()) {
                saveAndApplyTheme("light", AppCompatDelegate.MODE_NIGHT_NO);
            } else if (darkThemeRadio.isChecked()) {
                saveAndApplyTheme("dark", AppCompatDelegate.MODE_NIGHT_YES);
            } else {
                saveAndApplyTheme("system", AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
            }
        });
    }

    private void saveAndApplyTheme(String themeName, int themeMode) {
        sharedPreferences.edit()
                .putString(THEME_KEY, themeName)
                .apply();

        AppCompatDelegate.setDefaultNightMode(themeMode);

        Toast.makeText(
                ThemesActivity.this,
                "Theme saved successfully",
                Toast.LENGTH_SHORT
        ).show();
    }
}