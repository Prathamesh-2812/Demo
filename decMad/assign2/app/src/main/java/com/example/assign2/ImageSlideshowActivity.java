package com.example.assign2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ImageSlideshowActivity extends AppCompatActivity {

    private ImageView ivSlideshow;
    private TextView tvSlideCaption, tvSlidePosition;
    private Button btnSlidePrev, btnSlideNext;

    private final int[] slideImages = {
            R.drawable.ic_mountain,
            R.drawable.ic_beach,
            R.drawable.ic_forest,
            R.drawable.ic_city,
            R.drawable.ic_camera
    };

    private final String[] slideCaptions = {
            "Rocky Mountains at Twilight",
            "Tropical Sunny Beach Shores",
            "Misty Deep Evergreen Forest",
            "Metropolis Skyscrapers Skyline",
            "Macro Photography Studio"
    };

    private int currentSlide = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_slideshow);

        ivSlideshow = findViewById(R.id.ivSlideshow);
        tvSlideCaption = findViewById(R.id.tvSlideCaption);
        tvSlidePosition = findViewById(R.id.tvSlidePosition);
        btnSlidePrev = findViewById(R.id.btnSlidePrev);
        btnSlideNext = findViewById(R.id.btnSlideNext);

        updateSlideView();

        btnSlideNext.setOnClickListener(v -> {
            if (currentSlide < slideImages.length - 1) {
                currentSlide++;
                updateSlideView();
            } else {
                Toast.makeText(this, "Reached the last slide! (Slide " + (currentSlide + 1) + " of " + slideImages.length + ")", Toast.LENGTH_SHORT).show();
            }
        });

        btnSlidePrev.setOnClickListener(v -> {
            if (currentSlide > 0) {
                currentSlide--;
                updateSlideView();
            } else {
                Toast.makeText(this, "Already at the first slide! (Slide 1 of " + slideImages.length + ")", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateSlideView() {
        ivSlideshow.setImageResource(slideImages[currentSlide]);
        tvSlideCaption.setText(slideCaptions[currentSlide]);
        tvSlidePosition.setText("Slide: " + (currentSlide + 1) + " of " + slideImages.length);
        Toast.makeText(this, "Displaying Slide " + (currentSlide + 1), Toast.LENGTH_SHORT).show();
    }
}
