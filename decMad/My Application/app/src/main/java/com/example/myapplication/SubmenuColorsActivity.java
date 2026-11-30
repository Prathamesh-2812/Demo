package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class SubmenuColorsActivity extends AppCompatActivity {
    private TextView tvColor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Submenu Colors");
        setContentView(R.layout.activity_submenu_colors);
        tvColor = findViewById(R.id.tvColor);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_submenu_colors, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.sub_red) tvColor.setTextColor(Color.RED);
        else if (id == R.id.sub_green) tvColor.setTextColor(Color.GREEN);
        else if (id == R.id.sub_blue) tvColor.setTextColor(Color.BLUE);
        return super.onOptionsItemSelected(item);
    }
}
