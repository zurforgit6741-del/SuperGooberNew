package com.example.supergoober;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LevelOneActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_level_one);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }

    @Override
    protected void onResume() {
        super.onResume();
        applyBackgroundPicture();
    }

    private void applyBackgroundPicture() {
        SharedPreferences prefs = getSharedPreferences(SettingsActivity.PREFS_NAME, Context.MODE_PRIVATE);
        String savedBg = prefs.getString(SettingsActivity.KEY_BACKGROUND_NAME, "bg_default.png");

        View mainLayout = findViewById(R.id.main);
        if (mainLayout == null) {
            return;
        }

        if ("bg_cyberpunk.png".equals(savedBg)) {
            mainLayout.setBackgroundResource(R.drawable.bg_cyberpunk);
        } else if ("bg_countryside.png".equals(savedBg)) {
            mainLayout.setBackgroundResource(R.drawable.bg_countryside);
        } else if ("bg_desert.png".equals(savedBg)) {
            mainLayout.setBackgroundResource(R.drawable.bg_desert);
        } else if ("bg_floatingislands.png".equals(savedBg)) {
            mainLayout.setBackgroundResource(R.drawable.bg_floatingislands);
        } else {
            mainLayout.setBackgroundResource(R.drawable.bg_default);
        }
    }
}