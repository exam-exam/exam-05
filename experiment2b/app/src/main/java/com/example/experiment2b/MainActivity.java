package com.example.experiment2b;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etName;
    private RadioGroup rgGender;
    private CheckBox cbCse, cbIt, cbEce;
    private Button btnSubmit;
    private TextView tvResult;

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
        etName = findViewById(R.id.et_name);
        rgGender = findViewById(R.id.rg_gender);
        cbCse = findViewById(R.id.cb_cse);
        cbIt = findViewById(R.id.cb_it);
        cbEce = findViewById(R.id.cb_ece);
        btnSubmit = findViewById(R.id.btn_submit);
        tvResult = findViewById(R.id.tv_result);

        btnSubmit.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter name", Toast.LENGTH_SHORT).show();
                return;
            }

            StringBuilder result = new StringBuilder();
            result.append("Name: ").append(name).append("\n");

            // Handle Gender (RadioButton)
            int selectedId = rgGender.getCheckedRadioButtonId();
            if (selectedId != -1) {
                RadioButton selectedRadioButton = findViewById(selectedId);
                result.append("Gender: ").append(selectedRadioButton.getText()).append("\n");
            } else {
                result.append("Gender: Not selected\n");
            }

            // Handle Department (CheckBoxes)
            result.append("Department: ");
            boolean anyDept = false;
            if (cbCse.isChecked()) {
                result.append("CSE ");
                anyDept = true;
            }
            if (cbIt.isChecked()) {
                result.append("IT ");
                anyDept = true;
            }
            if (cbEce.isChecked()) {
                result.append("ECE ");
                anyDept = true;
            }
            if (!anyDept) {
                result.append("None");
            }

            // Display result
            tvResult.setText(result.toString());
            Toast.makeText(MainActivity.this, "Data Submitted!", Toast.LENGTH_SHORT).show();
        });
    }
}