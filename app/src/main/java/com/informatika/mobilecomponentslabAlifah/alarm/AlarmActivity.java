package com.informatika.mobilecomponentslabAlifah.alarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.informatika.mobilecomponentslabAlifah.R;

public class AlarmActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alarm);

        // Tombol untuk set alarm
        Button btnSet = findViewById(R.id.btnSetAlarm);
        btnSet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setAlarm();
            }
        });
    }

    private void setAlarm() {
        // Intent menuju BroadcastReceiver
        Intent intent = new Intent(this, AlarmReceiver.class);

        // Tambahkan FLAG_IMMUTABLE agar tidak error di Android 12+
        PendingIntent pi = PendingIntent.getBroadcast(
                this,
                0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        // Ambil service alarm
        AlarmManager am = (AlarmManager) getSystemService(ALARM_SERVICE);

        // Set alarm berjalan setelah 5 detik
        if (am != null) {
            am.setExact(
                    AlarmManager.RTC_WAKEUP,
                    System.currentTimeMillis() + 5000,
                    pi
            );
        }
    }
}
