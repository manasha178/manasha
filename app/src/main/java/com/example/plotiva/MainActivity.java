package com.example.plotiva;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialButton createButton = findViewById(R.id.btn_create);
        MaterialButton exploreButton = findViewById(R.id.btn_explore);
        MaterialButton savedButton = findViewById(R.id.btn_saved);
        MaterialButton settingsButton = findViewById(R.id.btn_settings);

        createButton.setOnClickListener(v ->
                Toast.makeText(this, R.string.toast_create, Toast.LENGTH_SHORT).show()
        );
        exploreButton.setOnClickListener(v ->
                Toast.makeText(this, R.string.toast_explore, Toast.LENGTH_SHORT).show()
        );
        savedButton.setOnClickListener(v ->
                Toast.makeText(this, R.string.toast_saved, Toast.LENGTH_SHORT).show()
        );
        settingsButton.setOnClickListener(v ->
                Toast.makeText(this, R.string.toast_settings, Toast.LENGTH_SHORT).show()
        );
    }
}
