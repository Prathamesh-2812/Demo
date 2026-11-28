package com.example.assign3;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;

public class InteractiveImageGalleryActivity extends AppCompatActivity {

    private ImageView ivInteractiveGallery;
    private TextView tvInteractiveStatus;
    private Button btnInteractivePopup;

    private String currentTitle = "Tech Circuit";
    private float galRotation = 0f;
    private float galScale = 1.0f;
    private boolean isGrayscale = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_interactive_image_gallery);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Interactive Image Gallery");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        ivInteractiveGallery = findViewById(R.id.ivInteractiveGallery);
        tvInteractiveStatus = findViewById(R.id.tvInteractiveStatus);
        btnInteractivePopup = findViewById(R.id.btnInteractivePopup);

        // 1. Context Menu on ImageView
        registerForContextMenu(ivInteractiveGallery);

        // 2. Popup Menu on Button
        btnInteractivePopup.setOnClickListener(v -> showTransformPopup());
    }

    // --- Options Menu (Change Image) ---
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_pract19_options, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.gal_img_1) {
            ivInteractiveGallery.setImageResource(R.drawable.ic_mountain);
            currentTitle = "Mountain";
        } else if (id == R.id.gal_img_2) {
            ivInteractiveGallery.setImageResource(R.drawable.ic_city);
            currentTitle = "City";
        } else if (id == R.id.gal_img_3) {
            ivInteractiveGallery.setImageResource(R.drawable.ic_nature);
            currentTitle = "Nature";
        } else if (id == R.id.gal_img_4) {
            ivInteractiveGallery.setImageResource(R.drawable.ic_tech);
            currentTitle = "Tech Circuit";
        } else {
            return super.onOptionsItemSelected(item);
        }

        updateStatus();
        Toast.makeText(this, "Loaded: " + currentTitle, Toast.LENGTH_SHORT).show();
        return true;
    }

    // --- Context Menu (Long press on image) ---
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Context Menu: " + currentTitle);
        getMenuInflater().inflate(R.menu.menu_pract19_context, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.ctx_gal_info) {
            new AlertDialog.Builder(this)
                    .setTitle("Image Information")
                    .setMessage("Title: " + currentTitle + "\nScale: " + String.format("%.2f", galScale) + "x\nRotation: " + (int) galRotation + "°\nFilter: " + (isGrayscale ? "Grayscale" : "Normal"))
                    .setPositiveButton("OK", null)
                    .show();
            return true;
        } else if (id == R.id.ctx_gal_invert) {
            isGrayscale = !isGrayscale;
            if (isGrayscale) {
                ColorMatrix matrix = new ColorMatrix();
                matrix.setSaturation(0);
                ivInteractiveGallery.setColorFilter(new ColorMatrixColorFilter(matrix));
                Toast.makeText(this, "Grayscale filter applied", Toast.LENGTH_SHORT).show();
            } else {
                ivInteractiveGallery.clearColorFilter();
                Toast.makeText(this, "Normal color restored", Toast.LENGTH_SHORT).show();
            }
            return true;
        } else if (id == R.id.ctx_gal_reset) {
            galRotation = 0f;
            galScale = 1.0f;
            isGrayscale = false;
            ivInteractiveGallery.setRotation(galRotation);
            ivInteractiveGallery.setScaleX(galScale);
            ivInteractiveGallery.setScaleY(galScale);
            ivInteractiveGallery.clearColorFilter();
            updateStatus();
            Toast.makeText(this, "All adjustments reset", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }

    // --- Popup Menu (Transform Controls) ---
    private void showTransformPopup() {
        PopupMenu popup = new PopupMenu(this, btnInteractivePopup);
        popup.getMenuInflater().inflate(R.menu.menu_pract19_popup, popup.getMenu());

        popup.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.pop_gal_rotate) {
                galRotation = (galRotation + 90f) % 360f;
                ivInteractiveGallery.setRotation(galRotation);
            } else if (id == R.id.pop_gal_zoom_in) {
                galScale = Math.min(2.0f, galScale + 0.2f);
                ivInteractiveGallery.setScaleX(galScale);
                ivInteractiveGallery.setScaleY(galScale);
            } else if (id == R.id.pop_gal_zoom_out) {
                galScale = Math.max(0.5f, galScale - 0.2f);
                ivInteractiveGallery.setScaleX(galScale);
                ivInteractiveGallery.setScaleY(galScale);
            }
            updateStatus();
            Toast.makeText(this, item.getTitle(), Toast.LENGTH_SHORT).show();
            return true;
        });

        popup.show();
    }

    private void updateStatus() {
        tvInteractiveStatus.setText("Image: " + currentTitle + " | Rotation: " + (int) galRotation + "° | Scale: " + String.format("%.2f", galScale) + "x");
    }
}
