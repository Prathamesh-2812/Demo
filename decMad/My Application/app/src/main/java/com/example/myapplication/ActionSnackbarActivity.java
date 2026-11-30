package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;

public class ActionSnackbarActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Action Snackbar");
        setContentView(R.layout.activity_action_snackbar);

        View root = findViewById(R.id.rootLayout);
        Button btnAction = findViewById(R.id.btnAction);

        btnAction.setOnClickListener(v ->
                Snackbar.make(root, "Action Successful", Snackbar.LENGTH_SHORT).show()
        );
    }
}
