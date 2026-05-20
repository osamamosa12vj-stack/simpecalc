package com.example.simpecalc;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etNum1, etNum2;
    private TextView tvResult;

    private double num1 = 0;
    private double num2 = 0;
    private double finalResult = 0;

    private String operationType = "";

    private int lastButtonColor = Color.BLACK;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ربط العناصر بالواجهة
        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);

        tvResult = findViewById(R.id.tvResult);

        Button btnSum = findViewById(R.id.btnSum);
        Button btnSub = findViewById(R.id.btnSub);
        Button btnDiv = findViewById(R.id.btnDiv);
        Button btnMul = findViewById(R.id.btnMul);

        // زر الجمع
        btnSum.setOnClickListener(v ->
                handleCalculation("+",
                        Color.parseColor("#4CAF50")));

        // زر الطرح
        btnSub.setOnClickListener(v ->
                handleCalculation("-",
                        Color.parseColor("#2196F3")));

        // زر الضرب
        btnMul.setOnClickListener(v ->
                handleCalculation("*",
                        Color.parseColor("#9C27B0")));

        // زر القسمة
        btnDiv.setOnClickListener(v ->
                handleCalculation("/",
                        Color.parseColor("#FF9800")));

        // الضغط على النتيجة للانتقال للشاشة الثانية
        tvResult.setOnClickListener(v -> {

            Intent intent =
                    new Intent(MainActivity.this,
                            ResultActivity.class);

            intent.putExtra("NUM1", num1);
            intent.putExtra("NUM2", num2);
            intent.putExtra("RESULT", finalResult);
            intent.putExtra("OP_TYPE", operationType);

            startActivity(intent);
        });

        // استرجاع الحالة بعد تدوير الشاشة
        if (savedInstanceState != null) {

            finalResult =
                    savedInstanceState.getDouble("RESULT");

            lastButtonColor =
                    savedInstanceState.getInt("COLOR");

            operationType =
                    savedInstanceState.getString("OP_TYPE");

            num1 =
                    savedInstanceState.getDouble("NUM1");

            num2 =
                    savedInstanceState.getDouble("NUM2");

            tvResult.setText(String.valueOf(finalResult));
            tvResult.setTextColor(lastButtonColor);
        }
    }

    private void handleCalculation(String op, int color) {

        String s1 =
                etNum1.getText().toString().trim();

        String s2 =
                etNum2.getText().toString().trim();

        if (s1.isEmpty() || s2.isEmpty()) {

            Toast.makeText(
                    this,
                    "الرجاء إدخال الأرقام",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        num1 = Double.parseDouble(s1);
        num2 = Double.parseDouble(s2);

        operationType = op;
        lastButtonColor = color;

        switch (op) {

            case "+":
                finalResult = num1 + num2;
                break;

            case "-":
                finalResult = num1 - num2;
                break;

            case "*":
                finalResult = num1 * num2;
                break;

            case "/":

                if (num2 == 0) {

                    Toast.makeText(
                            this,
                            "لا يمكن القسمة على صفر",
                            Toast.LENGTH_SHORT
                    ).show();

                    return;
                }

                finalResult = num1 / num2;
                break;
        }

        // عرض النتيجة وتغيير اللون
        tvResult.setText(String.valueOf(finalResult));
        tvResult.setTextColor(color);
    }

    // حفظ الحالة عند تدوير الشاشة
    @Override
    protected void onSaveInstanceState(Bundle outState) {

        super.onSaveInstanceState(outState);

        outState.putDouble("RESULT", finalResult);
        outState.putInt("COLOR", lastButtonColor);

        outState.putString("OP_TYPE", operationType);

        outState.putDouble("NUM1", num1);
        outState.putDouble("NUM2", num2);
    }
}