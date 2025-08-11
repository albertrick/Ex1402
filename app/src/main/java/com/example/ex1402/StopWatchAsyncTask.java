package com.example.ex1402;

import android.os.AsyncTask;

import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

public class StopWatchAsyncTask extends AsyncTask<Integer, Integer, Void> {
    private static final String TAG = "StopWatchAsyncTask";
    private AtomicBoolean isRunning = new AtomicBoolean(true);
    private AtomicBoolean isPaused = new AtomicBoolean(false);
    private int seconds = 0;
    private final WeakReference<MainActivity> activityRef;

    public StopWatchAsyncTask(MainActivity context) {
        activityRef = new WeakReference<>(context);
    }

    @Override
    protected Void doInBackground(Integer... integers) {
        while (isRunning.get()) {
            try {
                if (!isPaused.get()) {
                    seconds++;
                    publishProgress(seconds);
                }
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                isRunning.set(false);
            }
        }
        return null;
    }

    @Override
    protected void onProgressUpdate(Integer... values) {
        super.onProgressUpdate(values);
        MainActivity activity = activityRef.get();
        if (activity == null || activity.isFinishing()) return;
        int currentSeconds = values[0];
        int minutes = currentSeconds / 60;
        int secs = currentSeconds % 60;
        activity.tVDisplay.setText(String.format("%02d:%02d", minutes, secs));
    }

    @Override
    protected void onPostExecute(Void aVoid) {
        // פעולות סיום
    }

    @Override
    protected void onCancelled(Void aVoid) {
        isRunning.set(false);
    }

    public void togglePause() {
        isPaused.set(!isPaused.get());
    }

    public boolean isPaused() {
        return isPaused.get();
    }
}
