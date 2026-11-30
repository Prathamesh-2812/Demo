package com.example.myapplication;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class ContextMenuImageViewActivity extends AppCompatActivity {
    private ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Context Menu ImageView");
        setContentView(R.layout.activity_context_menu_imageview);

        imageView = findViewById(R.id.imageView);
        registerForContextMenu(imageView);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Choose Image");
        getMenuInflater().inflate(R.menu.menu_images, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.img_1) imageView.setImageResource(R.drawable.img_sample_1);
        else if (id == R.id.img_2) imageView.setImageResource(R.drawable.img_sample_2);
        else if (id == R.id.img_3) imageView.setImageResource(R.drawable.img_sample_3);
        Toast.makeText(this, "Changed to " + item.getTitle(), Toast.LENGTH_SHORT).show();
        return true;
    }
}
