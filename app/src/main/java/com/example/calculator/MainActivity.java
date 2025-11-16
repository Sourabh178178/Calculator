package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    EditText ET_Result;

    Button btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9;
    Button btnAdd, btnSub, btnMul, btnDiv, btnEqual, btnClear;

    double value1 = Double.NaN;
    double value2;
    char CURRENT_OP;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);   // uses activity_main.xml

        ET_Result = findViewById(R.id.ET_Result);

        // Number buttons
        btn0 = findViewById(R.id.btn_0);
        btn1 = findViewById(R.id.btn_1);
        btn2 = findViewById(R.id.btn_2);
        btn3 = findViewById(R.id.btn_3);
        btn4 = findViewById(R.id.btn_4);
        btn5 = findViewById(R.id.btn_5);
        btn6 = findViewById(R.id.btn_6);
        btn7 = findViewById(R.id.btn_7);
        btn8 = findViewById(R.id.btn_8);
        btn9 = findViewById(R.id.btn_9);

        // Operator buttons
        btnAdd   = findViewById(R.id.btn_add);
        btnSub   = findViewById(R.id.btn_sub);
        btnMul   = findViewById(R.id.btn_mul);
        btnDiv   = findViewById(R.id.btn_div);
        btnEqual = findViewById(R.id.btn_equal);
        btnClear = findViewById(R.id.btn_clear);

        // Set click listeners
        btn0.setOnClickListener(this);
        btn1.setOnClickListener(this);
        btn2.setOnClickListener(this);
        btn3.setOnClickListener(this);
        btn4.setOnClickListener(this);
        btn5.setOnClickListener(this);
        btn6.setOnClickListener(this);
        btn7.setOnClickListener(this);
        btn8.setOnClickListener(this);
        btn9.setOnClickListener(this);

        btnAdd.setOnClickListener(this);
        btnSub.setOnClickListener(this);
        btnMul.setOnClickListener(this);
        btnDiv.setOnClickListener(this);
        btnEqual.setOnClickListener(this);
        btnClear.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        // Digits
        if (id == R.id.btn_0) {
            appendToResult("0");
        } else if (id == R.id.btn_1) {
            appendToResult("1");
        } else if (id == R.id.btn_2) {
            appendToResult("2");
        } else if (id == R.id.btn_3) {
            appendToResult("3");
        } else if (id == R.id.btn_4) {
            appendToResult("4");
        } else if (id == R.id.btn_5) {
            appendToResult("5");
        } else if (id == R.id.btn_6) {
            appendToResult("6");
        } else if (id == R.id.btn_7) {
            appendToResult("7");
        } else if (id == R.id.btn_8) {
            appendToResult("8");
        } else if (id == R.id.btn_9) {
            appendToResult("9");
        }

        // Operators
        else if (id == R.id.btn_add) {
            setOperator('+');
        } else if (id == R.id.btn_sub) {
            setOperator('-');
        } else if (id == R.id.btn_mul) {
            setOperator('*');
        } else if (id == R.id.btn_div) {
            setOperator('/');
        }

        // Equal
        else if (id == R.id.btn_equal) {
            calculateResult();
        }

        // Clear
        else if (id == R.id.btn_clear) {
            ET_Result.setText("");
            value1 = Double.NaN;
            value2 = Double.NaN;
            CURRENT_OP = '\0';
        }
    }

    private void appendToResult(String value) {
        ET_Result.setText(ET_Result.getText().toString() + value);
    }

    private void setOperator(char op) {
        String text = ET_Result.getText().toString();
        if (text.isEmpty()) {
            return; // no first value
        }

        try {
            value1 = Double.parseDouble(text);
        } catch (NumberFormatException e) {
            return;
        }

        CURRENT_OP = op;
        ET_Result.setText(""); // clear for second number
    }

    private void calculateResult() {
        String text = ET_Result.getText().toString();
        if (text.isEmpty() || Double.isNaN(value1)) {
            return;
        }

        try {
            value2 = Double.parseDouble(text);
        } catch (NumberFormatException e) {
            return;
        }

        double result = 0.0;

        switch (CURRENT_OP) {
            case '+':
                result = value1 + value2;
                break;
            case '-':
                result = value1 - value2;
                break;
            case '*':
                result = value1 * value2;
                break;
            case '/':
                if (value2 == 0) {
                    ET_Result.setText("Error");
                    value1 = Double.NaN;
                    return;
                }
                result = value1 / value2;
                break;
            default:
                return;
        }

        ET_Result.setText(String.valueOf(result));
        value1 = Double.NaN;  // reset so next input starts fresh
    }
}
