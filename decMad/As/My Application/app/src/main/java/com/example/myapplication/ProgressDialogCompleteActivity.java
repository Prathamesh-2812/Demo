package com.example.myapplication;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

@SuppressWarnings("deprecation")
public class ProgressDialogCompleteActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Upload Complete Dialog");
        setContentView(R.layout.activity_progress_dialog_complete);

        Button btnAction = findViewById(R.id.btnAction);
        TextView tvResult = findViewById(R.id.tvResult);

        btnAction.setOnClickListener(v -> {
            ProgressDialog pd = new ProgressDialog(this);
            pd.setMessage("Uploading Data...");
            pd.setCancelable(false);
            pd.show();

            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                pd.dismiss();
                tvResult.setText("Upload Complete!");
            }, 2500);
        });
    }
}
