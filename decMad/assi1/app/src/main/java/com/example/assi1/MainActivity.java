package com.example.assi1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ListView lvQuestions;

    private final String[] practicalTitles = {
            // Part 1: Basic UI Components (1 - 20)
            "Hello Android",
            "Change Text on Click",
            "Counter App",
            "Welcome Message",
            "Simple Calculator",
            "Login Form",
            "Background Color",
            "Hobbies Selection",
            "Student Registration",
            "Feedback Form",
            "Display Two Numbers",
            "Maximum of Two Numbers",
            "Square of Number",
            "Average of Three Numbers",
            "Even or Odd Checker",
            "Gender Selection",
            "Subject Selection",
            "Clear All Fields",
            "Reset Counter",
            "Display User Details",

            // Part 2: Applications & Form Handlers (21 - 40)
            "Student Admission",
            "Employee Registration",
            "Electricity Bill",
            "Student Result",
            "Online Shopping",
            "Bank Registration",
            "Restaurant Order",
            "Movie Ticket Booking",
            "College Event Registration",
            "Employee Salary",
            "Library Membership",
            "Travel Booking",
            "Exam Eligibility",
            "Simple Interest",
            "Student Grade",
            "Feedback & Rating",
            "Mobile Recharge",
            "Course Selection",
            "Personal Profile",
            "Hotel Room Booking"
    };

    private final Class<?>[] activityClasses = {
            // Part 1
            HelloAndroidActivity.class,
            ChangeTextActivity.class,
            CounterActivity.class,
            WelcomeActivity.class,
            CalculatorActivity.class,
            LoginActivity.class,
            BackgroundColorActivity.class,
            HobbiesActivity.class,
            StudentRegistrationActivity.class,
            FeedbackActivity.class,
            DisplayTwoNumbersActivity.class,
            MaxNumberActivity.class,
            SquareNumberActivity.class,
            AverageActivity.class,
            EvenOddActivity.class,
            GenderSelectionActivity.class,
            SubjectSelectionActivity.class,
            ClearFieldsActivity.class,
            ResetCounterActivity.class,
            UserDetailsActivity.class,

            // Part 2
            StudentAdmissionActivity.class,
            EmployeeRegistrationActivity.class,
            ElectricityBillActivity.class,
            StudentResultActivity.class,
            OnlineShoppingActivity.class,
            BankRegistrationActivity.class,
            RestaurantOrderActivity.class,
            MovieBookingActivity.class,
            CollegeEventActivity.class,
            SalaryCalculatorActivity.class,
            LibraryMembershipActivity.class,
            TravelBookingActivity.class,
            ExamEligibilityActivity.class,
            SimpleInterestActivity.class,
            StudentGradeActivity.class,
            FeedbackRatingActivity.class,
            MobileRechargeActivity.class,
            CourseSelectionActivity.class,
            PersonalProfileActivity.class,
            HotelBookingActivity.class
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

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
