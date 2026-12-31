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

        MaterialButton getStartedButton = findViewById(R.id.btn_get_started);
        getStartedButton.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, R.string.welcome_toast, Toast.LENGTH_SHORT).show()
        );
    }
}
