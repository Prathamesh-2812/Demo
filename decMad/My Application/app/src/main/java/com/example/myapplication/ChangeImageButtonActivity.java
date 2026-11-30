package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class ChangeImageButtonActivity extends AppCompatActivity {
    private boolean first = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Change Image");
        setContentView(R.layout.activity_change_image_button);

        ImageView imageView = findViewById(R.id.imageView);
        Button btnChange = findViewById(R.id.btnChange);

        btnChange.setOnClickListener(v -> {
            if (first) {
                imageView.setImageResource(R.drawable.img_sample_2);
            } else {
                imageView.setImageResource(R.drawable.img_sample_1);
            }
            first = !first;
        });
    }
}
