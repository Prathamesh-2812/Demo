package com.example.assign3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;

public class PhotoEditingMenuActivity extends AppCompatActivity {

    private ImageView ivEditingPhoto;
    private TextView tvEditStatus;
    private Button btnPhotoEditPopup;

    private float photoRotation = 0f;
    private float photoScale = 1.0f;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_photo_editing_menu);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Photo Editing Menu App");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        ivEditingPhoto = findViewById(R.id.ivEditingPhoto);
        tvEditStatus = findViewById(R.id.tvEditStatus);
        btnPhotoEditPopup = findViewById(R.id.btnPhotoEditPopup);

        btnPhotoEditPopup.setOnClickListener(v -> showPhotoEditPopup());
    }

    private void showPhotoEditPopup() {
        PopupMenu popup = new PopupMenu(this, btnPhotoEditPopup);
        popup.getMenuInflater().inflate(R.menu.menu_pract14, popup.getMenu());

        popup.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.pop_rotate_left) {
                photoRotation = (photoRotation - 90f) % 360f;
                ivEditingPhoto.setRotation(photoRotation);
            } else if (id == R.id.pop_rotate_right) {
                photoRotation = (photoRotation + 90f) % 360f;
                ivEditingPhoto.setRotation(photoRotation);
            } else if (id == R.id.pop_size_inc) {
                photoScale = Math.min(2.0f, photoScale + 0.25f);
                ivEditingPhoto.setScaleX(photoScale);
                ivEditingPhoto.setScaleY(photoScale);
            } else if (id == R.id.pop_size_dec) {
                photoScale = Math.max(0.5f, photoScale - 0.25f);
                ivEditingPhoto.setScaleX(photoScale);
                ivEditingPhoto.setScaleY(photoScale);
            } else if (id == R.id.pop_edit_reset) {
                photoRotation = 0f;
                photoScale = 1.0f;
                ivEditingPhoto.setRotation(photoRotation);
                ivEditingPhoto.setScaleX(photoScale);
                ivEditingPhoto.setScaleY(photoScale);
            }

            updateStatus();
            Toast.makeText(this, item.getTitle(), Toast.LENGTH_SHORT).show();
            return true;
        });

        popup.show();
    }

    private void updateStatus() {
        tvEditStatus.setText("Rotation: " + (int) photoRotation + "° | Scale: " + String.format("%.2f", photoScale) + "x");
    }

    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
