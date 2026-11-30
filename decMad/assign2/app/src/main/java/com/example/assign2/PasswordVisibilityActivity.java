package com.example.assign2;

import android.os.Bundle;
import android.text.InputType;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

public class PasswordVisibilityActivity extends AppCompatActivity {

    private EditText etTogglePassword;
    private ToggleButton tbPasswordVisibility;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_password_visibility);

        etTogglePassword = findViewById(R.id.etTogglePassword);
        tbPasswordVisibility = findViewById(R.id.tbPasswordVisibility);

        tbPasswordVisibility.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                // Show password
                etTogglePassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                Toast.makeText(this, "Password is now VISIBLE 👁️", Toast.LENGTH_SHORT).show();
            } else {
                // Hide password
                etTogglePassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                Toast.makeText(this, "Password is now HIDDEN 🔒", Toast.LENGTH_SHORT).show();
            }
            // Move cursor to end
            etTogglePassword.setSelection(etTogglePassword.getText().length());
        });
    }
}
