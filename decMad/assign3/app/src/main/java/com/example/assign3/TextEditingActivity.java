package com.example.assign3;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class TextEditingActivity extends AppCompatActivity {

    private TextView tvEditableText;
    private TextView tvActionToastDisplay;
    private ClipboardManager clipboard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_text_editing);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Text Editing (Context Menu)");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        tvEditableText = findViewById(R.id.tvEditableText);
        tvActionToastDisplay = findViewById(R.id.tvActionToastDisplay);
        clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);

        // Register TextView for Context Menu
        registerForContextMenu(tvEditableText);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Text Actions");
        getMenuInflater().inflate(R.menu.menu_pract3, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        String actionName = item.getTitle().toString();

        if (id == R.id.ctx_copy) {
            ClipData clip = ClipData.newPlainText("Copied", tvEditableText.getText().toString());
            clipboard.setPrimaryClip(clip);
            showToastAndStatus("Copy selected: Text copied to clipboard");
            return true;
        } else if (id == R.id.ctx_paste) {
            if (clipboard.hasPrimaryClip() && clipboard.getPrimaryClip() != null) {
                CharSequence text = clipboard.getPrimaryClip().getItemAt(0).getText();
                tvEditableText.setText(text);
                showToastAndStatus("Paste selected: Text pasted from clipboard");
            } else {
                showToastAndStatus("Paste selected: Clipboard empty");
            }
            return true;
        } else if (id == R.id.ctx_cut) {
            ClipData clip = ClipData.newPlainText("Cut", tvEditableText.getText().toString());
            clipboard.setPrimaryClip(clip);
            tvEditableText.setText("");
            showToastAndStatus("Cut selected: Text cut to clipboard");
            return true;
        } else if (id == R.id.ctx_select_all) {
            showToastAndStatus("Select All selected");
            return true;
        }
        return super.onContextItemSelected(item);
    }

    private void showToastAndStatus(String message) {
        tvActionToastDisplay.setText("Selected Action: " + message);
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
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
