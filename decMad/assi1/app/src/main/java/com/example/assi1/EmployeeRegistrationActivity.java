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

public class EmployeeRegistrationActivity extends AppCompatActivity {
    private Button btnEmpSubmit;

    private EditText etEmpId, etEmpName, etEmpSalary;
    private RadioGroup rgEmpGender;
    private CheckBox cbSkillJava, cbSkillPython, cbSkillAndroid, cbSkillWeb;

    private TextView tvEmpResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employee_registration);

        etEmpId = findViewById(R.id.etEmpId);
        etEmpName = findViewById(R.id.etEmpName);
        etEmpSalary = findViewById(R.id.etEmpSalary);
        rgEmpGender = findViewById(R.id.rgEmpGender);
        cbSkillJava = findViewById(R.id.cbSkillJava);
        cbSkillPython = findViewById(R.id.cbSkillPython);
        cbSkillAndroid = findViewById(R.id.cbSkillAndroid);
        cbSkillWeb = findViewById(R.id.cbSkillWeb);
        btnEmpSubmit = findViewById(R.id.btnEmpSubmit);
        tvEmpResult = findViewById(R.id.tvEmpResult);


        btnEmpSubmit.setOnClickListener(v -> {
            String id = etEmpId.getText().toString().trim();
            String name = etEmpName.getText().toString().trim();
            String sal = etEmpSalary.getText().toString().trim();

            if (id.isEmpty() || name.isEmpty() || sal.isEmpty()) {
                Toast.makeText(this, "Please enter ID, Name and Salary", Toast.LENGTH_SHORT).show();
                return;
            }

            int checkedGender = rgEmpGender.getCheckedRadioButtonId();
            if (checkedGender == -1) {
                Toast.makeText(this, "Please select Gender", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton rb = findViewById(checkedGender);
            String gender = rb.getText().toString();

            ArrayList<String> skills = new ArrayList<>();
            if (cbSkillJava.isChecked()) skills.add("Java");
            if (cbSkillPython.isChecked()) skills.add("Python");
            if (cbSkillAndroid.isChecked()) skills.add("Android");
            if (cbSkillWeb.isChecked()) skills.add("Web Dev");

            StringBuilder sb = new StringBuilder();
            sb.append("=== Employee Registered ===\n\n");
            sb.append("Employee ID : ").append(id).append("\n");
            sb.append("Name        : ").append(name).append("\n");
            sb.append("Salary      : â‚¹").append(sal).append("\n");
            sb.append("Gender      : ").append(gender).append("\n");
            sb.append("Skills      : ").append(skills.isEmpty() ? "None" : String.join(", ", skills));

            tvEmpResult.setText(sb.toString());
            tvEmpResult.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Employee Registered!", Toast.LENGTH_SHORT).show();
        });

    }
}

