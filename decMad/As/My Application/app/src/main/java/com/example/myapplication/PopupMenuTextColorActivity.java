package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PopupMenuTextColorActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Popup Color Menu");
        setContentView(R.layout.activity_popup_menu_text_color);

        TextView tvColor = findViewById(R.id.tvColor);
        Button btnColor = findViewById(R.id.btnColor);

        btnColor.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(this, btnColor);
            popup.getMenuInflater().inflate(R.menu.menu_colors_rgb, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.menu_red) tvColor.setTextColor(Color.RED);
                else if (id == R.id.menu_green) tvColor.setTextColor(Color.GREEN);
                else if (id == R.id.menu_blue) tvColor.setTextColor(Color.BLUE);
                return true;
            });
            popup.show();
        });
    }
}
