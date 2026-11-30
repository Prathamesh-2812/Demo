package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;

public class SnackbarUndoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Snackbar UNDO");
        setContentView(R.layout.activity_snackbar_undo);

        View root = findViewById(R.id.rootLayout);
        TextView tvText = findViewById(R.id.tvText);
        Button btnChange = findViewById(R.id.btnChange);

        btnChange.setOnClickListener(v -> {
            String previous = tvText.getText().toString();
            tvText.setText("New Updated Text!");
            Snackbar.make(root, "Text Updated", Snackbar.LENGTH_LONG)
                    .setAction("UNDO", view -> tvText.setText(previous))
                    .show();
        });
    }
}
