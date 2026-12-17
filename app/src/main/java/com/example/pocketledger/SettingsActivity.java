
package com.example.pocketledger;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.google.android.material.materialswitch.MaterialSwitch;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 50, 30, 30);

        TextView heading = new TextView(this);
        heading.setText("Settings");
        heading.setTextSize(28);
        heading.setPadding(0, 0, 0, 30);

        MaterialSwitch darkMode = new MaterialSwitch(this);
        darkMode.setText("Dark Mode");

        int currentMode = AppCompatDelegate.getDefaultNightMode();

        darkMode.setChecked(
                currentMode == AppCompatDelegate.MODE_NIGHT_YES
        );

        darkMode.setOnCheckedChangeListener((button, checked) -> {

            AppCompatDelegate.setDefaultNightMode(
                    checked
                            ? AppCompatDelegate.MODE_NIGHT_YES
                            : AppCompatDelegate.MODE_NIGHT_NO
            );

        });

        layout.addView(heading);
        layout.addView(darkMode);

        setContentView(layout);
    }
}
