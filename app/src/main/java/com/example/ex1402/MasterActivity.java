package com.example.ex1402;

import android.app.ActivityManager;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class MasterActivity extends AppCompatActivity {
    private static final String TAG = "MasterActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        ActivityManager am = (ActivityManager) this .getSystemService(ACTIVITY_SERVICE);
        List<ActivityManager.RunningTaskInfo> taskInfo = am.getRunningTasks(1);
        String Actvity_Name = taskInfo.get(0).topActivity.getClassName();
        Log.i(TAG, "Active activity is: "+Actvity_Name);
        int itemId = item.getItemId();
        if (itemId == R.id.menuAsync) {
            if (!Actvity_Name.equals("com.example.ex1402.MainActivity")) {
                Log.i(TAG,"Changing to MainActivity");
                Intent intent = new Intent(this.getApplicationContext(), MainActivity.class);
                startActivity(intent);
            }
        } else if (itemId == R.id.menuThread) {
            if (!Actvity_Name.equals("com.example.ex1402.ThreadActivity")) {
                Log.i(TAG,"Changing to ThreadActivity");
                Intent intent = new Intent(this.getApplicationContext(), ThreadActivity.class);
                startActivity(intent);
            }
        }
        return super.onOptionsItemSelected(item);
    }

}