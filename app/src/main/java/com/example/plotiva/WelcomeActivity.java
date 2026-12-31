package com.example.plotiva;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        MaterialButton getStartedButton = findViewById(R.id.btn_get_started);
        MaterialButton loginButton = findViewById(R.id.btn_login);

        getStartedButton.setOnClickListener(v -> {
            startActivity(new Intent(WelcomeActivity.this, MainActivity.class));
            finish();
        });

        loginButton.setOnClickListener(v ->
                Toast.makeText(WelcomeActivity.this, R.string.toast_login, Toast.LENGTH_SHORT).show()
        );
    }
}
