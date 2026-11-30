package com.example.myapplication;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupMenu;
import androidx.appcompat.app.AppCompatActivity;

public class PopupIncreaseImageSizeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Increase Image Size");
        setContentView(R.layout.activity_popup_increase_image_size);

        ImageView imageView = findViewById(R.id.imageView);
        Button btnSize = findViewById(R.id.btnSize);

        btnSize.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(this, btnSize);
            popup.getMenu().add(0, 1, 0, "Increase +50px");
            popup.getMenu().add(0, 2, 1, "Increase +100px");
            popup.setOnMenuItemClickListener(item -> {
                ViewGroup.LayoutParams params = imageView.getLayoutParams();
                int delta = item.getItemId() == 1 ? 50 : 100;
                params.width += delta;
                params.height += delta;
                imageView.setLayoutParams(params);
                return true;
            });
            popup.show();
        });
    }
}
