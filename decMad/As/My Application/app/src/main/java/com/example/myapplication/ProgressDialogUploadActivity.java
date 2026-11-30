package com.example.myapplication;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

@SuppressWarnings("deprecation")
public class ProgressDialogUploadActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("ProgressDialog Upload");
        setContentView(R.layout.activity_progress_dialog_upload);

        Button btnAction = findViewById(R.id.btnAction);
        TextView tvResult = findViewById(R.id.tvResult);

        btnAction.setOnClickListener(v -> {
            ProgressDialog pd = new ProgressDialog(this);
            pd.setTitle("Data Upload");
            pd.setMessage("Uploading data...");
            pd.setCancelable(false);
            pd.show();

            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                pd.dismiss();
                tvResult.setText("Data Uploaded Successfully!");
            }, 2500);
        });
    }
}
