package com.example.plotiva;

import android.content.Intent;
import android.os.Bundle;
import android.view.inputmethod.EditorInfo;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextInputEditText searchInput = findViewById(R.id.et_search);
        searchInput.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                String query = searchInput.getText() != null ? searchInput.getText().toString().trim() : "";
                if (!query.isEmpty()) {
                    Toast.makeText(this, "Searching: " + query, Toast.LENGTH_SHORT).show();
                }
                return true;
            }
            return false;
        });

        int[] chipIds = {
                R.id.chip_adventure,
                R.id.chip_friendship,
                R.id.chip_mystery,
                R.id.chip_fantasy,
                R.id.chip_motivation,
                R.id.chip_real_life
        };
        for (int id : chipIds) {
            Chip chip = findViewById(id);
            chip.setOnClickListener(v ->
                    Toast.makeText(this, "Category: " + chip.getText(), Toast.LENGTH_SHORT).show()
            );
        }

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

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setSelectedItemId(R.id.nav_home);
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                return true;
            } else if (itemId == R.id.nav_explore) {
                Toast.makeText(this, R.string.toast_nav_explore, Toast.LENGTH_SHORT).show();
                return true;
            } else if (itemId == R.id.nav_practice) {
                Toast.makeText(this, R.string.toast_nav_practice, Toast.LENGTH_SHORT).show();
                return true;
            } else if (itemId == R.id.nav_saved) {
                Toast.makeText(this, R.string.toast_nav_saved, Toast.LENGTH_SHORT).show();
                return true;
            } else if (itemId == R.id.nav_profile) {
                startActivity(new Intent(MainActivity.this, ProfileActivity.class));
                return true;
            }
            return false;
        });
    }
}
