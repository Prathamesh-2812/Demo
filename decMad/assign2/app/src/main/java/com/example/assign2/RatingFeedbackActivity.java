package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class RatingFeedbackActivity extends AppCompatActivity {

    private RadioGroup rgRating;
    private Button btnSubmitRating;
    private View rootLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rating_feedback);

        rootLayout = findViewById(R.id.rootLayout);
        rgRating = findViewById(R.id.rgRating);
        btnSubmitRating = findViewById(R.id.btnSubmitRating);

        btnSubmitRating.setOnClickListener(v -> {
            int selectedId = rgRating.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "Please select a rating option!", Toast.LENGTH_SHORT).show();
            } else {
                RadioButton selectedRadio = findViewById(selectedId);
                String ratingText = selectedRadio.getText().toString();

                Toast.makeText(this, "Selected: " + ratingText, Toast.LENGTH_SHORT).show();

                Snackbar.make(rootLayout, "Thank you! Rating recorded: " + ratingText, Snackbar.LENGTH_LONG)
                        .setAction("CLEAR", view -> rgRating.clearCheck())
                        .show();
            }
        });
    }
}
