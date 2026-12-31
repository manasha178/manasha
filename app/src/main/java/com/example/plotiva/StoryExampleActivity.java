package com.example.plotiva;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class StoryExampleActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_story_example);

        String title = getIntent().getStringExtra("title");
        String category = getIntent().getStringExtra("category");
        String example = getIntent().getStringExtra("example");

        TextView titleView = findViewById(R.id.tv_example_title);
        TextView categoryView = findViewById(R.id.tv_example_category);
        TextView bodyView = findViewById(R.id.tv_example_body);

        titleView.setText(title != null ? title : "");
        categoryView.setText(category != null ? category : "");
        bodyView.setText(example != null ? example : "");

        MaterialButton writeButton = findViewById(R.id.btn_write_from_example);
        writeButton.setOnClickListener(v -> {
            Intent intent = new Intent(StoryExampleActivity.this, StoryEditorActivity.class);
            intent.putExtra("title", title);
            startActivity(intent);
        });
    }
}
