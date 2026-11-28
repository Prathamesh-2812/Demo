package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class MusicPlayerActivity extends AppCompatActivity {

    private ImageView ivAlbumArt;
    private TextView tvSongTitle, tvArtist, tvPlaybackState;
    private ToggleButton tbPlayPause;
    private Button btnPrevTrack, btnNextTrack;
    private View rootLayout;

    private int trackIndex = 0;
    private final String[] songs = {"Midnight Echoes", "Starlight Symphony", "Urban Velocity"};
    private final String[] artists = {"The Synthwaves", "Aura Ensemble", "Neon Highway"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_music_player);

        rootLayout = findViewById(R.id.rootLayout);
        ivAlbumArt = findViewById(R.id.ivAlbumArt);
        tvSongTitle = findViewById(R.id.tvSongTitle);
        tvArtist = findViewById(R.id.tvArtist);
        tvPlaybackState = findViewById(R.id.tvPlaybackState);
        tbPlayPause = findViewById(R.id.tbPlayPause);
        btnPrevTrack = findViewById(R.id.btnPrevTrack);
        btnNextTrack = findViewById(R.id.btnNextTrack);

        tbPlayPause.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                tvPlaybackState.setText("Status: Playing ▶ (" + songs[trackIndex] + ")");
                tvPlaybackState.setTextColor(0xFF2E7D32);
                Snackbar.make(rootLayout, "Now Playing: " + songs[trackIndex] + " 🎵", Snackbar.LENGTH_SHORT).show();
            } else {
                tvPlaybackState.setText("Status: Paused ⏸");
                tvPlaybackState.setTextColor(0xFFC62828);
                Snackbar.make(rootLayout, "Playback Paused", Snackbar.LENGTH_SHORT).show();
            }
        });

        btnNextTrack.setOnClickListener(v -> {
            trackIndex = (trackIndex + 1) % songs.length;
            updateTrackInfo();
        });

        btnPrevTrack.setOnClickListener(v -> {
            trackIndex = (trackIndex - 1 + songs.length) % songs.length;
            updateTrackInfo();
        });
    }

    private void updateTrackInfo() {
        tvSongTitle.setText(songs[trackIndex]);
        tvArtist.setText(artists[trackIndex]);
        if (tbPlayPause.isChecked()) {
            tvPlaybackState.setText("Status: Playing ▶ (" + songs[trackIndex] + ")");
            Snackbar.make(rootLayout, "Changed to: " + songs[trackIndex], Snackbar.LENGTH_SHORT).show();
        } else {
            tvPlaybackState.setText("Status: Paused ⏸");
        }
    }
}
