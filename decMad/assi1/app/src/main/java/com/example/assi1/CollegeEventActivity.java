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

public class CollegeEventActivity extends AppCompatActivity {
    private Button btnEventRegister;

    private EditText etEventStudentName, etEventCollege;
    private RadioGroup rgEventGender;
    private CheckBox cbEventCoding, cbEventQuiz, cbEventGaming, cbEventPresentation;

    private TextView tvEventResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_college_event);

        etEventStudentName = findViewById(R.id.etEventStudentName);
        etEventCollege = findViewById(R.id.etEventCollege);
        rgEventGender = findViewById(R.id.rgEventGender);
        cbEventCoding = findViewById(R.id.cbEventCoding);
        cbEventQuiz = findViewById(R.id.cbEventQuiz);
        cbEventGaming = findViewById(R.id.cbEventGaming);
        cbEventPresentation = findViewById(R.id.cbEventPresentation);
        btnEventRegister = findViewById(R.id.btnEventRegister);
        tvEventResult = findViewById(R.id.tvEventResult);


        btnEventRegister.setOnClickListener(v -> {
            String name = etEventStudentName.getText().toString().trim();
            String college = etEventCollege.getText().toString().trim();

            if (name.isEmpty() || college.isEmpty()) {
                Toast.makeText(this, "Please enter Name and College", Toast.LENGTH_SHORT).show();
                return;
            }

            int checkedGender = rgEventGender.getCheckedRadioButtonId();
            if (checkedGender == -1) {
                Toast.makeText(this, "Please select Gender", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton rb = findViewById(checkedGender);
            String gender = rb.getText().toString();

            ArrayList<String> events = new ArrayList<>();
            if (cbEventCoding.isChecked()) events.add("Code Debugging");
            if (cbEventQuiz.isChecked()) events.add("Tech Quiz");
            if (cbEventGaming.isChecked()) events.add("LAN Gaming");
            if (cbEventPresentation.isChecked()) events.add("Paper Presentation");

            if (events.isEmpty()) {
                Toast.makeText(this, "Please select at least one event category", Toast.LENGTH_SHORT).show();
                return;
            }

            StringBuilder sb = new StringBuilder();
            sb.append("=== Event Registration Summary ===\n\n");
            sb.append("Participant Name : ").append(name).append("\n");
            sb.append("College Name     : ").append(college).append("\n");
            sb.append("Gender           : ").append(gender).append("\n");
            sb.append("Registered Events:\n");
            for (String ev : events) {
                sb.append("â€¢ ").append(ev).append("\n");
            }

            tvEventResult.setText(sb.toString());
            tvEventResult.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Registered for Event!", Toast.LENGTH_SHORT).show();
        });

    }
}

