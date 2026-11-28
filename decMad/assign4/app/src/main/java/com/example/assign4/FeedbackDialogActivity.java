package com.example.assign4;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Practical 11: Feedback Custom Dialog
 * Creates a Custom Dialog with Name, Rating and Feedback fields.
 * Displays submitted feedback in the main Activity.
 */
public class FeedbackDialogActivity extends AppCompatActivity {

    private Button btnOpenFeedbackDialog;
    private TextView tvSubmittedFeedback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback_dialog);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Feedback Custom Dialog");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        btnOpenFeedbackDialog = findViewById(R.id.btnOpenFeedbackDialog);
        tvSubmittedFeedback = findViewById(R.id.tvSubmittedFeedback);

        btnOpenFeedbackDialog.setOnClickListener(v -> showCustomFeedbackDialog());
    }

    private void showCustomFeedbackDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_feedback);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.getWindow().setLayout(
                    (int) (getResources().getDisplayMetrics().widthPixels * 0.92),
                    android.view.ViewGroup.LayoutParams.WRAP_CONTENT
            );
        }

        EditText etFeedbackName = dialog.findViewById(R.id.etFeedbackName);
        RatingBar rbRating = dialog.findViewById(R.id.rbDialogRating);
        EditText etFeedbackComments = dialog.findViewById(R.id.etFeedbackComments);
        Button btnFeedbackCancel = dialog.findViewById(R.id.btnFeedbackCancel);
        Button btnFeedbackSubmit = dialog.findViewById(R.id.btnFeedbackSubmit);

        btnFeedbackCancel.setOnClickListener(v -> dialog.dismiss());

        btnFeedbackSubmit.setOnClickListener(v -> {
            String name = etFeedbackName.getText().toString().trim();
            float rating = rbRating.getRating();
            String comments = etFeedbackComments.getText().toString().trim();

            if (name.isEmpty()) {
                etFeedbackName.setError("Enter your name");
                return;
            }
            if (comments.isEmpty()) {
                etFeedbackComments.setError("Please write some feedback comments");
                return;
            }

            String timestamp = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(new Date());

            String feedbackReport = "FEEDBACK RECEIVED\n" +
                    "------------------------------------\n" +
                    "Student / User: " + name + "\n" +
                    "Rating Given: " + rating + " / 5.0 Stars\n" +
                    "Comments: \"" + comments + "\"\n" +
                    "Submitted On: " + timestamp + "\n" +
                    "Status: Sent to Course Coordinator";

            tvSubmittedFeedback.setText(feedbackReport);
            dialog.dismiss();
            Toast.makeText(FeedbackDialogActivity.this, "Thank you for your feedback!", Toast.LENGTH_SHORT).show();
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
