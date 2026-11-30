package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class AudioMuteActivity extends AppCompatActivity {

    private ImageView ivSpeaker;
    private TextView tvSpeakerStatus;
    private ToggleButton tbMute;
    private View rootLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_audio_mute);

        rootLayout = findViewById(R.id.rootLayout);
        ivSpeaker = findViewById(R.id.ivSpeaker);
        tvSpeakerStatus = findViewById(R.id.tvSpeakerStatus);
        tbMute = findViewById(R.id.tbMute);

        tbMute.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                ivSpeaker.setImageResource(R.drawable.ic_volume_off);
                tvSpeakerStatus.setText("Audio: MUTED 🔇");
                tvSpeakerStatus.setTextColor(0xFFD32F2F);

                Snackbar.make(rootLayout, "Audio muted successfully", Snackbar.LENGTH_LONG)
                        .setAction("UNDO", v -> tbMute.setChecked(false))
                        .show();
            } else {
                ivSpeaker.setImageResource(R.drawable.ic_volume_up);
                tvSpeakerStatus.setText("Audio: UNMUTED 🔊");
                tvSpeakerStatus.setTextColor(0xFF283593);

                Snackbar.make(rootLayout, "Audio unmuted", Snackbar.LENGTH_SHORT).show();
            }
        });
    }
}
