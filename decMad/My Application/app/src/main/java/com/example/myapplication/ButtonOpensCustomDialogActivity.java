package com.example.myapplication;

import android.app.Dialog;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class ButtonOpensCustomDialogActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Open Custom Dialog");
        setContentView(R.layout.activity_button_opens_custom_dialog);

        Button btnAction = findViewById(R.id.btnAction);
        btnAction.setOnClickListener(v -> {
            Dialog dialog = new Dialog(this);
            dialog.setContentView(R.layout.dialog_simple_custom);
            Button btnClose = dialog.findViewById(R.id.btnCloseDialog);
            btnClose.setOnClickListener(cv -> dialog.dismiss());
            dialog.show();
        });
    }
}
