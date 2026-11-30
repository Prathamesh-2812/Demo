package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PopupMenuCutCopyPasteActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Popup Menu");
        setContentView(R.layout.activity_popup_menu_cut_copy_paste);

        Button btnPopup = findViewById(R.id.btnPopup);
        btnPopup.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(this, btnPopup);
            popup.getMenuInflater().inflate(R.menu.menu_cut_copy_paste, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> {
                Toast.makeText(this, item.getTitle() + " clicked", Toast.LENGTH_SHORT).show();
                return true;
            });
            popup.show();
        });
    }
}
