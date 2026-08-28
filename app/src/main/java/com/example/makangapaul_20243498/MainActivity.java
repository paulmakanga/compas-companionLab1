 package com.example.makangapaul_20243498;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnHome = findViewById(R.id.btn_home);
        Button btnTimeTable = findViewById(R.id.btn_time_table);
        Button btnNotices = findViewById(R.id.btn_notices);

        btnHome.setOnClickListener(v -> {
            Toast.makeText(this, getString(R.string.already_home_toast), Toast.LENGTH_SHORT).show();
        });

        btnTimeTable.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, TimeTableActivity.class);
            startActivity(intent);
        });

        btnNotices.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, NoticesActivity.class);
            startActivity(intent);
        });
    }
}