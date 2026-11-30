package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class FrameStyleActivity extends AppCompatActivity {

    private ImageView ivFramedPhoto;
    private TextView tvFrameStatus;
    private Button btnSolidFrame, btnRoundFrame, btnDashedFrame;
    private View rootLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_frame_style);

        rootLayout = findViewById(R.id.rootLayout);
        ivFramedPhoto = findViewById(R.id.ivFramedPhoto);
        tvFrameStatus = findViewById(R.id.tvFrameStatus);
        btnSolidFrame = findViewById(R.id.btnSolidFrame);
        btnRoundFrame = findViewById(R.id.btnRoundFrame);
        btnDashedFrame = findViewById(R.id.btnDashedFrame);

        btnSolidFrame.setOnClickListener(v -> {
            ivFramedPhoto.setBackgroundResource(R.drawable.frame_border_solid);
            tvFrameStatus.setText("Frame Style: Solid Border");
            Snackbar.make(rootLayout, "Applied Solid Frame", Snackbar.LENGTH_SHORT).show();
        });

        btnRoundFrame.setOnClickListener(v -> {
            ivFramedPhoto.setBackgroundResource(R.drawable.frame_border_round);
            tvFrameStatus.setText("Frame Style: Rounded Border");
            Snackbar.make(rootLayout, "Applied Rounded Frame", Snackbar.LENGTH_SHORT).show();
        });

        btnDashedFrame.setOnClickListener(v -> {
            ivFramedPhoto.setBackgroundResource(R.drawable.frame_border_dashed);
            tvFrameStatus.setText("Frame Style: Dashed Border");
            Snackbar.make(rootLayout, "Applied Dashed Frame", Snackbar.LENGTH_SHORT).show();
        });
    }
}
