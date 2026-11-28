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

public class LibraryMembershipActivity extends AppCompatActivity {
    private Button btnLibSubmit;

    private EditText etLibMemberName, etLibStudentId;
    private RadioGroup rgLibPlan;
    private CheckBox cbBookFiction, cbBookScience, cbBookTech, cbBookHistory;

    private TextView tvLibResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_library_membership);

        etLibMemberName = findViewById(R.id.etLibMemberName);
        etLibStudentId = findViewById(R.id.etLibStudentId);
        rgLibPlan = findViewById(R.id.rgLibPlan);
        cbBookFiction = findViewById(R.id.cbBookFiction);
        cbBookScience = findViewById(R.id.cbBookScience);
        cbBookTech = findViewById(R.id.cbBookTech);
        cbBookHistory = findViewById(R.id.cbBookHistory);
        btnLibSubmit = findViewById(R.id.btnLibSubmit);
        tvLibResult = findViewById(R.id.tvLibResult);


        btnLibSubmit.setOnClickListener(v -> {
            String name = etLibMemberName.getText().toString().trim();
            String id = etLibStudentId.getText().toString().trim();

            if (name.isEmpty() || id.isEmpty()) {
                Toast.makeText(this, "Please enter Name and Student ID", Toast.LENGTH_SHORT).show();
                return;
            }

            int checkedPlan = rgLibPlan.getCheckedRadioButtonId();
            if (checkedPlan == -1) {
                Toast.makeText(this, "Please select Membership Type", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton rb = findViewById(checkedPlan);
            String plan = rb.getText().toString();

            ArrayList<String> books = new ArrayList<>();
            if (cbBookFiction.isChecked()) books.add("Fiction & Literature");
            if (cbBookScience.isChecked()) books.add("Science & Nature");
            if (cbBookTech.isChecked()) books.add("Technology & Engineering");
            if (cbBookHistory.isChecked()) books.add("History & Biography");

            StringBuilder sb = new StringBuilder();
            sb.append("=== Library Membership Issued ===\n\n");
            sb.append("Member Name     : ").append(name).append("\n");
            sb.append("Student ID      : ").append(id).append("\n");
            sb.append("Membership Plan : ").append(plan).append("\n");
            sb.append("Book Categories :\n");
            if (books.isEmpty()) {
                sb.append("â€¢ All General Categories\n");
            } else {
                for (String b : books) {
                    sb.append("â€¢ ").append(b).append("\n");
                }
            }

            tvLibResult.setText(sb.toString().trim());
            tvLibResult.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Membership Registered!", Toast.LENGTH_SHORT).show();
        });

    }
}

