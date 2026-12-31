package com.example.plotiva;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class SavedStoriesActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "plotiva_stories";
    private static final String KEY_TITLE = "draft_title";
    private static final String KEY_BODY = "draft_body";

    private SharedPreferences prefs;
    private MaterialCardView cardView;
    private TextView emptyView;
    private TextView titleView;
    private TextView bodyView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saved_stories);

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        cardView = findViewById(R.id.card_saved_story);
        emptyView = findViewById(R.id.tv_saved_empty);
        titleView = findViewById(R.id.tv_saved_title);
        bodyView = findViewById(R.id.tv_saved_body);

        MaterialButton editButton = findViewById(R.id.btn_edit_saved);
        MaterialButton deleteButton = findViewById(R.id.btn_delete_saved);

        editButton.setOnClickListener(v ->
                startActivity(new Intent(SavedStoriesActivity.this, StoryEditorActivity.class))
        );

        deleteButton.setOnClickListener(v -> {
            prefs.edit().remove(KEY_TITLE).remove(KEY_BODY).apply();
            Toast.makeText(this, R.string.toast_story_deleted, Toast.LENGTH_SHORT).show();
            loadSavedStory();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadSavedStory();
    }

    private void loadSavedStory() {
        String title = prefs.getString(KEY_TITLE, "");
        String body = prefs.getString(KEY_BODY, "");
        if (TextUtils.isEmpty(title) && TextUtils.isEmpty(body)) {
            cardView.setVisibility(View.GONE);
            emptyView.setVisibility(View.VISIBLE);
        } else {
            cardView.setVisibility(View.VISIBLE);
            emptyView.setVisibility(View.GONE);
            titleView.setText(!TextUtils.isEmpty(title) ? title : "Untitled Story");
            bodyView.setText(body);
        }
    }
}
