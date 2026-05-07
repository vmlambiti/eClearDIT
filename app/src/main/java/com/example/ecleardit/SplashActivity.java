package com.example.ecleardit;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private ImageView logoImage;
    private TextView appTitle, appSlogan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        logoImage = findViewById(R.id.logoImage);
        appTitle = findViewById(R.id.appTitle);
        appSlogan = findViewById(R.id.appSlogan);

        startSplashAnimation();
    }

    private void startSplashAnimation() {
        ObjectAnimator logoMove = ObjectAnimator.ofFloat(logoImage, View.TRANSLATION_X, -500f, 0f);
        ObjectAnimator logoFade = ObjectAnimator.ofFloat(logoImage, View.ALPHA, 0f, 1f);

        ObjectAnimator titleMove = ObjectAnimator.ofFloat(appTitle, View.TRANSLATION_X, 500f, 0f);
        ObjectAnimator titleFade = ObjectAnimator.ofFloat(appTitle, View.ALPHA, 0f, 1f);

        ObjectAnimator sloganFade = ObjectAnimator.ofFloat(appSlogan, View.ALPHA, 0f, 1f);

        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(logoMove, logoFade, titleMove, titleFade);
        animatorSet.setDuration(1200);
        animatorSet.start();

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                sloganFade.setDuration(700);
                sloganFade.start();
            }
        }, 1200);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        }, 3000);
    }
}