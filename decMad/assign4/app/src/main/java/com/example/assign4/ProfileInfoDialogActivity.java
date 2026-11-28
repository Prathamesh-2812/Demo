package com.example.assign4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Practical 5: Profile Information Dialog
 * Creates an AlertDialog containing ImageView, TextView and Button to display user profile information.
 */
public class ProfileInfoDialogActivity extends AppCompatActivity {

    private Button btnOpenProfileDialog;
    private TextView tvProfileStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_info_dialog);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Profile Information Dialog");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        btnOpenProfileDialog = findViewById(R.id.btnOpenProfileDialog);
        tvProfileStatus = findViewById(R.id.tvProfileStatus);

        btnOpenProfileDialog.setOnClickListener(v -> showProfileAlertDialog());
    }

    private void showProfileAlertDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_profile_info, null);
        builder.setView(dialogView);

        ImageView ivProfile = dialogView.findViewById(R.id.ivDialogProfileImage);
        TextView tvName = dialogView.findViewById(R.id.tvDialogStudentName);
        TextView tvRoll = dialogView.findViewById(R.id.tvDialogRollNo);
        TextView tvDept = dialogView.findViewById(R.id.tvDialogDepartment);
        TextView tvEmail = dialogView.findViewById(R.id.tvDialogEmail);
        Button btnClose = dialogView.findViewById(R.id.btnDialogCloseProfile);

        ivProfile.setImageResource(R.drawable.ic_user_avatar);
        tvName.setText("Prathamesh Bhosale");
        tvRoll.setText("Roll No: TY-AIML-42");
        tvDept.setText("Department: Computer Engineering");
        tvEmail.setText("Email: prathamesh.bhosale@college.edu");

        AlertDialog dialog = builder.create();

        btnClose.setOnClickListener(v -> {
            dialog.dismiss();
            tvProfileStatus.setText("Profile information dialog was viewed and closed.");
            Toast.makeText(ProfileInfoDialogActivity.this, "Profile Dialog Closed", Toast.LENGTH_SHORT).show();
        });

        dialog.show();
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
