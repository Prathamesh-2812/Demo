package com.example.assign4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ListView lvQuestions;

    private final String[] practicalTitles = {
            "1. Student Exit Confirmation",
            "2. Appointment Booking System",
            "3. Event Registration Dialog",
            "4. Custom Login System",
            "5. Profile Information Dialog",
            "6. Online File Upload Simulation",
            "7. Student Data Loading Screen",
            "8. Hotel Room Booking Dialog",
            "9. Date and Time Scheduler",
            "10. Delete Confirmation Dialog",
            "11. Feedback Custom Dialog",
            "12. Registration Confirmation Dialog",
            "13. Multiple Date Selection Interface",
            "14. Alarm Time Selection App",
            "15. Custom Product Details Dialog",
            "16. Download Progress Simulation",
            "17. Exam Schedule Application",
            "18. Payment Confirmation Dialog",
            "19. Image Preview Dialog",
            "20. Complete Registration and Confirmation System"
    };

    private final Class<?>[] activityClasses = {
            StudentExitActivity.class,
            AppointmentBookingActivity.class,
            EventRegistrationActivity.class,
            CustomLoginActivity.class,
            ProfileInfoDialogActivity.class,
            FileUploadSimulationActivity.class,
            StudentDataLoadingActivity.class,
            HotelBookingActivity.class,
            DateTimeSchedulerActivity.class,
            DeleteConfirmationActivity.class,
            FeedbackDialogActivity.class,
            RegistrationConfirmationActivity.class,
            MultipleDateSelectionActivity.class,
            AlarmTimeSelectionActivity.class,
            ProductDetailsDialogActivity.class,
            DownloadProgressActivity.class,
            ExamScheduleActivity.class,
            PaymentConfirmationActivity.class,
            ImagePreviewDialogActivity.class,
            CompleteRegistrationActivity.class
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("MAD Assignment 4 - Dialog Boxes");
        }

        lvQuestions = findViewById(R.id.lvQuestions);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                R.layout.list_item_question,
                R.id.tvQuestionItem,
                practicalTitles
        );

        lvQuestions.setAdapter(adapter);

        lvQuestions.setOnItemClickListener((parent, view, position, id) -> {
            if (position >= 0 && position < activityClasses.length) {
                Intent intent = new Intent(MainActivity.this, activityClasses[position]);
                startActivity(intent);
            }
        });
    }
}
