package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class ColorOptionsMenuActivity extends AppCompatActivity {
    private TextView tvSample;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Color Options Menu");
        setContentView(R.layout.activity_color_options_menu);
        tvSample = findViewById(R.id.tvSample);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_colors_rgb, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_red) {
            tvSample.setTextColor(Color.RED);
            return true;
        } else if (id == R.id.menu_green) {
            tvSample.setTextColor(Color.GREEN);
            return true;
        } else if (id == R.id.menu_blue) {
            tvSample.setTextColor(Color.BLUE);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
