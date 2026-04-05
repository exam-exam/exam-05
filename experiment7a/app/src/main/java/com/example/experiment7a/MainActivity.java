package com.example.experiment7a;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText display;
    private TextView info;
    private double val1 = Double.NaN;
    private double val2 = Double.NaN;
    private char action;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);
        info = findViewById(R.id.info);

        int[] numericButtons = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        View.OnClickListener numberClickListener = v -> {
            Button b = (Button) v;
            display.append(b.getText().toString());
        };

        for (int id : numericButtons) {
            findViewById(id).setOnClickListener(numberClickListener);
        }

        findViewById(R.id.btnAdd).setOnClickListener(v -> compute('+'));
        findViewById(R.id.btnSub).setOnClickListener(v -> compute('-'));
        findViewById(R.id.btnMul).setOnClickListener(v -> compute('*'));
        findViewById(R.id.btnDiv).setOnClickListener(v -> compute('/'));

        findViewById(R.id.btnEqual).setOnClickListener(v -> {
            calculate();
            if (!Double.isNaN(val1)) {
                info.setText(info.getText().toString() + display.getText().toString() + " = " + String.valueOf(val1));
                display.setText(String.valueOf(val1));
                val1 = Double.NaN;
                action = ' ';
            }
        });

        findViewById(R.id.btnClear).setOnClickListener(v -> {
            val1 = Double.NaN;
            val2 = Double.NaN;
            display.setText("");
            info.setText("");
        });
    }

    private void compute(char op) {
        String input = display.getText().toString();
        if (!input.isEmpty()) {
            try {
                if (!Double.isNaN(val1)) {
                    calculate();
                } else {
                    val1 = Double.parseDouble(input);
                }
                action = op;
                info.setText(String.valueOf(val1) + " " + action + " ");
                display.setText("");
            } catch (NumberFormatException e) {
            }
        }
    }

    private void calculate() {
        String input = display.getText().toString();
        if (!Double.isNaN(val1) && !input.isEmpty()) {
            try {
                val2 = Double.parseDouble(input);
                switch (action) {
                    case '+': val1 += val2; break;
                    case '-': val1 -= val2; break;
                    case '*': val1 *= val2; break;
                    case '/': 
                        if (val2 != 0) val1 /= val2; 
                        else val1 = Double.NaN; 
                        break;
                }
            } catch (NumberFormatException e) {
            }
        }
    }
}
