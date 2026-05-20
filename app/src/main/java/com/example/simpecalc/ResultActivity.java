package com.example.simpecalc;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // ربط عنصر النص المخصص لعرض التفاصيل
        TextView tvDetails = findViewById(R.id.tvDetails);

        // استقبال البيانات الأربعة القادمة من الشاشة الأولى
        Intent intent = getIntent();

        if (intent != null) {

            double num1 = intent.getDoubleExtra("NUM1", 0);
            double num2 = intent.getDoubleExtra("NUM2", 0);
            double result = intent.getDoubleExtra("RESULT", 0);

            String op =
                    intent.getStringExtra("OP_TYPE");

            // تنسيق وعرض البيانات
            String displayText =
                    "الرقم الأول: " + num1 + "\n" +
                            "الرقم الثاني: " + num2 + "\n" +
                            "العملية الحسابية: ( " + op + " )\n" +
                            "النتيجة النهائية: " + result;

            tvDetails.setText(displayText);
        }
    }
}