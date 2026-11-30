package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatActivity;

public class ImageVisibilityToggleActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Image Visibility Toggle");
        setContentView(R.layout.activity_image_visibility_toggle);

        ImageView imageView = findViewById(R.id.imageView);
        ToggleButton toggleVis = findViewById(R.id.toggleVis);
        toggleVis.setChecked(true);

        toggleVis.setOnCheckedChangeListener((buttonView, isChecked) -> {
            imageView.setVisibility(isChecked ? View.VISIBLE : View.INVISIBLE);
        });
    }
}
