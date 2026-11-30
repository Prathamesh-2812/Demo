package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class ThreeButtonsImageActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Three Buttons Image");
        setContentView(R.layout.activity_three_buttons_image);

        ImageView imageView = findViewById(R.id.imageView);
        Button btn1 = findViewById(R.id.btn1);
        Button btn2 = findViewById(R.id.btn2);
        Button btn3 = findViewById(R.id.btn3);

        btn1.setOnClickListener(v -> imageView.setImageResource(R.drawable.img_sample_1));
        btn2.setOnClickListener(v -> imageView.setImageResource(R.drawable.img_sample_2));
        btn3.setOnClickListener(v -> imageView.setImageResource(R.drawable.img_sample_3));
    }
}
