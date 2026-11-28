package com.example.myaccount;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private View contentPhoto, contentProjects, contentAchievements;
    private TextView tabPhoto, tabProjects, tabAchievements;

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


        contentPhoto = findViewById(R.id.contentPhoto);
        contentProjects = findViewById(R.id.contentProjects);
        contentAchievements = findViewById(R.id.contentAchievements);


        tabPhoto = findViewById(R.id.tabPhoto);
        tabProjects = findViewById(R.id.tabProjects);
        tabAchievements = findViewById(R.id.tabAchievements);

        tabPhoto.setOnClickListener(v -> showSection("photo"));
        tabProjects.setOnClickListener(v -> showSection("projects"));
        tabAchievements.setOnClickListener(v -> showSection("achievements"));


        showSection("photo");
    }

    private void showSection(String section) {
        contentPhoto.setVisibility(View.GONE);
        contentProjects.setVisibility(View.GONE);
        contentAchievements.setVisibility(View.GONE);

        switch (section) {
            case "photo":
                contentPhoto.setVisibility(View.VISIBLE);
                break;
            case "projects":
                contentProjects.setVisibility(View.VISIBLE);
                break;
            case "achievements":
                contentAchievements.setVisibility(View.VISIBLE);
                break;
        }
    }
}