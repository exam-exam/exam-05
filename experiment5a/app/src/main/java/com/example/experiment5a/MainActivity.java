package com.example.experiment5a;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etName, etRollNo, etEmail, etPhone;
    private RadioGroup rgGender;
    private Spinner spinnerBranch;
    private Button btnRegister;
    private TextView tvDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Views
        etName = findViewById(R.id.etName);
        etRollNo = findViewById(R.id.etRollNo);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        rgGender = findViewById(R.id.rgGender);
        spinnerBranch = findViewById(R.id.spinnerBranch);
        btnRegister = findViewById(R.id.btnRegister);
        tvDisplay = findViewById(R.id.tvDisplay);

        // Setup Spinner
        String[] branches = {"Computer Science", "Information Technology", "Electronics", "Mechanical", "Civil"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, branches);
        spinnerBranch.setAdapter(adapter);

        btnRegister.setOnClickListener(v -> {
            registerStudent();
        });
    }

    private void registerStudent() {
        String name = etName.getText().toString().trim();
        String rollNo = etRollNo.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String branch = spinnerBranch.getSelectedItem().toString();

        int selectedGenderId = rgGender.getCheckedRadioButtonId();
        String gender = "";
        if (selectedGenderId != -1) {
            RadioButton rbSelected = findViewById(selectedGenderId);
            gender = rbSelected.getText().toString();
        }

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(rollNo) || TextUtils.isEmpty(email) || 
            TextUtils.isEmpty(phone) || TextUtils.isEmpty(gender)) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        StringBuilder details = new StringBuilder();
        details.append("Student Details:\n\n");
        details.append("Name: ").append(name).append("\n");
        details.append("Roll No: ").append(rollNo).append("\n");
        details.append("Gender: ").append(gender).append("\n");
        details.append("Branch: ").append(branch).append("\n");
        details.append("Email: ").append(email).append("\n");
        details.append("Phone: ").append(phone);

        tvDisplay.setText(details.toString());
        tvDisplay.setVisibility(View.VISIBLE);
        
        Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show();
    }
}