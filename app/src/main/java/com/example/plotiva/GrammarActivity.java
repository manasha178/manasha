package com.example.plotiva;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.material.card.MaterialCardView;

public class GrammarActivity extends AppCompatActivity {

    private static final String[][] LESSONS = {
            {"1. Nouns", "Names a person, place, thing, or idea.", "Example: Maya visited the library in Chennai."},
            {"2. Pronouns", "Replaces a noun to avoid repetition.", "Example: Rahul studied hard, and he passed."},
            {"3. Verbs", "Shows an action or state of being.", "Example: She writes a new story every day."},
            {"4. Adjectives", "Describes a noun or pronoun.", "Example: It was a bright, sunny morning."},
            {"5. Simple Present", "Used for habits and general facts.", "Example: I read English books every evening."},
            {"6. Simple Past", "Used for completed past actions.", "Example: We completed the project yesterday."},
            {"7. Future Tense", "Used for actions that will happen.", "Example: Tomorrow I will speak on stage."}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grammar);

        LinearLayout container = findViewById(R.id.container_grammar);

        for (String[] lesson : LESSONS) {
            MaterialCardView card = new MaterialCardView(this);
            LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            cardParams.bottomMargin = 16;
            card.setLayoutParams(cardParams);
            card.setRadius(24f);
            card.setCardBackgroundColor(ContextCompat.getColor(this, R.color.white));

            LinearLayout inner = new LinearLayout(this);
            inner.setOrientation(LinearLayout.VERTICAL);
            inner.setPadding(36, 28, 36, 28);

            TextView titleView = new TextView(this);
            titleView.setText(lesson[0]);
            titleView.setTextSize(17f);
            titleView.setTextColor(ContextCompat.getColor(this, R.color.purple_dark));
            titleView.setTypeface(null, android.graphics.Typeface.BOLD);

            TextView ruleView = new TextView(this);
            ruleView.setText(lesson[1]);
            ruleView.setTextSize(14f);
            ruleView.setTextColor(ContextCompat.getColor(this, R.color.text_primary));
            ruleView.setPadding(0, 6, 0, 6);

            TextView exampleView = new TextView(this);
            exampleView.setText(lesson[2]);
            exampleView.setTextSize(14f);
            exampleView.setTextColor(ContextCompat.getColor(this, R.color.pink_accent));

            inner.addView(titleView);
            inner.addView(ruleView);
            inner.addView(exampleView);
            card.addView(inner);
            container.addView(card);
        }
    }
}
