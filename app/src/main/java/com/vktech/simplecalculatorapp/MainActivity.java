package com.vktech.simplecalculatorapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    EditText number1, number2;
    Button btnAdd, btnSub, btnMul, btnDiv;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        number1 = findViewById(R.id.number1);
        number2 = findViewById(R.id.number2);
        btnAdd = findViewById(R.id.btnAdd);
        btnSub = findViewById(R.id.btnSub);
        btnMul = findViewById(R.id.btnMul);
        btnDiv = findViewById(R.id.btnDiv);
        tvResult = findViewById(R.id.tvResult);

        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String input1 = number1.getText().toString();
                String input2 = number2.getText().toString();

                if (input1.isEmpty() || input2.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
                    return;
                }

                double num1 = Double.parseDouble(input1);
                double num2 = Double.parseDouble(input2);
                double result = 0;
                String operator = "";

                if (view.getId() == R.id.btnAdd) {
                    result = num1 + num2;
                    operator = "+";
                } else if (view.getId() == R.id.btnSub) {
                    result = num1 - num2;
                    operator = "-";
                } else if (view.getId() == R.id.btnMul) {
                    result = num1 * num2;
                    operator = "*";
                } else if (view.getId() == R.id.btnDiv) {
                    if (num2 == 0) {
                        tvResult.setText("Cannot divide by zero");
                        return;
                    }
                    result = num1 / num2;
                    operator = "/";
                }
                tvResult.setText("Result: " + num1 + " " + operator + " " + num2 + " = " + result);
            }
        };
        btnAdd.setOnClickListener(listener);
        btnSub.setOnClickListener(listener);
        btnMul.setOnClickListener(listener);
        btnDiv.setOnClickListener(listener);
    }
}