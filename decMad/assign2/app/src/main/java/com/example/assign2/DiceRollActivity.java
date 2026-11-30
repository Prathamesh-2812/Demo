package com.example.assign2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class DiceRollActivity extends AppCompatActivity {

    private ImageView ivDiceFace;
    private TextView tvDiceNumber;
    private Button btnRollDice;
    private final Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dice_roll);

        ivDiceFace = findViewById(R.id.ivDiceFace);
        tvDiceNumber = findViewById(R.id.tvDiceNumber);
        btnRollDice = findViewById(R.id.btnRollDice);

        btnRollDice.setOnClickListener(v -> {
            int rolled = random.nextInt(6) + 1; // 1 to 6
            tvDiceNumber.setText("You rolled a " + rolled + "! 🎲");
            ivDiceFace.setRotation(ivDiceFace.getRotation() + 45f);

            Toast.makeText(this, "Dice Result: " + rolled, Toast.LENGTH_SHORT).show();
        });
    }
}
