package com.example.makangapaul_20243498;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class TimeTableActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_time_table);

        Button btnBack = findViewById(R.id.btn_back_time_table);
        btnBack.setOnClickListener(v -> {
            finish(); // Goes back to MainActivity
        });
    }
}