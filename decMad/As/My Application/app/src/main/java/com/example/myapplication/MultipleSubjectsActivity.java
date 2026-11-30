package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MultipleSubjectsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Selected Subjects");
        setContentView(R.layout.activity_multiple_subjects);

        CheckBox cbMath = findViewById(R.id.cbMath);
        CheckBox cbScience = findViewById(R.id.cbScience);
        CheckBox cbAndroid = findViewById(R.id.cbAndroid);
        CheckBox cbPython = findViewById(R.id.cbPython);
        Button btnShow = findViewById(R.id.btnShow);
        TextView tvSubjects = findViewById(R.id.tvSubjects);

        btnShow.setOnClickListener(v -> {
            StringBuilder sb = new StringBuilder("Selected Subjects:\n");
            if (cbMath.isChecked()) sb.append("- Math\n");
            if (cbScience.isChecked()) sb.append("- Science\n");
            if (cbAndroid.isChecked()) sb.append("- Android\n");
            if (cbPython.isChecked()) sb.append("- Python\n");
            tvSubjects.setText(sb.toString());
        });
    }
}
