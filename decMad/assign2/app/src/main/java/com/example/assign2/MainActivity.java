package com.example.assign2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ListView lvQuestions;

    private final String[] practicalTitles = {
            "1. Student Profile Management App",
            "2. Dynamic Photo Gallery",
            "3. Online Login & Validation App",
            "4. Smart Light Controller",
            "5. Image Gallery with Selection",
            "6. Quiz Competition App",
            "7. Profile Follow System",
            "8. Background Theme Controller",
            "9. Internet Connection Simulator",
            "10. Undo Text Editing App",
            "11. Product Image Viewer",
            "12. Student Attendance Status App",
            "13. Music Player Interface Simulation",
            "14. Multiple Image Slideshow",
            "15. User Registration Validation App",
            "16. Like and Dislike Application",
            "17. WiFi & Bluetooth Control Simulator",
            "18. Image-Based Product Selection",
            "19. Online Examination Result App",
            "20. Interactive Profile Dashboard",
            "21. Flashlight Controller App",
            "22. Image Zoom Controller",
            "23. Audio Mute / Unmute Controller",
            "24. Form Input Validation App",
            "25. Rating & Feedback App",
            "26. ImageView ScaleType Switcher",
            "27. Airplane Mode Simulator",
            "28. Shopping Cart with Undo",
            "29. Password Visibility Switcher",
            "30. Bookmark & Favorite App",
            "31. Bluetooth Device Simulator",
            "32. Motivational Quotes & Images",
            "33. Image Alpha Controller",
            "34. Auto-Rotate Simulator",
            "35. Student Grade Evaluator",
            "36. Mobile Hotspot Simulator",
            "37. Dark & Light Theme Switcher",
            "38. Dice Roll Simulator",
            "39. Frame & Border Style Changer",
            "40. Customer Feedback Form"
    };

    private final Class<?>[] activityClasses = {
            StudentProfileActivity.class,
            PhotoGalleryActivity.class,
            OnlineLoginActivity.class,
            SmartLightActivity.class,
            ImageSelectionActivity.class,
            QuizCompetitionActivity.class,
            ProfileFollowActivity.class,
            ThemeControllerActivity.class,
            InternetSimulatorActivity.class,
            UndoTextActivity.class,
            ProductImageViewerActivity.class,
            StudentAttendanceActivity.class,
            MusicPlayerActivity.class,
            ImageSlideshowActivity.class,
            UserRegistrationActivity.class,
            LikeDislikeActivity.class,
            WifiBluetoothActivity.class,
            ProductSelectionActivity.class,
            OnlineExamResultActivity.class,
            ProfileDashboardActivity.class,
            FlashlightActivity.class,
            ImageZoomActivity.class,
            AudioMuteActivity.class,
            FormValidationActivity.class,
            RatingFeedbackActivity.class,
            ScaleTypeActivity.class,
            AirplaneModeActivity.class,
            ShoppingCartActivity.class,
            PasswordVisibilityActivity.class,
            BookmarkFavoriteActivity.class,
            BluetoothSimulatorActivity.class,
            MotivationalQuoteActivity.class,
            ImageAlphaActivity.class,
            AutoRotateSimulatorActivity.class,
            StudentGradeActivity.class,
            HotspotSimulatorActivity.class,
            DarkModeThemeActivity.class,
            DiceRollActivity.class,
            FrameStyleActivity.class,
            CustomerFeedbackActivity.class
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
                practicalTitles);

        lvQuestions.setAdapter(adapter);

        lvQuestions.setOnItemClickListener((parent, view, position, id) -> {
            if (position >= 0 && position < activityClasses.length) {
                Intent intent = new Intent(MainActivity.this, activityClasses[position]);
                startActivity(intent);
            }
        });
    }
}
