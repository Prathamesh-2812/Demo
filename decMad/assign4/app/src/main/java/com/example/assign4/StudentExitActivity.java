package com.example.assign4;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Practical 1: Student Exit Confirmation
 * Creates an application that displays an AlertDialog before exiting.
 * Provides OK and Cancel options and displays a Toast message when Cancel is selected.
 */
public class StudentExitActivity extends AppCompatActivity {

    private Button btnExitApp;
    private TextView tvExitStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_exit);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Student Exit Confirmation");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        btnExitApp = findViewById(R.id.btnExitApp);
        tvExitStatus = findViewById(R.id.tvExitStatus);

        btnExitApp.setOnClickListener(v -> showExitConfirmationDialog());
    }

    private void showExitConfirmationDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Exit Application");
        builder.setMessage("Are you sure you want to exit the examination portal?");
        builder.setIcon(android.R.drawable.ic_dialog_alert);

        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(StudentExitActivity.this, "Exiting application...", Toast.LENGTH_SHORT).show();
                finish();
            }
        });

        builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                tvExitStatus.setText("Exit was cancelled by the student. Session continues.");
                Toast.makeText(StudentExitActivity.this, "Exit Cancelled by user", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setCancelable(false);
        builder.show();
    }

    @Override
    public void onBackPressed() {
        showExitConfirmationDialog();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            showExitConfirmationDialog();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
