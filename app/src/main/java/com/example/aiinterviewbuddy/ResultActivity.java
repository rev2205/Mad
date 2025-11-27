package com.example.aiinterviewbuddy;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        int score = getIntent().getIntExtra("score", 0);
        int attempted = getIntent().getIntExtra("attempted", 0);

        TextView resultText = findViewById(R.id.resultTextView);
        resultText.setText("You got " + score + " out of " + attempted + " correct!");
    }
}
