package com.example.experiment10b;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.VideoView;
import android.media.PlaybackParams;
import android.media.MediaPlayer;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private VideoView videoView;
    private SeekBar seekBar;
    private final Handler handler = new Handler();
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        videoView = findViewById(R.id.videoView);
        seekBar = findViewById(R.id.seekBar);
        Button btnPlay = findViewById(R.id.btnPlay);
        Button btnPause = findViewById(R.id.btnPause);
        Button btnSpeed05 = findViewById(R.id.btnSpeed05);
        Button btnSpeed10 = findViewById(R.id.btnSpeed10);
        Button btnSpeed15 = findViewById(R.id.btnSpeed15);
        Button btnSpeed20 = findViewById(R.id.btnSpeed20);

        // Path to the video file added in res/raw/video.mp4
        String videoPath = "android.resource://" + getPackageName() + "/" + R.raw.video;
        
        videoView.setVideoURI(Uri.parse(videoPath));

        videoView.setOnPreparedListener(mp -> {
            mediaPlayer = mp;
            seekBar.setMax(videoView.getDuration());
            updateSeekBar();
            videoView.start();
        });

        videoView.setOnErrorListener((mp, what, extra) -> {
            Toast.makeText(MainActivity.this, "Error playing video. Ensure the file exists and format is supported.", Toast.LENGTH_LONG).show();
            return true;
        });

        btnPlay.setOnClickListener(v -> videoView.start());
        btnPause.setOnClickListener(v -> videoView.pause());

        btnSpeed05.setOnClickListener(v -> setVideoSpeed(0.5f));
        btnSpeed10.setOnClickListener(v -> setVideoSpeed(1.0f));
        btnSpeed15.setOnClickListener(v -> setVideoSpeed(1.5f));
        btnSpeed20.setOnClickListener(v -> setVideoSpeed(2.0f));

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    videoView.seekTo(progress);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void setVideoSpeed(float speed) {
        if (mediaPlayer != null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                try {
                    PlaybackParams params = mediaPlayer.getPlaybackParams();
                    params.setSpeed(speed);
                    mediaPlayer.setPlaybackParams(params);
                } catch (Exception e) {
                    Toast.makeText(this, "Speed control error", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Requires Android 6.0+", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Video not ready", Toast.LENGTH_SHORT).show();
        }
    }

    private void updateSeekBar() {
        if (videoView != null) {
            seekBar.setProgress(videoView.getCurrentPosition());
        }
        handler.postDelayed(this::updateSeekBar, 1000);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }
}
