package com.example.experiment3b;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String CORRECT_ACCOUNT_NUMBER = "1234567890";
    private static final String CORRECT_PIN = "1234";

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

        EditText accountEditText = findViewById(R.id.accountEditText);
        EditText pinEditText = findViewById(R.id.pinEditText);
        Button validateButton = findViewById(R.id.validateButton);
        TextView resultTextView = findViewById(R.id.resultTextView);

        validateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String enteredAccount = accountEditText.getText().toString();
                String enteredPin = pinEditText.getText().toString();

                if (enteredAccount.isEmpty() || enteredPin.isEmpty()) {
                    resultTextView.setText("Please enter both account number and PIN");
                    resultTextView.setTextColor(Color.BLACK);
                } else if (enteredAccount.equals(CORRECT_ACCOUNT_NUMBER) && enteredPin.equals(CORRECT_PIN)) {
                    resultTextView.setText("Login Successful! Access Granted.");
                    resultTextView.setTextColor(Color.GREEN);
                } else {
                    resultTextView.setText("Invalid Account Number or PIN.");
                    resultTextView.setTextColor(Color.RED);
                }
            }
        });
    }
}
