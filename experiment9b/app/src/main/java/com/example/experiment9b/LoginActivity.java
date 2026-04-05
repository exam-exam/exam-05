package com.example.experiment9b;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        String username = getIntent().getStringExtra("USERNAME");
        String password = getIntent().getStringExtra("PASSWORD");

        TextView displayUsername = findViewById(R.id.displayUsername);
        TextView displayPassword = findViewById(R.id.displayPassword);
        Button gmailButton = findViewById(R.id.gmailButton);

        displayUsername.setText("Username: " + username);
        displayPassword.setText("Password: " + password);

        gmailButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendToGmail(username, password);
            }
        });
        
        // Optionally open Gmail automatically when this page opens
        // sendToGmail(username, password);
    }

    private void sendToGmail(String username, String password) {
        Intent emailIntent = new Intent(Intent.ACTION_SEND);
        emailIntent.setType("text/plain");
        emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{"recipient@gmail.com"});
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, "User Login Credentials");
        emailIntent.putExtra(Intent.EXTRA_TEXT, "Username: " + username + "\nPassword: " + password);
        emailIntent.setPackage("com.google.android.gm");

        try {
            startActivity(emailIntent);
        } catch (android.content.ActivityNotFoundException ex) {
            Toast.makeText(this, "Gmail app not installed.", Toast.LENGTH_SHORT).show();
        }
    }
}
