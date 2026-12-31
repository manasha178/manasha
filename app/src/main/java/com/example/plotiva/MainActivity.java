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

        MaterialButton storyWritingButton = findViewById(R.id.btn_story_writing);
        MaterialButton vocabularyButton = findViewById(R.id.btn_vocabulary);
        MaterialButton grammarButton = findViewById(R.id.btn_grammar);
        MaterialButton communicationButton = findViewById(R.id.btn_communication);

        storyWritingButton.setOnClickListener(v ->
                Toast.makeText(this, R.string.toast_story_writing, Toast.LENGTH_SHORT).show()
        );
        vocabularyButton.setOnClickListener(v ->
                Toast.makeText(this, R.string.toast_vocabulary, Toast.LENGTH_SHORT).show()
        );
        grammarButton.setOnClickListener(v ->
                Toast.makeText(this, R.string.toast_grammar, Toast.LENGTH_SHORT).show()
        );
        communicationButton.setOnClickListener(v ->
                Toast.makeText(this, R.string.toast_communication, Toast.LENGTH_SHORT).show()
        );
    }
}
