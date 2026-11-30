package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class BookmarkFavoriteActivity extends AppCompatActivity {

    private ImageView ivFavoriteIcon;
    private TextView tvFavoriteStatus;
    private ToggleButton tbFavorite;
    private View rootLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bookmark_favorite);

        rootLayout = findViewById(R.id.rootLayout);
        ivFavoriteIcon = findViewById(R.id.ivFavoriteIcon);
        tvFavoriteStatus = findViewById(R.id.tvFavoriteStatus);
        tbFavorite = findViewById(R.id.tbFavorite);

        tbFavorite.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                ivFavoriteIcon.setImageResource(R.drawable.ic_heart_on);
                tvFavoriteStatus.setText("Status: Added to Favorites ❤️");
                tvFavoriteStatus.setTextColor(0xFFC2185B);
                Snackbar.make(rootLayout, "Added to Favorites!", Snackbar.LENGTH_SHORT).show();
            } else {
                ivFavoriteIcon.setImageResource(R.drawable.ic_heart_off);
                tvFavoriteStatus.setText("Status: Removed from Favorites 🤍");
                tvFavoriteStatus.setTextColor(0xFF880E4F);
                Snackbar.make(rootLayout, "Removed from Favorites", Snackbar.LENGTH_SHORT).show();
            }
        });
    }
}
