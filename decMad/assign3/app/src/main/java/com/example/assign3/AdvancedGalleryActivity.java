package com.example.assign3;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;

public class AdvancedGalleryActivity extends AppCompatActivity {

    private ImageView ivGallery;
    private TextView tvGalleryStatus;
    private Button btnGalleryPopup;

    private String currentImageName = "Mountain View";
    private float currentRotation = 0f;
    private float currentScale = 1.0f;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_advanced_gallery);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Advanced Gallery App");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        ivGallery = findViewById(R.id.ivGallery);
        tvGalleryStatus = findViewById(R.id.tvGalleryStatus);
        btnGalleryPopup = findViewById(R.id.btnGalleryPopup);

        btnGalleryPopup.setOnClickListener(v -> showGalleryPopup());
        updateStatus();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_pract7_options, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.img_mountain) {
            ivGallery.setImageResource(R.drawable.ic_mountain);
            currentImageName = "Mountain View";
        } else if (id == R.id.img_nature) {
            ivGallery.setImageResource(R.drawable.ic_nature);
            currentImageName = "Nature Forest";
        } else if (id == R.id.img_city) {
            ivGallery.setImageResource(R.drawable.ic_city);
            currentImageName = "City Skyline";
        } else if (id == R.id.img_tech) {
            ivGallery.setImageResource(R.drawable.ic_tech);
            currentImageName = "Tech Circuit";
        } else {
            return super.onOptionsItemSelected(item);
        }

        updateStatus();
        Toast.makeText(this, "Loaded: " + currentImageName, Toast.LENGTH_SHORT).show();
        return true;
    }

    private void showGalleryPopup() {
        PopupMenu popup = new PopupMenu(this, btnGalleryPopup);
        popup.getMenuInflater().inflate(R.menu.menu_pract7_popup, popup.getMenu());

        popup.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.pop_rotate) {
                currentRotation = (currentRotation + 90f) % 360f;
                ivGallery.setRotation(currentRotation);
            } else if (id == R.id.pop_enlarge) {
                currentScale = Math.min(2.0f, currentScale + 0.25f);
                ivGallery.setScaleX(currentScale);
                ivGallery.setScaleY(currentScale);
            } else if (id == R.id.pop_shrink) {
                currentScale = Math.max(0.5f, currentScale - 0.25f);
                ivGallery.setScaleX(currentScale);
                ivGallery.setScaleY(currentScale);
            } else if (id == R.id.pop_reset) {
                currentRotation = 0f;
                currentScale = 1.0f;
                ivGallery.setRotation(currentRotation);
                ivGallery.setScaleX(currentScale);
                ivGallery.setScaleY(currentScale);
            }
            updateStatus();
            Toast.makeText(this, item.getTitle(), Toast.LENGTH_SHORT).show();
            return true;
        });

        popup.show();
    }

    private void updateStatus() {
        tvGalleryStatus.setText("Current: " + currentImageName + " | Rotation: " + (int) currentRotation + "° | Scale: " + String.format("%.2f", currentScale) + "x");
    }
}
