package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class LikeDislikeActivity extends AppCompatActivity {

    private ToggleButton tbLike;
    private TextView tvLikeCount;
    private View rootLayout;

    private int likes = 142;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_like_dislike);

        rootLayout = findViewById(R.id.rootLayout);
        tbLike = findViewById(R.id.tbLike);
        tvLikeCount = findViewById(R.id.tvLikeCount);

        tbLike.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                likes++;
                tvLikeCount.setText(likes + " Likes");
                Snackbar.make(rootLayout, "You liked Alex's post! ❤️", Snackbar.LENGTH_SHORT).show();
            } else {
                likes--;
                tvLikeCount.setText(likes + " Likes");
                Snackbar.make(rootLayout, "You unliked this post.", Snackbar.LENGTH_SHORT).show();
            }
        });
    }
}
