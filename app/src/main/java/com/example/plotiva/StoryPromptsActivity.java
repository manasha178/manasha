package com.example.plotiva;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.util.List;
import java.util.Random;

public class StoryPromptsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_story_prompts);

        LinearLayout container = findViewById(R.id.container_prompts);
        LayoutInflater inflater = LayoutInflater.from(this);
        List<StoryPrompt> prompts = StoryPromptData.getPrompts();

        for (StoryPrompt prompt : prompts) {
            View item = inflater.inflate(R.layout.item_story_prompt, container, false);
            TextView titleView = item.findViewById(R.id.tv_prompt_title);
            TextView categoryView = item.findViewById(R.id.tv_prompt_category);

            titleView.setText(prompt.id + ". " + prompt.title);
            categoryView.setText(prompt.category);

            item.setOnClickListener(v -> {
                Intent intent = new Intent(StoryPromptsActivity.this, StoryExampleActivity.class);
                intent.putExtra("title", prompt.title);
                intent.putExtra("category", prompt.category);
                intent.putExtra("example", prompt.exampleStory);
                startActivity(intent);
            });

            container.addView(item);
        }

        MaterialButton randomButton = findViewById(R.id.btn_random_prompt);
        randomButton.setOnClickListener(v -> {
            StoryPrompt randomPrompt = prompts.get(new Random().nextInt(prompts.size()));
            Intent intent = new Intent(StoryPromptsActivity.this, StoryExampleActivity.class);
            intent.putExtra("title", randomPrompt.title);
            intent.putExtra("category", randomPrompt.category);
            intent.putExtra("example", randomPrompt.exampleStory);
            startActivity(intent);
        });

        MaterialButton openEditorButton = findViewById(R.id.btn_open_editor);
        openEditorButton.setOnClickListener(v ->
                startActivity(new Intent(StoryPromptsActivity.this, StoryEditorActivity.class))
        );
    }
}
