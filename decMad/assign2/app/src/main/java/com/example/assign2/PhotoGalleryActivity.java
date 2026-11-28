package com.example.assign2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PhotoGalleryActivity extends AppCompatActivity {

    private ImageView ivGallery;
    private TextView tvImageTitle, tvImageCounter;
    private Button btnPrevious, btnReset, btnNext;

    private final int[] imageResources = {
            R.drawable.ic_mountain,
            R.drawable.ic_beach,
            R.drawable.ic_forest,
            R.drawable.ic_city
    };

    private final String[] imageTitles = {
            "Mountain Sunrise",
            "Sunny Beach Paradise",
            "Deep Pine Forest",
            "Modern City Skyline"
    };

    private int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_photo_gallery);

        ivGallery = findViewById(R.id.ivGallery);
        tvImageTitle = findViewById(R.id.tvImageTitle);
        tvImageCounter = findViewById(R.id.tvImageCounter);
        btnPrevious = findViewById(R.id.btnPrevious);
        btnReset = findViewById(R.id.btnReset);
        btnNext = findViewById(R.id.btnNext);

        updateGalleryDisplay();

        btnNext.setOnClickListener(v -> {
            if (currentIndex < imageResources.length - 1) {
                currentIndex++;
                updateGalleryDisplay();
            } else {
                Toast.makeText(this, "You have reached the last photo!", Toast.LENGTH_SHORT).show();
            }
        });

        btnPrevious.setOnClickListener(v -> {
            if (currentIndex > 0) {
                currentIndex--;
                updateGalleryDisplay();
            } else {
                Toast.makeText(this, "You are at the first photo!", Toast.LENGTH_SHORT).show();
            }
        });

        btnReset.setOnClickListener(v -> {
            currentIndex = 0;
            updateGalleryDisplay();
            Toast.makeText(this, "Gallery reset to first photo", Toast.LENGTH_SHORT).show();
        });
    }

    private void updateGalleryDisplay() {
        ivGallery.setImageResource(imageResources[currentIndex]);
        tvImageTitle.setText(imageTitles[currentIndex]);
        tvImageCounter.setText("Image " + (currentIndex + 1) + " of " + imageResources.length);
    }
}
