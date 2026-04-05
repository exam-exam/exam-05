// MainActivity.java
package com.example.experiment10a;

import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    MediaPlayer mediaPlayer;
    SeekBar seekBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnPlay = findViewById(R.id.btn_play);
        Button btnPause = findViewById(R.id.btn_pause);
        Button btnSlow = findViewById(R.id.btn_slow);
        Button btnNormal = findViewById(R.id.btn_normal);
        Button btnFast = findViewById(R.id.btn_fast);
        seekBar = findViewById(R.id.seekBar);

        mediaPlayer = MediaPlayer.create(this, R.raw.audioaudio);

        seekBar.setMax(mediaPlayer.getDuration());

        btnPlay.setOnClickListener(v -> {
            mediaPlayer.start();
            Toast.makeText(this, "Play", Toast.LENGTH_SHORT).show();
        });

        btnPause.setOnClickListener(v -> {
            mediaPlayer.pause();
            Toast.makeText(this, "Pause", Toast.LENGTH_SHORT).show();
        });

        btnSlow.setOnClickListener(v -> setSpeed(0.75f));
        btnNormal.setOnClickListener(v -> setSpeed(1.0f));
        btnFast.setOnClickListener(v -> setSpeed(1.5f));

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    mediaPlayer.seekTo(progress);
                }
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void setSpeed(float speed) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            PlaybackParams params = new PlaybackParams();
            params.setSpeed(speed);
            mediaPlayer.setPlaybackParams(params);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        mediaPlayer.release();
    }
}
