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

public class PersonalProfileActivity extends AppCompatActivity {
    private Button btnCreateProfile;

    private EditText etProfileName, etProfileAge, etProfileCity;
    private RadioGroup rgProfileGender;
    private CheckBox cbHobbyMusic, cbHobbyTravel, cbHobbyReading, cbHobbyPhotography;

    private TextView tvProfileResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal_profile);

        etProfileName = findViewById(R.id.etProfileName);
        etProfileAge = findViewById(R.id.etProfileAge);
        etProfileCity = findViewById(R.id.etProfileCity);
        rgProfileGender = findViewById(R.id.rgProfileGender);
        cbHobbyMusic = findViewById(R.id.cbHobbyMusic);
        cbHobbyTravel = findViewById(R.id.cbHobbyTravel);
        cbHobbyReading = findViewById(R.id.cbHobbyReading);
        cbHobbyPhotography = findViewById(R.id.cbHobbyPhotography);
        btnCreateProfile = findViewById(R.id.btnCreateProfile);
        tvProfileResult = findViewById(R.id.tvProfileResult);


        btnCreateProfile.setOnClickListener(v -> {
            String name = etProfileName.getText().toString().trim();
            String age = etProfileAge.getText().toString().trim();
            String city = etProfileCity.getText().toString().trim();

            if (name.isEmpty() || age.isEmpty() || city.isEmpty()) {
                Toast.makeText(this, "Please enter Name, Age and City", Toast.LENGTH_SHORT).show();
                return;
            }

            int checkedGender = rgProfileGender.getCheckedRadioButtonId();
            if (checkedGender == -1) {
                Toast.makeText(this, "Please select Gender", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton rb = findViewById(checkedGender);
            String gender = rb.getText().toString();

            ArrayList<String> hobbies = new ArrayList<>();
            if (cbHobbyMusic.isChecked()) hobbies.add("Music");
            if (cbHobbyTravel.isChecked()) hobbies.add("Traveling");
            if (cbHobbyReading.isChecked()) hobbies.add("Reading");
            if (cbHobbyPhotography.isChecked()) hobbies.add("Photography");

            StringBuilder sb = new StringBuilder();
            sb.append("=== Personal Profile ===\n\n");
            sb.append("Name    : ").append(name).append("\n");
            sb.append("Age     : ").append(age).append(" years\n");
            sb.append("City    : ").append(city).append("\n");
            sb.append("Gender  : ").append(gender).append("\n");
            sb.append("Hobbies : ").append(hobbies.isEmpty() ? "None specified" : String.join(", ", hobbies));

            tvProfileResult.setText(sb.toString());
            tvProfileResult.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Profile Formatted & Displayed!", Toast.LENGTH_SHORT).show();
        });

    }
}

