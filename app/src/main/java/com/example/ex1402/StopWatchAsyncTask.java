package com.example.ex1402;

import android.os.AsyncTask;
import android.util.Log;

import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

public class StopWatchAsyncTask extends AsyncTask<Void, Integer, Void> {
    private static final String TAG = "StopWatchAsyncTask";
    private AtomicBoolean isRunning = new AtomicBoolean(true);
    private AtomicBoolean isPaused = new AtomicBoolean(false);
    private int seconds = 0;
    private final WeakReference<MainActivity> activityRef;

    public StopWatchAsyncTask(MainActivity context) {
        activityRef = new WeakReference<>(context);
        Log.i(TAG,"AsyncTask created");
    }

    @Override
    protected void onPreExecute() {
        super.onPreExecute();
        Log.i(TAG,"AsyncTask starting");
        // Things to do before the thread start
    }

    @Override
    protected Void doInBackground(Void... voids) {
        Log.i(TAG,"AsyncTask worker thread started");
        while (isRunning.get()) {
            try {
                Thread.sleep(1000);
                if (!isPaused.get()) {
                    seconds++;
                    publishProgress(seconds);
                }
            } catch (InterruptedException e) {
                isRunning.set(false);
            }
        }
        return null;
    }

    @Override
    protected void onProgressUpdate(Integer... values) {
        super.onProgressUpdate(values);
        Log.i(TAG,"AsyncTask updating process");
        MainActivity activity = activityRef.get();
        if (activity != null && !activity.isFinishing()) {
            int currentSeconds = values[0];
            int minutes = currentSeconds / 60;
            int secs = currentSeconds % 60;
            activity.tVDisplay.setText(String.format("%02d:%02d", minutes, secs));
        }
    }

    @Override
    protected void onCancelled(Void aVoid) {
        Log.i(TAG,"AsyncTask canceled");
        isRunning.set(false);
    }

    @Override
    protected void onPostExecute(Void aVoid) {
        super.onPostExecute(aVoid);
        Log.i(TAG,"AsyncTask ending");
        // Things to do after the thread end
    }

    public void togglePause() {
        isPaused.set(!isPaused.get());
    }

    public boolean isPaused() {
        return isPaused.get();
    }
}
