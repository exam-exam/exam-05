package com.example.experiment8b;

import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextView textViewSelectedTime;
    private Button buttonSelectTime;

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

        textViewSelectedTime = findViewById(R.id.textViewSelectedTime);
        buttonSelectTime = findViewById(R.id.buttonSelectTime);

        buttonSelectTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showTimePickerDialog();
            }
        });
    }

    private void showTimePickerDialog() {
        final Calendar c = Calendar.getInstance();
        int hour = c.get(Calendar.HOUR_OF_DAY);
        int minute = c.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                        String format;
                        int hour;
                        if (hourOfDay == 0) {
                            hour = 12;
                            format = "AM";
                        } else if (hourOfDay == 12) {
                            hour = 12;
                            format = "PM";
                        } else if (hourOfDay > 12) {
                            hour = hourOfDay - 12;
                            format = "PM";
                        } else {
                            hour = hourOfDay;
                            format = "AM";
                        }

                        String timeString = String.format(Locale.getDefault(), "Selected Time: %02d:%02d %s",
                                hour, minute, format);
                        textViewSelectedTime.setText(timeString);
                        Toast.makeText(MainActivity.this, timeString, Toast.LENGTH_SHORT).show();
                    }
                }, hour, minute, false);
        timePickerDialog.show();
    }
}