package com.example.assign3;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;

public class FoodCategoryMenuActivity extends AppCompatActivity {

    private Button btnFoodDietPopup;
    private TextView tvFoodHeader;
    private TextView tvFoodItemsList;

    private String currentCategory = "Breakfast";
    private String currentDiet = "Vegetarian";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_category_menu);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Food Category Menu App");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        btnFoodDietPopup = findViewById(R.id.btnFoodDietPopup);
        tvFoodHeader = findViewById(R.id.tvFoodHeader);
        tvFoodItemsList = findViewById(R.id.tvFoodItemsList);

        btnFoodDietPopup.setOnClickListener(v -> showDietPopup());
        updateFoodDisplay();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_pract18_options, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.food_breakfast) {
            currentCategory = "Breakfast";
        } else if (id == R.id.food_lunch) {
            currentCategory = "Lunch";
        } else if (id == R.id.food_dinner) {
            currentCategory = "Dinner";
        } else if (id == R.id.food_snacks) {
            currentCategory = "Snacks & Desserts";
        } else {
            return super.onOptionsItemSelected(item);
        }

        updateFoodDisplay();
        Toast.makeText(this, "Category: " + currentCategory, Toast.LENGTH_SHORT).show();
        return true;
    }

    private void showDietPopup() {
        PopupMenu popup = new PopupMenu(this, btnFoodDietPopup);
        popup.getMenuInflater().inflate(R.menu.menu_pract18_popup, popup.getMenu());

        popup.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.diet_veg) {
                currentDiet = "Vegetarian";
            } else if (id == R.id.diet_nonveg) {
                currentDiet = "Non-Vegetarian";
            } else if (id == R.id.diet_drinks) {
                currentDiet = "Drinks & Beverages";
            }

            updateFoodDisplay();
            Toast.makeText(this, "Preference: " + currentDiet, Toast.LENGTH_SHORT).show();
            return true;
        });

        popup.show();
    }

    private void updateFoodDisplay() {
        tvFoodHeader.setText("Selected: " + currentCategory + " (" + currentDiet + ")");

        if (currentDiet.equals("Vegetarian")) {
            if (currentCategory.equals("Breakfast")) {
                tvFoodItemsList.setText("• Idli Sambhar & Coconut Chutney\n• Crispy Masala Dosa\n• Kanda Poha with Peanuts\n• Hot Filter Coffee");
            } else if (currentCategory.equals("Lunch")) {
                tvFoodItemsList.setText("• Paneer Butter Masala & Butter Naan\n• Dal Tadka & Jeera Rice\n• Veg Kolhapuri\n• Fresh Green Salad & Gulab Jamun");
            } else if (currentCategory.equals("Dinner")) {
                tvFoodItemsList.setText("• Dal Makhani & Tandoori Roti\n• Veg Biryani with Raita\n• Palak Paneer\n• Rasgulla");
            } else {
                tvFoodItemsList.setText("• Veg Samosa & Mint Chutney\n• Paneer Pakoda\n• French Fries\n• Chocolate Brownie");
            }
        } else if (currentDiet.equals("Non-Vegetarian")) {
            if (currentCategory.equals("Breakfast")) {
                tvFoodItemsList.setText("• Egg Omelette with Butter Toast\n• Boiled Eggs with Pepper\n• Chicken Sausage Roll\n• Tea / Coffee");
            } else if (currentCategory.equals("Lunch")) {
                tvFoodItemsList.setText("• Chicken Dum Biryani with Mirchi Salan\n• Butter Chicken & Garlic Naan\n• Mutton Sukka & Bhakri\n• Raita & Dessert");
            } else if (currentCategory.equals("Dinner")) {
                tvFoodItemsList.setText("• Chicken Curry & Steamed Rice\n• Tandoori Chicken Tikka\n• Fish Fry (Surmai/Pomfret)\n• Ice Cream");
            } else {
                tvFoodItemsList.setText("• Chicken Nuggets\n• Chicken Kathi Roll\n• Fish Fingers\n• Egg Puff");
            }
        } else {
            tvFoodItemsList.setText("• Fresh Cold Pressed Mango Juice\n• Mint Lemonade (Nimbu Pani)\n• Chocolate Milkshake\n• Masala Chai & Cappuccino\n• Sweet Lassi");
        }
    }
}
