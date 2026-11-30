package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class FeedbackFormActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Feedback Form");
        setContentView(R.layout.activity_feedback_form);

        EditText etName = findViewById(R.id.etName);
        RatingBar ratingBar = findViewById(R.id.ratingBar);
        CheckBox cbUI = findViewById(R.id.cbUI);
        CheckBox cbBackend = findViewById(R.id.cbBackend);
        CheckBox cbAI = findViewById(R.id.cbAI);
        Button btnSubmit = findViewById(R.id.btnSubmit);
        TextView tvFeedback = findViewById(R.id.tvFeedback);

        btnSubmit.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            float rating = ratingBar.getRating();
            StringBuilder areas = new StringBuilder();
            if (cbUI.isChecked()) areas.append("UI/UX ");
            if (cbBackend.isChecked()) areas.append("Backend ");
            if (cbAI.isChecked()) areas.append("AI/ML ");

            tvFeedback.setText("Thank you, " + name + "\nRating: " + rating + " stars\nInterests: " + areas);
        });
    }
}
