package com.example.assignment_4;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button btnShowDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize Show Dialog button
        btnShowDialog = findViewById(R.id.btnShowDialog);
        btnShowDialog.setOnClickListener(v -> showCustomAlertDialog());
    }

    /**
     * Method to display the Custom AlertDialog using AlertDialog.Builder,
     * LayoutInflater, ImageView, and TextView.
     */
    private void showCustomAlertDialog() {
        // Step 1: Use LayoutInflater to inflate the custom dialog layout
        LayoutInflater inflater = LayoutInflater.from(this);
        View dialogView = inflater.inflate(R.layout.dialog_custom, null);

        // Step 2: Access ImageView and TextView components from the inflated view
        ImageView ivProfilePicture = dialogView.findViewById(R.id.ivProfilePicture);
        TextView tvProfileName = dialogView.findViewById(R.id.tvProfileName);
        TextView tvWelcomeMessage = dialogView.findViewById(R.id.tvWelcomeMessage);
        Button btnCloseDialog = dialogView.findViewById(R.id.btnCloseDialog);

        // Configure profile image and text values
        ivProfilePicture.setImageResource(R.drawable.ic_profile_picture);
        tvProfileName.setText(R.string.dialog_profile_name);
        tvWelcomeMessage.setText(R.string.dialog_welcome_message);

        // Step 3: Build the AlertDialog using AlertDialog.Builder
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);
        builder.setCancelable(true);

        // Create the AlertDialog object
        AlertDialog alertDialog = builder.create();

        // Make the window background transparent so custom rounded corners render cleanly
        if (alertDialog.getWindow() != null) {
            alertDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }

        // Step 4: Handle close button click to dismiss the dialog
        btnCloseDialog.setOnClickListener(v -> {
            alertDialog.dismiss();
            Toast.makeText(MainActivity.this, "Dialog dismissed", Toast.LENGTH_SHORT).show();
        });

        // Step 5: Show the dialog
        alertDialog.show();
    }
}
