package com.example.assign3;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;

public class FontCustomizationActivity extends AppCompatActivity {

    private TextView tvFontCustomText;
    private Button btnFontCustomPopup;
    private TextView tvFontCustomStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_font_customization);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Font Customization App");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        tvFontCustomText = findViewById(R.id.tvFontCustomText);
        btnFontCustomPopup = findViewById(R.id.btnFontCustomPopup);
        tvFontCustomStatus = findViewById(R.id.tvFontCustomStatus);

        btnFontCustomPopup.setOnClickListener(v -> showFontPopup());
    }

    private void showFontPopup() {
        PopupMenu popup = new PopupMenu(this, btnFontCustomPopup);
        popup.getMenuInflater().inflate(R.menu.menu_pract11, popup.getMenu());

        popup.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.pop_bold) {
                tvFontCustomText.setTypeface(null, Typeface.BOLD);
                tvFontCustomText.setPaintFlags(tvFontCustomText.getPaintFlags() & (~Paint.UNDERLINE_TEXT_FLAG));
                tvFontCustomStatus.setText("Current Style: Bold");
            } else if (id == R.id.pop_italic) {
                tvFontCustomText.setTypeface(null, Typeface.ITALIC);
                tvFontCustomText.setPaintFlags(tvFontCustomText.getPaintFlags() & (~Paint.UNDERLINE_TEXT_FLAG));
                tvFontCustomStatus.setText("Current Style: Italic");
            } else if (id == R.id.pop_underline) {
                tvFontCustomText.setPaintFlags(tvFontCustomText.getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG);
                tvFontCustomStatus.setText("Current Style: Underline");
            } else if (id == R.id.pop_normal) {
                tvFontCustomText.setTypeface(Typeface.DEFAULT, Typeface.NORMAL);
                tvFontCustomText.setPaintFlags(tvFontCustomText.getPaintFlags() & (~Paint.UNDERLINE_TEXT_FLAG));
                tvFontCustomStatus.setText("Current Style: Normal");
            }
            Toast.makeText(this, "Applied: " + item.getTitle(), Toast.LENGTH_SHORT).show();
            return true;
        });

        popup.show();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
