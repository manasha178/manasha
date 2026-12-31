package com.example.plotiva;

import android.Manifest;
import android.content.pm.PackageManager;
import android.media.MediaRecorder;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.material.button.MaterialButton;

import java.io.File;
import java.io.IOException;
import java.util.Locale;

public class SpeakingPracticeActivity extends AppCompatActivity {

    private static final int REQ_RECORD_AUDIO = 101;
    private static final long ONE_MINUTE_MS = 60_000L;

    private TextView timerView;
    private TextView statusView;
    private MaterialButton timerButton;
    private MaterialButton recordButton;

    private CountDownTimer countDownTimer;
    private boolean timerRunning = false;

    private MediaRecorder mediaRecorder;
    private boolean isRecording = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_speaking_practice);

        timerView = findViewById(R.id.tv_timer);
        statusView = findViewById(R.id.tv_record_status);
        timerButton = findViewById(R.id.btn_start_timer);
        recordButton = findViewById(R.id.btn_record_voice);

        timerButton.setOnClickListener(v -> {
            if (timerRunning) {
                stopTimer();
            } else {
                startTimer();
            }
        });

        recordButton.setOnClickListener(v -> {
            if (isRecording) {
                stopRecording();
            } else {
                startRecording();
            }
        });
    }

    private void startTimer() {
        timerRunning = true;
        timerButton.setText("Stop Timer");
        statusView.setText("Speaking timer running...");
        countDownTimer = new CountDownTimer(ONE_MINUTE_MS, 1000L) {
            @Override
            public void onTick(long millisUntilFinished) {
                long seconds = millisUntilFinished / 1000L;
                timerView.setText(String.format(Locale.US, "00:%02d", seconds));
            }

            @Override
            public void onFinish() {
                timerView.setText("00:00");
                statusView.setText("Great job! 1 minute completed.");
                timerButton.setText("Start 1-Minute Timer");
                timerRunning = false;
            }
        }.start();
    }

    private void stopTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        timerRunning = false;
        timerView.setText("01:00");
        timerButton.setText("Start 1-Minute Timer");
        statusView.setText("Timer reset");
    }

    private void startRecording() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.RECORD_AUDIO}, REQ_RECORD_AUDIO);
            return;
        }
        try {
            File output = new File(getExternalCacheDir(), "plotiva_speaking.3gp");
            mediaRecorder = new MediaRecorder();
            mediaRecorder.setAudioSource(MediaRecorder.AudioSource.MIC);
            mediaRecorder.setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP);
            mediaRecorder.setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB);
            mediaRecorder.setOutputFile(output.getAbsolutePath());
            mediaRecorder.prepare();
            mediaRecorder.start();
            isRecording = true;
            recordButton.setText("Stop Recording");
            statusView.setText("Recording your voice...");
        } catch (IOException e) {
            Toast.makeText(this, "Could not start recording", Toast.LENGTH_SHORT).show();
        }
    }

    private void stopRecording() {
        if (mediaRecorder != null) {
            mediaRecorder.stop();
            mediaRecorder.release();
            mediaRecorder = null;
        }
        isRecording = false;
        recordButton.setText("Start Voice Recording");
        statusView.setText("Recording saved!");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        if (isRecording) {
            stopRecording();
        }
    }
}
