package com.example.assign2;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ImageZoomActivity extends AppCompatActivity {

    private ImageView ivZoomTarget;
    private TextView tvZoomLevel;
    private Button btnZoomIn, btnZoomOut;

    private int currentSizeDp = 150;
    private final int minSizeDp = 80;
    private final int maxSizeDp = 260;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_zoom);

        ivZoomTarget = findViewById(R.id.ivZoomTarget);
        tvZoomLevel = findViewById(R.id.tvZoomLevel);
        btnZoomIn = findViewById(R.id.btnZoomIn);
        btnZoomOut = findViewById(R.id.btnZoomOut);

        updateImageSize();

        btnZoomIn.setOnClickListener(v -> {
            if (currentSizeDp < maxSizeDp) {
                currentSizeDp += 30;
                updateImageSize();
                Toast.makeText(this, "Zoomed In: " + getPercentage() + "%", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Maximum Zoom Reached!", Toast.LENGTH_SHORT).show();
            }
        });

        btnZoomOut.setOnClickListener(v -> {
            if (currentSizeDp > minSizeDp) {
                currentSizeDp -= 30;
                updateImageSize();
                Toast.makeText(this, "Zoomed Out: " + getPercentage() + "%", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Minimum Zoom Reached!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateImageSize() {
        float density = getResources().getDisplayMetrics().density;
        int px = (int) (currentSizeDp * density);
        ViewGroup.LayoutParams params = ivZoomTarget.getLayoutParams();
        params.width = px;
        params.height = px;
        ivZoomTarget.setLayoutParams(params);
        tvZoomLevel.setText("Zoom Level: " + getPercentage() + "% (" + currentSizeDp + "dp)");
    }

    private int getPercentage() {
        return (int) ((currentSizeDp / 150.0f) * 100);
    }
}
