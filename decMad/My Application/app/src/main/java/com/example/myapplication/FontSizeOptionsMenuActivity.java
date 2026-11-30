package com.example.myapplication;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class FontSizeOptionsMenuActivity extends AppCompatActivity {
    private TextView tvSample;
    private float fontSize = 20f;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Font Size Menu");
        setContentView(R.layout.activity_font_size_options_menu);
        tvSample = findViewById(R.id.tvSample);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_font_inc_dec, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_inc) {
            fontSize += 4f;
            tvSample.setTextSize(fontSize);
            return true;
        } else if (id == R.id.menu_dec) {
            if (fontSize > 10f) fontSize -= 4f;
            tvSample.setTextSize(fontSize);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
