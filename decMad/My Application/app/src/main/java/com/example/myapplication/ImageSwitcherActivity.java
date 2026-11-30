package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class ImageSwitcherActivity extends AppCompatActivity {
    private final int[] images = {R.drawable.img_sample_1, R.drawable.img_sample_2, R.drawable.img_sample_3};
    private int index = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Image Switcher");
        setContentView(R.layout.activity_image_switcher);

        ImageView imageView = findViewById(R.id.imageView);
        Button btnPrev = findViewById(R.id.btnPrev);
        Button btnNext = findViewById(R.id.btnNext);

        btnPrev.setOnClickListener(v -> {
            index = (index - 1 + images.length) % images.length;
            imageView.setImageResource(images[index]);
        });

        btnNext.setOnClickListener(v -> {
            index = (index + 1) % images.length;
            imageView.setImageResource(images[index]);
        });
    }
}
