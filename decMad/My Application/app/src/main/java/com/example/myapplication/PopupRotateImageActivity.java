package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupMenu;
import androidx.appcompat.app.AppCompatActivity;

public class PopupRotateImageActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Rotate Image Popup");
        setContentView(R.layout.activity_popup_rotate_image);

        ImageView imageView = findViewById(R.id.imageView);
        Button btnRotate = findViewById(R.id.btnRotate);

        btnRotate.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(this, btnRotate);
            popup.getMenu().add(0, 1, 0, "Rotate 90°");
            popup.getMenu().add(0, 2, 1, "Rotate 180°");
            popup.getMenu().add(0, 3, 2, "Reset (0°)");
            popup.setOnMenuItemClickListener(item -> {
                if (item.getItemId() == 1) imageView.setRotation(imageView.getRotation() + 90f);
                else if (item.getItemId() == 2) imageView.setRotation(imageView.getRotation() + 180f);
                else imageView.setRotation(0f);
                return true;
            });
            popup.show();
        });
    }
}
