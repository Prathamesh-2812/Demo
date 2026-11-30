package com.example.myapplication;

import android.os.Bundle;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class TextAlignmentMenuActivity extends AppCompatActivity {
    private TextView tvAlign;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Text Alignment Menu");
        setContentView(R.layout.activity_text_alignment_menu);
        tvAlign = findViewById(R.id.tvAlign);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_alignment, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.align_left) tvAlign.setGravity(Gravity.START);
        else if (id == R.id.align_center) tvAlign.setGravity(Gravity.CENTER_HORIZONTAL);
        else if (id == R.id.align_right) tvAlign.setGravity(Gravity.END);
        return true;
    }
}
