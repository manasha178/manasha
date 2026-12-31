package com.example.plotiva;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class StoryEditorActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "plotiva_stories";
    private static final String KEY_TITLE = "draft_title";
    private static final String KEY_BODY = "draft_body";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_story_editor);

        TextInputEditText titleInput = findViewById(R.id.et_story_title);
        TextInputEditText bodyInput = findViewById(R.id.et_story_body);
        MaterialButton saveButton = findViewById(R.id.btn_save_story);
        MaterialButton clearButton = findViewById(R.id.btn_clear_story);

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        String incomingTitle = getIntent().getStringExtra("title");
        if (!TextUtils.isEmpty(incomingTitle)) {
            titleInput.setText(incomingTitle);
        } else {
            titleInput.setText(prefs.getString(KEY_TITLE, ""));
        }
        bodyInput.setText(prefs.getString(KEY_BODY, ""));

        saveButton.setOnClickListener(v -> {
            String title = titleInput.getText() != null ? titleInput.getText().toString().trim() : "";
            String body = bodyInput.getText() != null ? bodyInput.getText().toString().trim() : "";

            if (TextUtils.isEmpty(title) && TextUtils.isEmpty(body)) {
                Toast.makeText(this, R.string.toast_story_empty, Toast.LENGTH_SHORT).show();
                return;
            }

            prefs.edit()
                    .putString(KEY_TITLE, title)
                    .putString(KEY_BODY, body)
                    .apply();
            Toast.makeText(this, R.string.toast_story_saved, Toast.LENGTH_SHORT).show();
        });

        clearButton.setOnClickListener(v -> {
            titleInput.setText("");
            bodyInput.setText("");
            prefs.edit().remove(KEY_TITLE).remove(KEY_BODY).apply();
        });
    }
}
