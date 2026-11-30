package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class NestedOptionsMenuActivity extends AppCompatActivity {
    private TextView tvTarget;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Nested Options Menu");
        setContentView(R.layout.activity_nested_options_menu);
        tvTarget = findViewById(R.id.tvTarget);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_nested_all, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.col_red) tvTarget.setTextColor(Color.RED);
        else if (id == R.id.col_green) tvTarget.setTextColor(Color.GREEN);
        else if (id == R.id.col_blue) tvTarget.setTextColor(Color.BLUE);
        else if (id == R.id.align_left) tvTarget.setGravity(Gravity.START);
        else if (id == R.id.align_center) tvTarget.setGravity(Gravity.CENTER_HORIZONTAL);
        else if (id == R.id.align_right) tvTarget.setGravity(Gravity.END);
        else if (id == R.id.size_14) tvTarget.setTextSize(14f);
        else if (id == R.id.size_22) tvTarget.setTextSize(22f);
        else if (id == R.id.size_30) tvTarget.setTextSize(30f);
        return super.onOptionsItemSelected(item);
    }
}
