package com.example.assign2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ImageSelectionActivity extends AppCompatActivity {

    private ImageView ivSelectedImage;
    private TextView tvSelectedTitle;
    private Button btnSelectMountain, btnSelectBeach, btnSelectForest, btnSelectCity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_selection);

        ivSelectedImage = findViewById(R.id.ivSelectedImage);
        tvSelectedTitle = findViewById(R.id.tvSelectedTitle);

        btnSelectMountain = findViewById(R.id.btnSelectMountain);
        btnSelectBeach = findViewById(R.id.btnSelectBeach);
        btnSelectForest = findViewById(R.id.btnSelectForest);
        btnSelectCity = findViewById(R.id.btnSelectCity);

        btnSelectMountain.setOnClickListener(v -> selectImage(R.drawable.ic_mountain, "Mountain"));
        btnSelectBeach.setOnClickListener(v -> selectImage(R.drawable.ic_beach, "Beach"));
        btnSelectForest.setOnClickListener(v -> selectImage(R.drawable.ic_forest, "Forest"));
        btnSelectCity.setOnClickListener(v -> selectImage(R.drawable.ic_city, "City"));
    }

    private void selectImage(int drawableRes, String name) {
        ivSelectedImage.setImageResource(drawableRes);
        tvSelectedTitle.setText("Currently Selected: " + name);
        Toast.makeText(this, "Selected: " + name, Toast.LENGTH_SHORT).show();
    }
}
