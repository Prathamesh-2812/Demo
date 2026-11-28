package com.example.assign3;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DynamicProfileCustomizationActivity extends AppCompatActivity {

    private TextView tvProfileName;
    private TextView tvProfileBio;
    private TextView tvProfileFormatStatus;

    private int clr = Color.parseColor("#424242");
    private String clrName = "Charcoal";
    private float bioSize = 15f;
    private int bioAlign = Gravity.CENTER;
    private String alignName = "Center";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dynamic_profile_customization);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Dynamic Profile");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        tvProfileName = findViewById(R.id.tvProfileName);
        tvProfileBio = findViewById(R.id.tvProfileBio);
        tvProfileFormatStatus = findViewById(R.id.tvProfileFormatStatus);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_pract17, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.prof_color_dark) {
            clr = Color.parseColor("#212121");
            clrName = "Dark Charcoal";
        } else if (id == R.id.prof_color_indigo) {
            clr = Color.parseColor("#3F51B5");
            clrName = "Indigo";
        } else if (id == R.id.prof_color_crimson) {
            clr = Color.parseColor("#C2185B");
            clrName = "Crimson";
        } else if (id == R.id.prof_color_green) {
            clr = Color.parseColor("#2E7D32");
            clrName = "Forest Green";
        } else if (id == R.id.prof_size_small) {
            bioSize = 13f;
        } else if (id == R.id.prof_size_normal) {
            bioSize = 16f;
        } else if (id == R.id.prof_size_large) {
            bioSize = 20f;
        } else if (id == R.id.prof_align_left) {
            bioAlign = Gravity.START;
            alignName = "Left";
        } else if (id == R.id.prof_align_center) {
            bioAlign = Gravity.CENTER;
            alignName = "Center";
        } else if (id == R.id.prof_align_right) {
            bioAlign = Gravity.END;
            alignName = "Right";
        } else {
            return super.onOptionsItemSelected(item);
        }

        tvProfileBio.setTextColor(clr);
        tvProfileBio.setTextSize(bioSize);
        tvProfileBio.setGravity(bioAlign);
        tvProfileFormatStatus.setText("Color: " + clrName + " | Size: " + (int) bioSize + "sp | Alignment: " + alignName);
        Toast.makeText(this, "Applied: " + item.getTitle(), Toast.LENGTH_SHORT).show();
        return true;
    }
}
