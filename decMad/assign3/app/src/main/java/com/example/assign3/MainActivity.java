package com.example.assign3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ListView lvQuestions;

    private final String[] practicalTitles = {
            "1. Student Information App",
            "2. Advanced Text Formatting App",
            "3. Text Editing Application",
            "4. Image Management Application",
            "5. Popup Menu Based Calculator",
            "6. Dynamic Theme Selection App",
            "7. Advanced Gallery Application",
            "8. Text Alignment and Size Controller",
            "9. College Information Menu App",
            "10. Image Sharing Interface",
            "11. Font Customization Application",
            "12. Color and Background Controller",
            "13. Student Result Menu Application",
            "14. Photo Editing Menu Application",
            "15. Multi-Level Settings Application",
            "16. Document Management Menu",
            "17. Dynamic Profile Customization",
            "18. Food Category Menu Application",
            "19. Interactive Image Gallery",
            "20. Complete Text Formatting System"
    };

    private final Class<?>[] activityClasses = {
            StudentInformationActivity.class,
            AdvancedTextFormattingActivity.class,
            TextEditingActivity.class,
            ImageManagementActivity.class,
            PopupMenuCalculatorActivity.class,
            DynamicThemeSelectionActivity.class,
            AdvancedGalleryActivity.class,
            TextAlignmentSizeActivity.class,
            CollegeInformationActivity.class,
            ImageSharingActivity.class,
            FontCustomizationActivity.class,
            ColorBackgroundControllerActivity.class,
            StudentResultMenuActivity.class,
            PhotoEditingMenuActivity.class,
            MultiLevelSettingsActivity.class,
            DocumentManagementActivity.class,
            DynamicProfileCustomizationActivity.class,
            FoodCategoryMenuActivity.class,
            InteractiveImageGalleryActivity.class,
            CompleteTextFormattingActivity.class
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
