package com.example.helloworld;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

public class MainActivity extends Activity {
    private TextView helloText;
    private ImageButton startButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        helloText = findViewById(R.id.helloText);
        startButton = findViewById(R.id.Button_Start);

        if (savedInstanceState != null && savedInstanceState.getBoolean("started")) {
            onStartButtonClick(startButton);
        }
    }

    public void onStartButtonClick(View view) {
        startButton.setImageResource(R.drawable.android);
        startButton.setContentDescription(getString(R.string.robot));
        helloText.setVisibility(View.VISIBLE);
        startButton.setClickable(false);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean("started", helloText.getVisibility() == View.VISIBLE);
    }
}
