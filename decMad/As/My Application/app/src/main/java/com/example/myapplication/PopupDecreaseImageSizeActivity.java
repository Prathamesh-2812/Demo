package com.example.myapplication;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupMenu;
import androidx.appcompat.app.AppCompatActivity;

public class PopupDecreaseImageSizeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Decrease Image Size");
        setContentView(R.layout.activity_popup_decrease_image_size);

        ImageView imageView = findViewById(R.id.imageView);
        Button btnSize = findViewById(R.id.btnSize);

        btnSize.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(this, btnSize);
            popup.getMenu().add(0, 1, 0, "Decrease -40px");
            popup.getMenu().add(0, 2, 1, "Decrease -80px");
            popup.setOnMenuItemClickListener(item -> {
                ViewGroup.LayoutParams params = imageView.getLayoutParams();
                int delta = item.getItemId() == 1 ? 40 : 80;
                params.width = Math.max(80, params.width - delta);
                params.height = Math.max(80, params.height - delta);
                imageView.setLayoutParams(params);
                return true;
            });
            popup.show();
        });
    }
}
