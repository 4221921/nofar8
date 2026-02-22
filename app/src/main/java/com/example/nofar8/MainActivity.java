package com.example.nofar8;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText et_dis;
    private double firstnum = 0;
    private String operator = "";
    private boolean isNewOp = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        et_dis = findViewById(R.id.et_dis);
    }

    public void onNumberClick(View v) {
        Button btn = (Button) v;
        if (isNewOp) {
            et_dis.setText("");
            isNewOp = false;
        }
        et_dis.append(btn.getText().toString());
    }

    public void onOperatorClick(View v) {
        String input = et_dis.getText().toString();
        if (input.isEmpty()) return;

        firstnum = Double.parseDouble(input);
        operator = ((Button) v).getText().toString();
        isNewOp = true;
    }

    public void onEqualClick(View v) {
        String input = et_dis.getText().toString();
        if (input.isEmpty() || operator.isEmpty()) return;

        double secondNum = Double.parseDouble(input);
        double result = 0;

        switch (operator) {
            case "+": result = firstnum + secondNum; break;
            case "-": result = firstnum - secondNum; break;
            case "*": result = firstnum * secondNum; break;
            case "/":
                if (secondNum != 0) {
                    result = firstnum / secondNum;
                } else {
                    et_dis.setText("Error");
                    isNewOp = true;
                    return;
                }
                break;
        }

        et_dis.setText(String.valueOf(result));
        isNewOp = true;
        operator = "";
    }

    public void onClearClick(View v) {
        et_dis.setText("");
        firstnum = 0;
        operator = "";
        isNewOp = true;
    }
}