package com.example.assign4;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Practical 10: Delete Confirmation Dialog
 * Creates an application that displays an AlertDialog before deleting a record.
 * Performs the action only after OK is selected.
 */
public class DeleteConfirmationActivity extends AppCompatActivity {

    private TextView tvRecordInfo, tvDeleteLog;
    private Button btnDeleteRecord, btnRestoreRecord;

    private boolean isRecordDeleted = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_confirmation);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Delete Confirmation Dialog");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        tvRecordInfo = findViewById(R.id.tvRecordInfo);
        tvDeleteLog = findViewById(R.id.tvDeleteLog);
        btnDeleteRecord = findViewById(R.id.btnDeleteRecord);
        btnRestoreRecord = findViewById(R.id.btnRestoreRecord);

        btnDeleteRecord.setOnClickListener(v -> showDeleteAlertDialog());

        btnRestoreRecord.setOnClickListener(v -> {
            isRecordDeleted = false;
            tvRecordInfo.setText("Student ID: STU-105\nName: Snehal Patil\nDepartment: Information Technology\nAdmission Year: 2024\nCurrent Status: Active Enrolled");
            tvDeleteLog.setText("Record restored. Ready for new operations.");
            btnDeleteRecord.setVisibility(View.VISIBLE);
            btnRestoreRecord.setVisibility(View.GONE);
            Toast.makeText(this, "Record restored successfully", Toast.LENGTH_SHORT).show();
        });
    }

    private void showDeleteAlertDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Delete Record Confirmation");
        builder.setMessage("Are you sure you want to permanently delete student record 'Snehal Patil (STU-105)'?\n\nThis action cannot be undone.");
        builder.setIcon(android.R.drawable.ic_dialog_alert);

        // Perform action ONLY after OK is selected
        builder.setPositiveButton("OK (Delete)", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                // Perform deletion action here
                isRecordDeleted = true;
                tvRecordInfo.setText("[RECORD DELETED]\nStudent STU-105 has been removed from the database.");
                tvDeleteLog.setText("Record deletion executed at " + System.currentTimeMillis() + ".\nAction was authorized via AlertDialog OK button.");
                btnDeleteRecord.setVisibility(View.GONE);
                btnRestoreRecord.setVisibility(View.VISIBLE);

                Toast.makeText(DeleteConfirmationActivity.this, "Record deleted successfully!", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                // Cancel deletion
                dialog.dismiss();
                tvDeleteLog.setText("Deletion cancelled by user. No database changes were made.");
                Toast.makeText(DeleteConfirmationActivity.this, "Deletion Cancelled", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setCancelable(false);
        builder.show();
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
