package com.example.assign4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Practical 19: Image Preview Dialog
 * Creates an application where clicking an image opens a Custom AlertDialog
 * displaying a larger image and image details.
 */
public class ImagePreviewDialogActivity extends AppCompatActivity {

    private LinearLayout cardThumbNature, cardThumbCity, cardThumbTech, cardThumbMountain;
    private TextView tvPreviewLog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_preview_dialog);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Image Preview Dialog");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        cardThumbNature = findViewById(R.id.cardThumbNature);
        cardThumbCity = findViewById(R.id.cardThumbCity);
        cardThumbTech = findViewById(R.id.cardThumbTech);
        cardThumbMountain = findViewById(R.id.cardThumbMountain);
        tvPreviewLog = findViewById(R.id.tvPreviewLog);

        cardThumbNature.setOnClickListener(v -> showImagePreviewDialog(
                R.drawable.ic_nature,
                "Nature Landscape Wallpaper",
                "Resolution: 3840 x 2160 (4K UHD)\nFile Size: 3.4 MB | Format: PNG\nCategory: Wildlife & Forest Nature\nLicense: Royalty Free Commercial"
        ));

        cardThumbCity.setOnClickListener(v -> showImagePreviewDialog(
                R.drawable.ic_city,
                "Metropolitan City Skyline",
                "Resolution: 2560 x 1440 (2K QHD)\nFile Size: 2.9 MB | Format: PNG\nCategory: Architecture & Urban\nLicense: Creative Commons"
        ));

        cardThumbTech.setOnClickListener(v -> showImagePreviewDialog(
                R.drawable.ic_tech,
                "Microchip & Technology Circuit",
                "Resolution: 1920 x 1080 (Full HD)\nFile Size: 1.8 MB | Format: PNG\nCategory: Computing & Electronics\nLicense: Educational Open Source"
        ));

        cardThumbMountain.setOnClickListener(v -> showImagePreviewDialog(
                R.drawable.ic_mountain,
                "Snowy Mountain Mountain Peak",
                "Resolution: 4096 x 2160 (Cinema 4K)\nFile Size: 4.1 MB | Format: PNG\nCategory: Adventure & Mountains\nLicense: MSBTE Android Lab Asset"
        ));
    }

    private void showImagePreviewDialog(int imageResId, String title, String details) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_image_preview, null);
        builder.setView(dialogView);

        TextView tvTitle = dialogView.findViewById(R.id.tvPreviewTitle);
        ImageView ivLarge = dialogView.findViewById(R.id.ivPreviewLarge);
        TextView tvDetails = dialogView.findViewById(R.id.tvPreviewDetails);
        Button btnDismiss = dialogView.findViewById(R.id.btnDismissPreview);

        tvTitle.setText(title);
        ivLarge.setImageResource(imageResId);
        tvDetails.setText(details);

        AlertDialog dialog = builder.create();

        btnDismiss.setOnClickListener(v -> {
            dialog.dismiss();
            tvPreviewLog.setText("Last previewed: " + title + " (Closed). Click any other thumbnail to preview.");
            Toast.makeText(ImagePreviewDialogActivity.this, "Closed Preview", Toast.LENGTH_SHORT).show();
        });

        dialog.show();

        tvPreviewLog.setText("Currently previewing: " + title + " in enlarged Custom AlertDialog.");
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
