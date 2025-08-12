package com.example.ex1402;

import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends MasterActivity {
    private static final String TAG = "MainActivity";
    protected TextView tVDisplay;
    private Button btnStart, btnPause, btnStop;
    private StopWatchAsyncTask stopWatchTask;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tVDisplay = findViewById(R.id.tVDisplay);
        btnStart = findViewById(R.id.btnStart);
        btnPause = findViewById(R.id.btnPause);
        btnStop = findViewById(R.id.btnStop);
    }

    public void start(View view) {
        if (stopWatchTask == null ||
                stopWatchTask.getStatus() == AsyncTask.Status.FINISHED) {
            stopWatchTask = new StopWatchAsyncTask(this);
            stopWatchTask.execute();
            btnStart.setEnabled(false);
            btnStop.setEnabled(true);
            btnPause.setEnabled(true);
        }
    }

    public void pause(View view) {
        if (stopWatchTask != null) {
            stopWatchTask.togglePause();
            if (stopWatchTask.isPaused()) {
                btnPause.setText("Resume");
            } else {
                btnPause.setText("Pause");
            }
        }
    }

    public void stop(View view) {
        if (stopWatchTask != null) {
            stopWatchTask.cancel(true);
            tVDisplay.setText("00:00");
            btnStart.setEnabled(true);
            btnStop.setEnabled(false);
            btnPause.setEnabled(false);
        }
    }

}