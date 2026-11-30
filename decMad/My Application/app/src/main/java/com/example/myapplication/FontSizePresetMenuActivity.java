package com.example.myapplication;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class FontSizePresetMenuActivity extends AppCompatActivity {
    private TextView tvSample;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Font Size 10/20/30");
        setContentView(R.layout.activity_font_size_preset_menu);
        tvSample = findViewById(R.id.tvSample);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_font_10_20_30, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.size_10) tvSample.setTextSize(10f);
        else if (id == R.id.size_20) tvSample.setTextSize(20f);
        else if (id == R.id.size_30) tvSample.setTextSize(30f);
        return true;
    }
}
