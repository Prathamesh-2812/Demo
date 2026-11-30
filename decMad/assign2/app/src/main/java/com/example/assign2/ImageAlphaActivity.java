package com.example.assign2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ImageAlphaActivity extends AppCompatActivity {

    private ImageView ivAlphaTarget;
    private TextView tvAlphaValue;
    private Button btnIncreaseAlpha, btnDecreaseAlpha;

    private float currentAlpha = 1.0f;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_alpha);

        ivAlphaTarget = findViewById(R.id.ivAlphaTarget);
        tvAlphaValue = findViewById(R.id.tvAlphaValue);
        btnIncreaseAlpha = findViewById(R.id.btnIncreaseAlpha);
        btnDecreaseAlpha = findViewById(R.id.btnDecreaseAlpha);

        btnIncreaseAlpha.setOnClickListener(v -> {
            if (currentAlpha < 1.0f) {
                currentAlpha = Math.min(1.0f, currentAlpha + 0.2f);
                updateAlphaDisplay();
                Toast.makeText(this, "Alpha: " + getPercentage() + "%", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Maximum Opacity (100%)", Toast.LENGTH_SHORT).show();
            }
        });

        btnDecreaseAlpha.setOnClickListener(v -> {
            if (currentAlpha > 0.2f) {
                currentAlpha = Math.max(0.1f, currentAlpha - 0.2f);
                updateAlphaDisplay();
                Toast.makeText(this, "Alpha: " + getPercentage() + "%", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Minimum Opacity (10%)", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateAlphaDisplay() {
        ivAlphaTarget.setAlpha(currentAlpha);
        tvAlphaValue.setText(String.format("Current Alpha: %.1f (%d%%)", currentAlpha, getPercentage()));
    }

    private int getPercentage() {
        return Math.round(currentAlpha * 100);
    }
}
