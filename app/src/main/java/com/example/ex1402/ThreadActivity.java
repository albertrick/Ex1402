package com.example.ex1402;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ThreadActivity extends MasterActivity {
    private static final String TAG = "ThreadActivity";
    protected TextView tVThDisplay;
    private Button btnThStart, btnThPause, btnThStop;
    private Thread stopWatchThread;
    private Runnable stopWatchRunnable;
    private Handler handler = new Handler(Looper.getMainLooper());
    private boolean isPaused = false;
    private int seconds;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thread);

        tVThDisplay = findViewById(R.id.tVThDisplay);
        btnThStart = findViewById(R.id.btnThStart);
        btnThPause = findViewById(R.id.btnThPause);
        btnThStop = findViewById(R.id.btnThStop);
    }


    public void startTh(View view) {
        if (stopWatchThread == null || !stopWatchThread.isAlive()) {
            seconds = 0;
            stopWatchRunnable = createStopWatchRunnable();
            stopWatchThread = new Thread(stopWatchRunnable);
            stopWatchThread.start();
            isPaused = false;
            btnThStart.setEnabled(false);
            btnThStop.setEnabled(true);
            btnThPause.setEnabled(true);
        }
    }

    public void pauseTh(View view) {
        isPaused = !isPaused;
        if (isPaused) {
            btnThPause.setText("Resume");
        } else {
            btnThPause.setText("Pause");
        }
    }

    public void stopTh(View view) {
        if (stopWatchThread != null) {
            stopWatchThread.interrupt();
            tVThDisplay.setText("00:00");
            btnThStart.setEnabled(true);
            btnThStop.setEnabled(false);
            btnThPause.setEnabled(false);
        }
    }

    private Runnable createStopWatchRunnable() {
        Runnable tsk = new Runnable() {
            @Override
            public void run() {
                try {
                    while (!Thread.currentThread().isInterrupted()) {
                        Thread.sleep(1000);
                        if (!isPaused) {
                            seconds++;
                            handler.post(() -> {    // עדכון ה- UI דרך Handler
                                int minutes = seconds / 60;
                                int secs = seconds % 60;
                                tVThDisplay.setText(String.format("%02d:%02d", minutes, secs));
                            });
                        }
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };
        return  tsk;
//        return () -> {
//            try {
//                while (!Thread.currentThread().isInterrupted()) {
//                    Thread.sleep(1000);
//                    if (!isPaused) {
//                        seconds++;
//                        handler.post(() -> {    // עדכון ה- UI דרך Handler
//                            int minutes = seconds / 60;
//                            int secs = seconds % 60;
//                            tVThDisplay.setText(String.format("%02d:%02d", minutes, secs));
//                        });
//                    }
//                }
//            } catch (InterruptedException e) {
//                Thread.currentThread().interrupt();
//            }
//        };
    }
}