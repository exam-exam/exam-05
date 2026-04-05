package com.example.experiment3a;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etRollNo;
    private EditText etPassword;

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

        etRollNo = findViewById(R.id.etRollNo);
        etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> validateLogin());
    }

    private void validateLogin() {
        String rollNo = etRollNo.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (TextUtils.isEmpty(rollNo)) {
            etRollNo.setError("Please enter Roll No");
            return;
        }

        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Please enter Password");
            return;
        }

        // Example validation: Roll No: 123, Password: admin
        if (rollNo.equals("123") && password.equals("admin")) {
            Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Invalid Roll No or Password", Toast.LENGTH_SHORT).show();
        }
    }
}