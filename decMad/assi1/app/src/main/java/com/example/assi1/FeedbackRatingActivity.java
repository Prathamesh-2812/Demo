package com.example.assi1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class FeedbackRatingActivity extends AppCompatActivity {
    private Button btnSubmitFbRating;

    private EditText etFbUserName;
    private RadioGroup rgFbRating;
    private CheckBox cbServQuality, cbServSupport, cbServDelivery, cbServPricing;

    private TextView tvFbRatingResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback_rating);

        etFbUserName = findViewById(R.id.etFbUserName);
        rgFbRating = findViewById(R.id.rgFbRating);
        cbServQuality = findViewById(R.id.cbServQuality);
        cbServSupport = findViewById(R.id.cbServSupport);
        cbServDelivery = findViewById(R.id.cbServDelivery);
        cbServPricing = findViewById(R.id.cbServPricing);
        btnSubmitFbRating = findViewById(R.id.btnSubmitFbRating);
        tvFbRatingResult = findViewById(R.id.tvFbRatingResult);


        btnSubmitFbRating.setOnClickListener(v -> {
            String name = etFbUserName.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
                return;
            }

            int checkedRating = rgFbRating.getCheckedRadioButtonId();
            if (checkedRating == -1) {
                Toast.makeText(this, "Please select rating", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton rb = findViewById(checkedRating);
            String rating = rb.getText().toString();

            ArrayList<String> services = new ArrayList<>();
            if (cbServQuality.isChecked()) services.add("Product Quality");
            if (cbServSupport.isChecked()) services.add("Customer Support");
            if (cbServDelivery.isChecked()) services.add("On-time Delivery");
            if (cbServPricing.isChecked()) services.add("Value for Money");

            StringBuilder sb = new StringBuilder();
            sb.append("=== Feedback & Rating Received ===\n\n");
            sb.append("User Name          : ").append(name).append("\n");
            sb.append("Rating Given       : ").append(rating).append("\n");
            sb.append("Satisfied Services :\n");
            if (services.isEmpty()) {
                sb.append("â€¢ No specific service highlighted\n");
            } else {
                for (String s : services) {
                    sb.append("â€¢ ").append(s).append("\n");
                }
            }

            tvFbRatingResult.setText(sb.toString().trim());
            tvFbRatingResult.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Feedback Submitted!", Toast.LENGTH_SHORT).show();
        });

    }
}

