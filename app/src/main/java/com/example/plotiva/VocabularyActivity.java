package com.example.plotiva;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.material.card.MaterialCardView;

public class VocabularyActivity extends AppCompatActivity {

    private static final String[][] WORDS = {
            {"Courage", "தைரியம்", "She showed great courage during the speech."},
            {"Inspire", "ஊக்கப்படுத்து", "Good teachers inspire students to dream big."},
            {"Curious", "ஆர்வமுள்ள", "The curious child asked many questions."},
            {"Improve", "மேம்படுத்து", "Reading daily will improve your English."},
            {"Honest", "நேர்மையான", "Always be honest with your friends."},
            {"Patience", "பொறுமை", "Learning a new skill takes patience."},
            {"Creative", "படைப்பாற்றல் மிக்க", "He wrote a very creative adventure story."},
            {"Kindness", "அன்பு / கருணை", "A small act of kindness makes someone smile."}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vocabulary);

        LinearLayout container = findViewById(R.id.container_vocab);

        for (String[] entry : WORDS) {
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

            TextView wordView = new TextView(this);
            wordView.setText(entry[0]);
            wordView.setTextSize(18f);
            wordView.setTextColor(ContextCompat.getColor(this, R.color.purple_dark));
            wordView.setTypeface(null, android.graphics.Typeface.BOLD);

            TextView tamilView = new TextView(this);
            tamilView.setText("Tamil: " + entry[1]);
            tamilView.setTextSize(15f);
            tamilView.setTextColor(ContextCompat.getColor(this, R.color.pink_accent));
            tamilView.setPadding(0, 6, 0, 8);

            TextView exampleView = new TextView(this);
            exampleView.setText("Example: " + entry[2]);
            exampleView.setTextSize(14f);
            exampleView.setTextColor(ContextCompat.getColor(this, R.color.text_secondary));

            inner.addView(wordView);
            inner.addView(tamilView);
            inner.addView(exampleView);
            card.addView(inner);
            container.addView(card);
        }
    }
}
