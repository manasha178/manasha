package com.example.plotiva;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.material.card.MaterialCardView;

public class CommunicationActivity extends AppCompatActivity {

    private static final String[][] TOPICS = {
            {"Day 1: Introduce Yourself", "Speak for 1 minute about your name, city, and hobbies."},
            {"Day 2: My Daily Routine", "Describe your day from morning to night in simple English."},
            {"Day 3: My Favorite Book or Movie", "Tell why you liked it and what you learned from it."},
            {"Day 4: My Best Friend", "Share three qualities that make your friend special."},
            {"Day 5: A Memorable Trip", "Talk about a place you visited and your favorite moment."},
            {"Day 6: My Future Goal", "Explain what you want to become and how you will prepare."},
            {"Day 7: Why Reading Matters", "Give two reasons why students should read every day."}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_communication);

        LinearLayout container = findViewById(R.id.container_communication);

        for (String[] topic : TOPICS) {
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
            titleView.setText(topic[0]);
            titleView.setTextSize(17f);
            titleView.setTextColor(ContextCompat.getColor(this, R.color.purple_dark));
            titleView.setTypeface(null, android.graphics.Typeface.BOLD);

            TextView promptView = new TextView(this);
            promptView.setText(topic[1]);
            promptView.setTextSize(14f);
            promptView.setTextColor(ContextCompat.getColor(this, R.color.text_secondary));
            promptView.setPadding(0, 6, 0, 0);

            inner.addView(titleView);
            inner.addView(promptView);
            card.addView(inner);
            container.addView(card);
        }
    }
}
