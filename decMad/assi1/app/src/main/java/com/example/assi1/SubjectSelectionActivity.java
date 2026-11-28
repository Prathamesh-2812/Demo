package com.example.assi1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class SubjectSelectionActivity extends AppCompatActivity {
    private Button btnDisplaySubjects;

    private CheckBox cbSubMaths, cbSubPhysics, cbSubDataStruct, cbSubOS, cbSubCompNetworks;

    private TextView tvSubjectsResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subject_selection);

        cbSubMaths = findViewById(R.id.cbSubMaths);
        cbSubPhysics = findViewById(R.id.cbSubPhysics);
        cbSubDataStruct = findViewById(R.id.cbSubDataStruct);
        cbSubOS = findViewById(R.id.cbSubOS);
        cbSubCompNetworks = findViewById(R.id.cbSubCompNetworks);
        btnDisplaySubjects = findViewById(R.id.btnDisplaySubjects);
        tvSubjectsResult = findViewById(R.id.tvSubjectsResult);


        btnDisplaySubjects.setOnClickListener(v -> {
            ArrayList<String> selected = new ArrayList<>();
            if (cbSubMaths.isChecked()) selected.add("Applied Mathematics");
            if (cbSubPhysics.isChecked()) selected.add("Engineering Physics");
            if (cbSubDataStruct.isChecked()) selected.add("Data Structures & Algorithms");
            if (cbSubOS.isChecked()) selected.add("Operating Systems");
            if (cbSubCompNetworks.isChecked()) selected.add("Computer Networks");

            if (selected.isEmpty()) {
                Toast.makeText(this, "Please select at least one subject", Toast.LENGTH_SHORT).show();
                tvSubjectsResult.setText("Selected Subjects: None");
            } else {
                StringBuilder sb = new StringBuilder("Selected Subjects (" + selected.size() + "):\n");
                for (String subject : selected) {
                    sb.append("â€¢ ").append(subject).append("\n");
                }
                tvSubjectsResult.setText(sb.toString().trim());
            }
        });

    }
}

