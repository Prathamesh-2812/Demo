package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class MotivationalQuoteActivity extends AppCompatActivity {

    private ImageView ivQuoteScene;
    private TextView tvQuoteText;
    private Button btnNextQuote;
    private View rootLayout;

    private final String[] quotes = {
            "“Push yourself, because no one else is going to do it for you.”",
            "“Success does not just find you. You have to go out and get it.”",
            "“The harder you work for something, the greater you will feel when you achieve it.”",
            "“Dream bigger. Do bigger. Never give up!”"
    };

    private final int[] drawables = {
            R.drawable.ic_forest,
            R.drawable.ic_mountain,
            R.drawable.ic_beach,
            R.drawable.ic_city
    };

    private int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_motivational_quote);

        rootLayout = findViewById(R.id.rootLayout);
        ivQuoteScene = findViewById(R.id.ivQuoteScene);
        tvQuoteText = findViewById(R.id.tvQuoteText);
        btnNextQuote = findViewById(R.id.btnNextQuote);

        btnNextQuote.setOnClickListener(v -> {
            currentIndex = (currentIndex + 1) % quotes.length;
            tvQuoteText.setText(quotes[currentIndex]);
            ivQuoteScene.setImageResource(drawables[currentIndex]);

            Snackbar.make(rootLayout, "Quote #" + (currentIndex + 1) + " loaded ✨", Snackbar.LENGTH_SHORT).show();
        });
    }
}
