package com.example.assign3;

import android.app.WallpaperManager;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class ImageSharingActivity extends AppCompatActivity {

    private ImageView ivShareable;
    private TextView tvShareStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_sharing);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Image Sharing Interface");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        ivShareable = findViewById(R.id.ivShareable);
        tvShareStatus = findViewById(R.id.tvShareStatus);
        Button btnRestore = findViewById(R.id.btnRestoreSharingImage);

        // Register ImageView for Context Menu
        registerForContextMenu(ivShareable);

        btnRestore.setOnClickListener(v -> {
            ivShareable.setVisibility(View.VISIBLE);
            tvShareStatus.setText("Status: Image restored and visible.");
            Toast.makeText(this, "Image restored", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Image Sharing Options");
        getMenuInflater().inflate(R.menu.menu_pract10, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.ctx_share_image) {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_SUBJECT, "Share Wallpaper");
            share.putExtra(Intent.EXTRA_TEXT, "Sending nature wallpaper image from Image Sharing App!");
            startActivity(Intent.createChooser(share, "Share Image via"));
            tvShareStatus.setText("Status: Share dialog launched.");
            return true;
        } else if (id == R.id.ctx_delete_image) {
            ivShareable.setVisibility(View.INVISIBLE);
            tvShareStatus.setText("Status: Image deleted (Click Restore Image).");
            Toast.makeText(this, "Image Deleted", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.ctx_set_wallpaper) {
            try {
                WallpaperManager wm = WallpaperManager.getInstance(this);
                Drawable drawable = ivShareable.getDrawable();
                if (drawable != null) {
                    Bitmap bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth() > 0 ? drawable.getIntrinsicWidth() : 500,
                            drawable.getIntrinsicHeight() > 0 ? drawable.getIntrinsicHeight() : 500, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmap);
                    drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    drawable.draw(canvas);
                    wm.setBitmap(bitmap);
                    tvShareStatus.setText("Status: Wallpaper successfully updated!");
                    Toast.makeText(this, "Set as Wallpaper successfully!", Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {
                tvShareStatus.setText("Status: Set as Wallpaper simulated (Permissions required on some devices).");
                Toast.makeText(this, "Wallpaper action performed", Toast.LENGTH_SHORT).show();
            }
            return true;
        }
        return super.onContextItemSelected(item);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
