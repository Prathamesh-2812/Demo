package com.example.myapplication;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class OptionsMenuChangeImageActivity extends AppCompatActivity {
    private ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Change Image Menu");
        setContentView(R.layout.activity_options_menu_change_image);
        imageView = findViewById(R.id.imageView);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_images, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.img_1) imageView.setImageResource(R.drawable.img_sample_1);
        else if (id == R.id.img_2) imageView.setImageResource(R.drawable.img_sample_2);
        else if (id == R.id.img_3) imageView.setImageResource(R.drawable.img_sample_3);
        return true;
    }
}
