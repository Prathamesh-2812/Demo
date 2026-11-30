package com.example.myapplication;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupMenu;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class GalleryMenuActivity extends AppCompatActivity {
    private ImageView ivGallery;
    private float scale = 1.0f;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Gallery App");
        setContentView(R.layout.activity_gallery_menu);

        ivGallery = findViewById(R.id.ivGallery);
        Button btnActions = findViewById(R.id.btnActions);

        btnActions.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(this, btnActions);
            popup.getMenuInflater().inflate(R.menu.menu_gallery_popup, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.pop_rotate) {
                    ivGallery.setRotation(ivGallery.getRotation() + 90f);
                } else if (id == R.id.pop_zoom_in) {
                    scale += 0.2f;
                    ivGallery.setScaleX(scale);
                    ivGallery.setScaleY(scale);
                } else if (id == R.id.pop_zoom_out) {
                    if (scale > 0.4f) scale -= 0.2f;
                    ivGallery.setScaleX(scale);
                    ivGallery.setScaleY(scale);
                }
                return true;
            });
            popup.show();
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_images, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.img_1) ivGallery.setImageResource(R.drawable.img_sample_1);
        else if (id == R.id.img_2) ivGallery.setImageResource(R.drawable.img_sample_2);
        else if (id == R.id.img_3) ivGallery.setImageResource(R.drawable.img_sample_3);
        return true;
    }
}
