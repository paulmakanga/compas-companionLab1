package com.example.makangapaul_20243498;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class NoticesActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notices);

        Button btnBack = findViewById(R.id.btn_back_notices);
        btnBack.setOnClickListener(v -> {
            finish(); // Goes back to MainActivity
        });
    }
}