# Android Lab Practice (80 Programs)

All 80 programs are implemented as separate, simple, self-contained Activities and XML layouts.

## How to Run Any Specific Program

1. Open `app/src/main/java/com/example/myapplication/MainActivity.java`.
2. By default, **only `HelloAndroidActivity`** is uncommented and runs when the app starts.
3. To run a different program:
   - Add `//` in front of the currently active `startActivity(...)` line.
   - Remove `//` from the program you want to run (for example, `GalleryMenuActivity`).
   - Click **Run** in Android Studio.

## Assignment 1 – Basic UI Components

| # | Description | Activity Class | Layout XML (`res/layout/`) |
|---|---|---|---|
| 1 | Display "Hello Android" using TextView | `HelloAndroidActivity.java` | `activity_hello_android.xml` |
| 2 | Change TextView text when a Button is clicked | `ChangeTextActivity.java` | `activity_change_text.xml` |
| 3 | Counter App that increments value on Button click | `CounterAppActivity.java` | `activity_counter_app.xml` |
| 4 | Accept user's name and display Welcome message | `WelcomeMessageActivity.java` | `activity_welcome_message.xml` |
| 5 | Simple Calculator (+, -, *, /) | `SimpleCalculatorActivity.java` | `activity_simple_calculator.xml` |
| 6 | Login Form using Username and Password EditTexts | `LoginFormActivity.java` | `activity_login_form.xml` |
| 7 | Change background color using RadioButtons (Red, Green, Blue) | `BackgroundColorActivity.java` | `activity_background_color.xml` |
| 8 | Hobbies Selection using CheckBoxes | `HobbiesSelectionActivity.java` | `activity_hobbies_selection.xml` |
| 9 | Student Registration Form (Name, Roll No., Gender, Subjects) | `StudentRegistrationActivity.java` | `activity_student_registration.xml` |
| 10 | Feedback Form (Name, Rating, Interest Areas) | `FeedbackFormActivity.java` | `activity_feedback_form.xml` |
| 11 | Display two numbers entered by user | `DisplayTwoNumbersActivity.java` | `activity_display_two_numbers.xml` |
| 12 | Find maximum of two numbers | `MaxOfTwoNumbersActivity.java` | `activity_max_of_two_numbers.xml` |
| 13 | Calculate square of a number | `SquareOfNumberActivity.java` | `activity_square_of_number.xml` |
| 14 | Calculate average of three numbers | `AverageOfThreeNumbersActivity.java` | `activity_average_of_three_numbers.xml` |
| 15 | Check whether a number is even or odd | `EvenOrOddActivity.java` | `activity_even_or_odd.xml` |
| 16 | Display selected gender using RadioButtons | `DisplayGenderActivity.java` | `activity_display_gender.xml` |
| 17 | Display multiple selected subjects using CheckBoxes | `MultipleSubjectsActivity.java` | `activity_multiple_subjects.xml` |
| 18 | Clear all EditText fields using Clear Button | `ClearEditTextsActivity.java` | `activity_clear_edit_texts.xml` |
| 19 | Reset Counter value to zero | `ResetCounterActivity.java` | `activity_reset_counter.xml` |
| 20 | Display all entered user details in TextView | `UserDetailsActivity.java` | `activity_user_details.xml` |

## Assignment 2 – ImageView, ToggleButton, Toast & Snackbar

| # | Description | Activity Class | Layout XML (`res/layout/`) |
|---|---|---|---|
| 1 | Display an image using ImageView | `DisplayImageActivity.java` | `activity_display_image.xml` |
| 2 | Change an image on Button click | `ChangeImageButtonActivity.java` | `activity_change_image_button.xml` |
| 3 | Image Switcher using Next and Previous buttons | `ImageSwitcherActivity.java` | `activity_image_switcher.xml` |
| 4 | Display "Welcome to Android!" using Toast | `WelcomeToastActivity.java` | `activity_welcome_toast.xml` |
| 5 | Login app with Toast for empty and filled fields | `LoginToastActivity.java` | `activity_login_toast.xml` |
| 6 | Display "Action Successful" using Snackbar | `ActionSnackbarActivity.java` | `activity_action_snackbar.xml` |
| 7 | Change TextView text and restore using Snackbar UNDO | `SnackbarUndoActivity.java` | `activity_snackbar_undo.xml` |
| 8 | Change background color using ToggleButton (ON=Green, OFF=Red) | `ToggleBgColorActivity.java` | `activity_toggle_bg_color.xml` |
| 9 | Display Bulb ON/OFF images using ToggleButton | `BulbToggleActivity.java` | `activity_bulb_toggle.xml` |
| 10 | Simulate WiFi ON/OFF using ToggleButton and Snackbar | `WifiToggleSnackbarActivity.java` | `activity_wifi_toggle_snackbar.xml` |
| 11 | Profile App with Picture, Name and Follow ToggleButton | `ProfileFollowActivity.java` | `activity_profile_follow.xml` |
| 12 | Quiz App using RadioButtons, Toast and Snackbar | `QuizAppActivity.java` | `activity_quiz_app.xml` |
| 13 | Display different images using three Buttons | `ThreeButtonsImageActivity.java` | `activity_three_buttons_image.xml` |
| 14 | Show Toast message when ToggleButton is ON | `ToggleOnToastActivity.java` | `activity_toggle_on_toast.xml` |
| 15 | Display different Snackbar messages for ON and OFF | `ToggleSnackbarStatesActivity.java` | `activity_toggle_snackbar_states.xml` |
| 16 | Change TextView color using ToggleButton | `ToggleTextColorActivity.java` | `activity_toggle_text_color.xml` |
| 17 | Show "Login Successful" Toast after entering username/password | `LoginSuccessToastActivity.java` | `activity_login_success_toast.xml` |
| 18 | Display "Followed" and "Unfollowed" using Snackbar | `FollowedSnackbarActivity.java` | `activity_followed_snackbar.xml` |
| 19 | Change ImageView visibility using ToggleButton | `ImageVisibilityToggleActivity.java` | `activity_image_visibility_toggle.xml` |
| 20 | Display selected Quiz answer feedback using Toast | `QuizFeedbackToastActivity.java` | `activity_quiz_feedback_toast.xml` |

## Assignment 3 – Android Menus

| # | Description | Activity Class | Layout XML (`res/layout/`) |
|---|---|---|---|
| 1 | Options Menu containing Home, About and Exit | `OptionsMenuActivity.java` | `activity_options_menu.xml` |
| 2 | Increase and decrease TextView font size using Options Menu | `FontSizeOptionsMenuActivity.java` | `activity_font_size_options_menu.xml` |
| 3 | Change TextView color using Options Menu | `ColorOptionsMenuActivity.java` | `activity_color_options_menu.xml` |
| 4 | Context Menu on long pressing TextView | `ContextMenuTextViewActivity.java` | `activity_context_menu_textview.xml` |
| 5 | Context Menu on long pressing ImageView | `ContextMenuImageViewActivity.java` | `activity_context_menu_imageview.xml` |
| 6 | Popup Menu on Button click (Cut, Copy, Paste) | `PopupMenuCutCopyPasteActivity.java` | `activity_popup_menu_cut_copy_paste.xml` |
| 7 | Change TextView color using Popup Menu | `PopupMenuTextColorActivity.java` | `activity_popup_menu_text_color.xml` |
| 8 | Gallery App using Options Menu and Popup Menu | `GalleryMenuActivity.java` | `activity_gallery_menu.xml` |
| 9 | Nested Options Menu for Color, Alignment and Size | `NestedOptionsMenuActivity.java` | `activity_nested_options_menu.xml` |
| 10 | Display Toast when Home, About, Exit selected | `OptionsMenuToastActivity.java` | `activity_options_menu_toast.xml` |
| 11 | Change TextView font size to 10, 20 and 30 | `FontSizePresetMenuActivity.java` | `activity_font_size_preset_menu.xml` |
| 12 | Change TextView alignment to Left, Center and Right | `TextAlignmentMenuActivity.java` | `activity_text_alignment_menu.xml` |
| 13 | Display Red, Green and Blue colors using Submenus | `SubmenuColorsActivity.java` | `activity_submenu_colors.xml` |
| 14 | Copy, Paste and Share options using Context Menu | `ContextMenuCopyPasteShareActivity.java` | `activity_context_copy_paste_share.xml` |
| 15 | Rotate an image using Popup Menu | `PopupRotateImageActivity.java` | `activity_popup_rotate_image.xml` |
| 16 | Increase image size using Popup Menu | `PopupIncreaseImageSizeActivity.java` | `activity_popup_increase_image_size.xml` |
| 17 | Decrease image size using Popup Menu | `PopupDecreaseImageSizeActivity.java` | `activity_popup_decrease_image_size.xml` |
| 18 | Change ImageView image using Options Menu | `OptionsMenuChangeImageActivity.java` | `activity_options_menu_change_image.xml` |
| 19 | Popup Menu options to display selected item using Toast | `PopupMenuToastActivity.java` | `activity_popup_menu_toast.xml` |
| 20 | Combining Options Menu, Context Menu and Popup Menu | `AllMenusCombinedActivity.java` | `activity_all_menus_combined.xml` |

## Assignment 4 – Android Dialog Boxes

| # | Description | Activity Class | Layout XML (`res/layout/`) |
|---|---|---|---|
| 1 | AlertDialog with OK and Cancel buttons | `AlertDialogActivity.java` | `activity_alert_dialog.xml` |
| 2 | Exit confirmation AlertDialog | `ExitConfirmDialogActivity.java` | `activity_exit_confirm_dialog.xml` |
| 3 | Display selected time using TimePickerDialog | `TimePickerDialogActivity.java` | `activity_time_picker_dialog.xml` |
| 4 | Display selected date using DatePickerDialog | `DatePickerDialogActivity.java` | `activity_date_picker_dialog.xml` |
| 5 | Set Appointment Date and Time using Pickers | `AppointmentDateTimeActivity.java` | `activity_appointment_date_time.xml` |
| 6 | Custom Login Dialog using Username and Password | `CustomLoginDialogActivity.java` | `activity_custom_login_dialog.xml` |
| 7 | Custom AlertDialog with Profile Picture and Welcome Message | `CustomProfileDialogActivity.java` | `activity_custom_profile_dialog.xml` |
| 8 | Simulate Data Upload using ProgressDialog | `ProgressDialogUploadActivity.java` | `activity_progress_dialog_upload.xml` |
| 9 | Display Loading Screen using ProgressBar | `LoadingProgressBarActivity.java` | `activity_loading_progress_bar.xml` |
| 10 | Display Toast message after clicking OK in AlertDialog | `AlertDialogOkToastActivity.java` | `activity_alert_dialog_ok_toast.xml` |
| 11 | Display Toast message after clicking Cancel in AlertDialog | `AlertDialogCancelToastActivity.java` | `activity_alert_dialog_cancel_toast.xml` |
| 12 | Display selected date in DD/MM/YYYY format | `DateFormatDDMMYYYYActivity.java` | `activity_date_format_ddmmyyyy.xml` |
| 13 | Display selected time in HH:MM format | `TimeFormatHHMMActivity.java` | `activity_time_format_hhmm.xml` |
| 14 | Select Date and Time and display both in TextView | `DateAndTimeTextViewActivity.java` | `activity_date_and_time_textview.xml` |
| 15 | Validate Username and Password inside Custom Dialog | `ValidateCustomLoginDialogActivity.java` | `activity_validate_custom_login_dialog.xml` |
| 16 | Display an ImageView inside AlertDialog | `AlertDialogImageViewActivity.java` | `activity_alert_dialog_image_view.xml` |
| 17 | Show "Uploading Data..." ProgressDialog then "Upload Complete!" | `ProgressDialogCompleteActivity.java` | `activity_progress_dialog_complete.xml` |
| 18 | Show ProgressBar for a few seconds then "Loading Complete!" | `ProgressBarLoadingCompleteActivity.java` | `activity_progress_bar_loading_complete.xml` |
| 19 | Button that opens a Custom Dialog | `ButtonOpensCustomDialogActivity.java` | `activity_button_opens_custom_dialog.xml` |
| 20 | Display confirmation Dialog before performing an action | `ConfirmActionDialogActivity.java` | `activity_confirm_action_dialog.xml` |
