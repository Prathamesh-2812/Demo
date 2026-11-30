package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // --- Basic UI Components ---
        /*startActivity(new Intent(this, HelloAndroidActivity.class));*/ // Hello Android
        // startActivity(new Intent(this, ChangeTextActivity.class)); // Change Text
        startActivity(new Intent(this, CounterAppActivity.class)); // Counter App
        // startActivity(new Intent(this, WelcomeMessageActivity.class)); // Welcome Message
        // startActivity(new Intent(this, SimpleCalculatorActivity.class)); // Simple Calculator
        // startActivity(new Intent(this, LoginFormActivity.class)); // Login Form
        // startActivity(new Intent(this, BackgroundColorActivity.class)); // Background Color
        // startActivity(new Intent(this, HobbiesSelectionActivity.class)); // Hobbies Selection
        // startActivity(new Intent(this, StudentRegistrationActivity.class)); // Student Registration
        // startActivity(new Intent(this, FeedbackFormActivity.class)); // Feedback Form
        // startActivity(new Intent(this, DisplayTwoNumbersActivity.class)); // Display Two Numbers
        // startActivity(new Intent(this, MaxOfTwoNumbersActivity.class)); // Maximum of Two Numbers
        // startActivity(new Intent(this, SquareOfNumberActivity.class)); // Square of a Number
        // startActivity(new Intent(this, AverageOfThreeNumbersActivity.class)); // Average of Three Numbers
        // startActivity(new Intent(this, EvenOrOddActivity.class)); // Even or Odd
        // startActivity(new Intent(this, DisplayGenderActivity.class)); // Display Gender
        // startActivity(new Intent(this, MultipleSubjectsActivity.class)); // Selected Subjects
        // startActivity(new Intent(this, ClearEditTextsActivity.class)); // Clear EditTexts
        // startActivity(new Intent(this, ResetCounterActivity.class)); // Reset Counter
        // startActivity(new Intent(this, UserDetailsActivity.class)); // User Details

        // --- ImageView, ToggleButton, Toast & Snackbar ---
        // startActivity(new Intent(this, DisplayImageActivity.class)); // Display Image
        // startActivity(new Intent(this, ChangeImageButtonActivity.class)); // Change Image
        // startActivity(new Intent(this, ImageSwitcherActivity.class)); // Image Switcher
        // startActivity(new Intent(this, WelcomeToastActivity.class)); // Welcome Toast
        // startActivity(new Intent(this, LoginToastActivity.class)); // Login Toast
        // startActivity(new Intent(this, ActionSnackbarActivity.class)); // Action Snackbar
        // startActivity(new Intent(this, SnackbarUndoActivity.class)); // Snackbar UNDO
        // startActivity(new Intent(this, ToggleBgColorActivity.class)); // Toggle Background Color
        // startActivity(new Intent(this, BulbToggleActivity.class)); // Bulb ON/OFF
        // startActivity(new Intent(this, WifiToggleSnackbarActivity.class)); // WiFi Toggle
        // startActivity(new Intent(this, ProfileFollowActivity.class)); // Profile App
        // startActivity(new Intent(this, QuizAppActivity.class)); // Quiz App
        // startActivity(new Intent(this, ThreeButtonsImageActivity.class)); // Three Buttons Image
        // startActivity(new Intent(this, ToggleOnToastActivity.class)); // Toggle ON Toast
        // startActivity(new Intent(this, ToggleSnackbarStatesActivity.class)); // Toggle Snackbar States
        // startActivity(new Intent(this, ToggleTextColorActivity.class)); // Toggle TextView Color
        // startActivity(new Intent(this, LoginSuccessToastActivity.class)); // Login Successful Toast
        // startActivity(new Intent(this, FollowedSnackbarActivity.class)); // Followed Snackbar
        // startActivity(new Intent(this, ImageVisibilityToggleActivity.class)); // Image Visibility Toggle
        // startActivity(new Intent(this, QuizFeedbackToastActivity.class)); // Quiz Feedback Toast

        // --- Android Menus ---
        // startActivity(new Intent(this, OptionsMenuActivity.class)); // Options Menu
        // startActivity(new Intent(this, FontSizeOptionsMenuActivity.class)); // Font Size Menu
        // startActivity(new Intent(this, ColorOptionsMenuActivity.class)); // Color Options Menu
        // startActivity(new Intent(this, ContextMenuTextViewActivity.class)); // Context Menu TextView
        // startActivity(new Intent(this, ContextMenuImageViewActivity.class)); // Context Menu ImageView
        // startActivity(new Intent(this, PopupMenuCutCopyPasteActivity.class)); // Popup Menu
        // startActivity(new Intent(this, PopupMenuTextColorActivity.class)); // Popup Color Menu
        // startActivity(new Intent(this, GalleryMenuActivity.class)); // Gallery App
        // startActivity(new Intent(this, NestedOptionsMenuActivity.class)); // Nested Options Menu
        // startActivity(new Intent(this, OptionsMenuToastActivity.class)); // Options Menu Toast
        // startActivity(new Intent(this, FontSizePresetMenuActivity.class)); // Font Size 10/20/30
        // startActivity(new Intent(this, TextAlignmentMenuActivity.class)); // Text Alignment Menu
        // startActivity(new Intent(this, SubmenuColorsActivity.class)); // Submenu Colors
        // startActivity(new Intent(this, ContextMenuCopyPasteShareActivity.class)); // Context Copy/Paste/Share
        // startActivity(new Intent(this, PopupRotateImageActivity.class)); // Rotate Image Popup
        // startActivity(new Intent(this, PopupIncreaseImageSizeActivity.class)); // Increase Image Size
        // startActivity(new Intent(this, PopupDecreaseImageSizeActivity.class)); // Decrease Image Size
        // startActivity(new Intent(this, OptionsMenuChangeImageActivity.class)); // Change Image Menu
        // startActivity(new Intent(this, PopupMenuToastActivity.class)); // Popup Menu Toast
        // startActivity(new Intent(this, AllMenusCombinedActivity.class)); // All 3 Menus

        // --- Android Dialog Boxes ---
        // startActivity(new Intent(this, AlertDialogActivity.class)); // AlertDialog OK/Cancel
        // startActivity(new Intent(this, ExitConfirmDialogActivity.class)); // Exit Confirmation
        // startActivity(new Intent(this, TimePickerDialogActivity.class)); // TimePickerDialog
        // startActivity(new Intent(this, DatePickerDialogActivity.class)); // DatePickerDialog
        // startActivity(new Intent(this, AppointmentDateTimeActivity.class)); // Appointment Date & Time
        // startActivity(new Intent(this, CustomLoginDialogActivity.class)); // Custom Login Dialog
        // startActivity(new Intent(this, CustomProfileDialogActivity.class)); // Profile AlertDialog
        // startActivity(new Intent(this, ProgressDialogUploadActivity.class)); // ProgressDialog Upload
        // startActivity(new Intent(this, LoadingProgressBarActivity.class)); // Loading Screen
        // startActivity(new Intent(this, AlertDialogOkToastActivity.class)); // AlertDialog OK Toast
        // startActivity(new Intent(this, AlertDialogCancelToastActivity.class)); // AlertDialog Cancel Toast
        // startActivity(new Intent(this, DateFormatDDMMYYYYActivity.class)); // Date DD/MM/YYYY
        // startActivity(new Intent(this, TimeFormatHHMMActivity.class)); // Time HH:MM
        // startActivity(new Intent(this, DateAndTimeTextViewActivity.class)); // Date & Time TextView
        // startActivity(new Intent(this, ValidateCustomLoginDialogActivity.class)); // Validate Custom Login
        // startActivity(new Intent(this, AlertDialogImageViewActivity.class)); // ImageView in AlertDialog
        // startActivity(new Intent(this, ProgressDialogCompleteActivity.class)); // Upload Complete Dialog
        // startActivity(new Intent(this, ProgressBarLoadingCompleteActivity.class)); // ProgressBar Loading Complete
        // startActivity(new Intent(this, ButtonOpensCustomDialogActivity.class)); // Open Custom Dialog
        // startActivity(new Intent(this, ConfirmActionDialogActivity.class)); // Confirmation Dialog

        finish();
    }
}
