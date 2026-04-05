package com.example.experiment5b;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etPassengerName, etAge, etTrainNumber, etSource, etDestination, etDate;
    private RadioGroup rgGender;
    private Spinner spinnerBerth;
    private Button btnSubmit;
    private TextView tvSummary;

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

        // Initialize views
        etPassengerName = findViewById(R.id.etPassengerName);
        etAge = findViewById(R.id.etAge);
        etTrainNumber = findViewById(R.id.etTrainNumber);
        etSource = findViewById(R.id.etSource);
        etDestination = findViewById(R.id.etDestination);
        etDate = findViewById(R.id.etDate);
        rgGender = findViewById(R.id.rgGender);
        spinnerBerth = findViewById(R.id.spinnerBerth);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvSummary = findViewById(R.id.tvSummary);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                submitForm();
            }
        });
    }

    private void submitForm() {
        String name = etPassengerName.getText().toString().trim();
        String age = etAge.getText().toString().trim();
        String train = etTrainNumber.getText().toString().trim();
        String source = etSource.getText().toString().trim();
        String destination = etDestination.getText().toString().trim();
        String date = etDate.getText().toString().trim();
        String berth = spinnerBerth.getSelectedItem().toString();

        int selectedGenderId = rgGender.getCheckedRadioButtonId();
        String gender = "";
        if (selectedGenderId != -1) {
            RadioButton rbSelectedGender = findViewById(selectedGenderId);
            gender = rbSelectedGender.getText().toString();
        }

        if (name.isEmpty() || age.isEmpty() || train.isEmpty() || source.isEmpty() || destination.isEmpty() || date.isEmpty() || gender.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String summary = "Ticket Details:\n\n" +
                "Name: " + name + "\n" +
                "Age: " + age + "\n" +
                "Gender: " + gender + "\n" +
                "Train: " + train + "\n" +
                "From: " + source + "\n" +
                "To: " + destination + "\n" +
                "Date: " + date + "\n" +
                "Berth: " + berth;

        tvSummary.setText(summary);
        tvSummary.setVisibility(View.VISIBLE);
        
        Toast.makeText(this, "Ticket Booked Successfully", Toast.LENGTH_SHORT).show();
    }
}
