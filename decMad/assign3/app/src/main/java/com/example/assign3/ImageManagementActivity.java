package com.example.assign3;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ImageManagementActivity extends AppCompatActivity {

    private ImageView ivManaged;
    private TextView tvImageState;
    private float rotationAngle = 0f;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_management);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Image Management App");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        ivManaged = findViewById(R.id.ivManaged);
        tvImageState = findViewById(R.id.tvImageState);
        Button btnReset = findViewById(R.id.btnResetImage);

        // Register ImageView for Context Menu
        registerForContextMenu(ivManaged);

        btnReset.setOnClickListener(v -> {
            ivManaged.setVisibility(View.VISIBLE);
            rotationAngle = 0f;
            ivManaged.setRotation(rotationAngle);
            tvImageState.setText("Status: Image active (Rotation: 0°)");
            Toast.makeText(this, "Image restored", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Image Management Options");
        getMenuInflater().inflate(R.menu.menu_pract4, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.ctx_img_share) {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_SUBJECT, "Sharing Mountain Image");
            share.putExtra(Intent.EXTRA_TEXT, "Check out this image from Android Image Management app!");
            startActivity(Intent.createChooser(share, "Share Image via"));
            tvImageState.setText("Status: Share dialog opened");
            return true;
        } else if (id == R.id.ctx_img_delete) {
            ivManaged.setVisibility(View.INVISIBLE);
            tvImageState.setText("Status: Image deleted (Click Restore)");
            Toast.makeText(this, "Image Deleted", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.ctx_img_rotate) {
            rotationAngle = (rotationAngle + 90f) % 360f;
            ivManaged.setRotation(rotationAngle);
            tvImageState.setText("Status: Image Rotated (Angle: " + (int) rotationAngle + "°)");
            Toast.makeText(this, "Rotated by 90°", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.ctx_img_details) {
            new AlertDialog.Builder(this)
                    .setTitle("Image Details")
                    .setMessage("Name: Mountain View\nFormat: Vector Drawable\nDimensions: 200dp × 200dp\nStatus: Rendered")
                    .setPositiveButton("OK", null)
                    .show();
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
