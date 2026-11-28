package com.example.assi1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class FeedbackActivity extends AppCompatActivity {
    private Button btnSubmitFeedback;

    private EditText etFeedbackName;
    private RatingBar ratingBar;
    private TextView tvRatingLabel, tvFeedbackResult;
    private CheckBox cbInterestApp, cbInterestWeb, cbInterestAI, cbInterestCyber;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback);

        etFeedbackName = findViewById(R.id.etFeedbackName);
        ratingBar = findViewById(R.id.ratingBar);
        tvRatingLabel = findViewById(R.id.tvRatingLabel);
        cbInterestApp = findViewById(R.id.cbInterestApp);
        cbInterestWeb = findViewById(R.id.cbInterestWeb);
        cbInterestAI = findViewById(R.id.cbInterestAI);
        cbInterestCyber = findViewById(R.id.cbInterestCyber);
        btnSubmitFeedback = findViewById(R.id.btnSubmitFeedback);
        tvFeedbackResult = findViewById(R.id.tvFeedbackResult);


        ratingBar.setOnRatingBarChangeListener((bar, rating, fromUser) ->
                tvRatingLabel.setText("Rating: " + (int) rating + " / 5 Stars")
        );

        btnSubmitFeedback.setOnClickListener(v -> {
            String name = etFeedbackName.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
                return;
            }

            int rating = (int) ratingBar.getRating();
            ArrayList<String> interests = new ArrayList<>();
            if (cbInterestApp.isChecked()) interests.add("App Development");
            if (cbInterestWeb.isChecked()) interests.add("Web Development");
            if (cbInterestAI.isChecked()) interests.add("AI / ML");
            if (cbInterestCyber.isChecked()) interests.add("Cyber Security");

            StringBuilder summary = new StringBuilder();
            summary.append("Feedback Submitted!\n\n");
            summary.append("Name: ").append(name).append("\n");
            summary.append("Rating: ").append(rating).append(" / 5 Stars\n");
            summary.append("Interest Areas: ").append(interests.isEmpty() ? "None selected" : String.join(", ", interests));

            tvFeedbackResult.setText(summary.toString());
            tvFeedbackResult.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Thank you for your feedback!", Toast.LENGTH_SHORT).show();
        });

    }
}

