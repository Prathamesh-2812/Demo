package com.example.assign4;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Practical 6: Online File Upload Simulation
 * Creates an application that displays ProgressDialog while uploading data.
 * After completion, dismisses the dialog and displays a success Toast.
 */
public class FileUploadSimulationActivity extends AppCompatActivity {

    private Spinner spFileUpload;
    private Button btnStartUpload;
    private TextView tvUploadStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_file_upload_simulation);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("File Upload Simulation");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        spFileUpload = findViewById(R.id.spFileUpload);
        btnStartUpload = findViewById(R.id.btnStartUpload);
        tvUploadStatus = findViewById(R.id.tvUploadStatus);

        String[] files = {
                "MAD_Unit4_Assignment.pdf (4.2 MB)",
                "Student_Database_Export.sql (18.6 MB)",
                "College_Project_Report.docx (12.1 MB)",
                "Certificate_Scan_2026.png (2.8 MB)"
        };
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, files);
        spFileUpload.setAdapter(adapter);

        btnStartUpload.setOnClickListener(v -> startUploadSimulation());
    }

    private void startUploadSimulation() {
        String selectedFile = spFileUpload.getSelectedItem().toString();

        // Create ProgressDialog as per practical question requirement
        ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setTitle("Uploading File");
        progressDialog.setMessage("Uploading " + selectedFile + " to cloud server...\nPlease wait.");
        progressDialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        progressDialog.setCancelable(false);
        progressDialog.show();

        // Simulate network upload using background thread & Handler
        Handler handler = new Handler(Looper.getMainLooper());
        new Thread(() -> {
            try {
                // Simulate 2.5 seconds upload time
                Thread.sleep(2500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            handler.post(() -> {
                // Dismiss the dialog
                if (progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }

                // Display success Toast
                Toast.makeText(FileUploadSimulationActivity.this, "File uploaded successfully!", Toast.LENGTH_LONG).show();

                // Update main Activity TextView
                String status = "UPLOAD COMPLETED SUCCESSFULLY!\n" +
                        "------------------------------------\n" +
                        "File: " + selectedFile + "\n" +
                        "Server: College Examination Cloud\n" +
                        "Status: Stored with 256-bit encryption\n" +
                        "Timestamp: Just now";
                tvUploadStatus.setText(status);
            });
        }).start();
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
