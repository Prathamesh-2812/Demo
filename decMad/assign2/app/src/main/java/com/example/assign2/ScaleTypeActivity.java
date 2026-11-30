package com.example.assign2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ScaleTypeActivity extends AppCompatActivity {

    private ImageView ivScaleTarget;
    private TextView tvCurrentScaleType;
    private Button btnFitCenter, btnCenterCrop, btnFitXY;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scale_type);

        ivScaleTarget = findViewById(R.id.ivScaleTarget);
        tvCurrentScaleType = findViewById(R.id.tvCurrentScaleType);
        btnFitCenter = findViewById(R.id.btnFitCenter);
        btnCenterCrop = findViewById(R.id.btnCenterCrop);
        btnFitXY = findViewById(R.id.btnFitXY);

        btnFitCenter.setOnClickListener(v -> {
            ivScaleTarget.setScaleType(ImageView.ScaleType.FIT_CENTER);
            tvCurrentScaleType.setText("Current ScaleType: FIT_CENTER");
            Toast.makeText(this, "ScaleType set to FIT_CENTER", Toast.LENGTH_SHORT).show();
        });

        btnCenterCrop.setOnClickListener(v -> {
            ivScaleTarget.setScaleType(ImageView.ScaleType.CENTER_CROP);
            tvCurrentScaleType.setText("Current ScaleType: CENTER_CROP");
            Toast.makeText(this, "ScaleType set to CENTER_CROP", Toast.LENGTH_SHORT).show();
        });

        btnFitXY.setOnClickListener(v -> {
            ivScaleTarget.setScaleType(ImageView.ScaleType.FIT_XY);
            tvCurrentScaleType.setText("Current ScaleType: FIT_XY");
            Toast.makeText(this, "ScaleType set to FIT_XY", Toast.LENGTH_SHORT).show();
        });
    }
}
