package com.example.assign4;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Practical 16: Download Progress Simulation
 * Creates an application using ProgressBar to simulate file downloading
 * and display "Download Completed" after completion.
 */
public class DownloadProgressActivity extends AppCompatActivity {

    private ProgressBar pbFileDownload;
    private TextView tvDownloadStatusText, tvDownloadPercent, tvDownloadResult;
    private Button btnStartDownload, btnResetDownload;

    private int downloadProgress = 0;
    private boolean isDownloading = false;
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_download_progress);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Download Progress Simulation");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        pbFileDownload = findViewById(R.id.pbFileDownload);
        tvDownloadStatusText = findViewById(R.id.tvDownloadStatusText);
        tvDownloadPercent = findViewById(R.id.tvDownloadPercent);
        tvDownloadResult = findViewById(R.id.tvDownloadResult);
        btnStartDownload = findViewById(R.id.btnStartDownload);
        btnResetDownload = findViewById(R.id.btnResetDownload);

        btnStartDownload.setOnClickListener(v -> {
            if (!isDownloading) {
                startDownloadSimulation();
            }
        });

        btnResetDownload.setOnClickListener(v -> {
            isDownloading = false;
            downloadProgress = 0;
            pbFileDownload.setProgress(0);
            tvDownloadPercent.setText("0%");
            tvDownloadStatusText.setText("Status: Ready to download");
            tvDownloadResult.setText("Download simulation reset. Click 'Start Download' to begin.");
            btnStartDownload.setEnabled(true);
            Toast.makeText(this, "Simulation Reset", Toast.LENGTH_SHORT).show();
        });
    }

    private void startDownloadSimulation() {
        isDownloading = true;
        btnStartDownload.setEnabled(false);
        downloadProgress = 0;
        pbFileDownload.setProgress(0);
        tvDownloadResult.setText("Downloading MAD_Practical_Manual_2026.pdf in progress...");

        new Thread(() -> {
            while (downloadProgress < 100 && isDownloading) {
                downloadProgress += 4;
                try {
                    Thread.sleep(120);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                handler.post(() -> {
                    if (isDownloading) {
                        pbFileDownload.setProgress(downloadProgress);
                        tvDownloadPercent.setText(downloadProgress + "%");
                        float downloadedMB = (downloadProgress * 48.5f) / 100.0f;
                        tvDownloadStatusText.setText(String.format("Downloading: %.1f / 48.5 MB", downloadedMB));
                    }
                });
            }

            handler.post(() -> {
                if (downloadProgress >= 100) {
                    isDownloading = false;
                    btnStartDownload.setEnabled(true);
                    tvDownloadPercent.setText("100%");
                    tvDownloadStatusText.setText("Status: Finished");

                    // Requirement: display "Download Completed" after completion
                    String completionText = "DOWNLOAD COMPLETED!\n" +
                            "------------------------------------\n" +
                            "File Saved: MAD_Practical_Manual_2026.pdf\n" +
                            "Storage Location: /storage/emulated/0/Download/\n" +
                            "File Integrity Check: SHA-256 Verified (OK)\n" +
                            "Status: Ready to Open";

                    tvDownloadResult.setText(completionText);
                    Toast.makeText(DownloadProgressActivity.this, "Download Completed", Toast.LENGTH_LONG).show();
                }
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
