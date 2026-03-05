package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Input fields and result text
    private EditText inputFirstNumber, inputSecondNumber;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect UI elements from XML layout
        inputFirstNumber = findViewById(R.id.inputFirstNumber);
        inputSecondNumber = findViewById(R.id.inputSecondNumber);
        textResult = findViewById(R.id.textResult);

        // Connect buttons
        Button buttonPlus = findViewById(R.id.buttonPlus);
        Button buttonMinus = findViewById(R.id.buttonMinus);
        Button buttonMultiply = findViewById(R.id.buttonMultiply);
        Button buttonDivide = findViewById(R.id.buttonDivide);

        // Button click actions
        buttonPlus.setOnClickListener(v -> calculate("+"));
        buttonMinus.setOnClickListener(v -> calculate("-"));
        buttonMultiply.setOnClickListener(v -> calculate("*"));
        buttonDivide.setOnClickListener(v -> calculate("/"));
    }

    // Method to perform calculation
    private void calculate(String operation) {

        // Get text from input fields
        String first = inputFirstNumber.getText().toString();
        String second = inputSecondNumber.getText().toString();

        // Check if fields are empty
        if (first.isEmpty() || second.isEmpty()) {
            textResult.setText("Enter both numbers");
            return;
        }

        double num1, num2;

        try {
            // Try converting text to numbers
            num1 = Double.parseDouble(first);
            num2 = Double.parseDouble(second);
        } catch (NumberFormatException e) {
            // If letters or invalid characters are entered
            textResult.setText("Please enter valid numbers only");
            return;
        }

        double result = 0;

        // Perform calculation
        switch (operation) {
            case "+":
                result = num1 + num2;
                break;

            case "-":
                result = num1 - num2;
                break;

            case "*":
                result = num1 * num2;
                break;

            case "/":
                if (num2 == 0) {
                    textResult.setText("Cannot divide by zero");
                    return;
                }
                result = num1 / num2;
                break;
        }

        // Display result
        textResult.setText("Result: " + result);
    }
}