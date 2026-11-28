package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class UndoTextActivity extends AppCompatActivity {

    private TextView tvEditableText;
    private EditText etNewText;
    private Button btnChangeText, btnQuickSample;
    private View rootLayout;

    private String previousText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_undo_text);

        rootLayout = findViewById(R.id.rootLayout);
        tvEditableText = findViewById(R.id.tvEditableText);
        etNewText = findViewById(R.id.etNewText);
        btnChangeText = findViewById(R.id.btnChangeText);
        btnQuickSample = findViewById(R.id.btnQuickSample);

        btnChangeText.setOnClickListener(v -> {
            String newText = etNewText.getText().toString().trim();
            if (newText.isEmpty()) {
                Toast.makeText(this, "Please enter some text to update!", Toast.LENGTH_SHORT).show();
                return;
            }

            previousText = tvEditableText.getText().toString();
            tvEditableText.setText(newText);
            etNewText.setText("");

            Snackbar.make(rootLayout, "Text updated successfully!", Snackbar.LENGTH_LONG)
                    .setAction("UNDO", undoView -> {
                        tvEditableText.setText(previousText);
                        Toast.makeText(this, "Action Undone: Previous text restored!", Toast.LENGTH_SHORT).show();
                    })
                    .show();
        });

        btnQuickSample.setOnClickListener(v -> {
            previousText = tvEditableText.getText().toString();
            tvEditableText.setText("Code is like humor. When you have to explain it, it’s bad.");

            Snackbar.make(rootLayout, "Sample quote applied!", Snackbar.LENGTH_LONG)
                    .setAction("UNDO", undoView -> {
                        tvEditableText.setText(previousText);
                        Toast.makeText(this, "Restored previous text", Toast.LENGTH_SHORT).show();
                    })
                    .show();
        });
    }
}
