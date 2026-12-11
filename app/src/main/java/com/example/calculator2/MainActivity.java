package com.example.calculator2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText output;
    Button add;
    Button sub;
    Button mul;
    Button div;
    Button equal;
    Button one;
    Button two;
    Button three;
    Button four;
    Button five;
    Button six;
    Button seven;
    Button eight;
    Button nine;
    Button zero;
    Button clear;

    int answer,number1,number2,flag=0;
    char c;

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


        one = findViewById(R.id.one_b);
        two = findViewById(R.id.two_b);
        three = findViewById(R.id.three_b);
        four = findViewById(R.id.four_b);
        five = findViewById(R.id.five_b);
        six = findViewById(R.id.six_b);
        seven = findViewById(R.id.seven_b);
        eight = findViewById(R.id.eight_b);
        nine = findViewById(R.id.nine_b);
        zero = findViewById(R.id.zero_b);

        add = findViewById(R.id.add);
        sub = findViewById(R.id.sub);
        mul = findViewById(R.id.mul);
        div = findViewById(R.id.div);

        equal = findViewById(R.id.equal);
        clear = findViewById(R.id.clear_text);

        output = findViewById(R.id.edit);

        one.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = output.getText().toString();
                if (flag == 0) {
                    number1 = Integer.parseInt(text);
                    String textnum = String.valueOf(number1);
                    output.setText(textnum);
                } else {
                    number2 = Integer.parseInt(text);
                    String textnum = String.valueOf(number1);
                    output.setText(textnum);

                }
            }
        });

        two.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = output.getText().toString();
                if(flag==0)
                    number1 = Integer.parseInt(text);
                else
                    number2=Integer.parseInt(text);
            }
        });

        three.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = output.getText().toString();
                int num = Integer.parseInt(text);
            }
        });

        four.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = output.getText().toString();
                int num = Integer.parseInt(text);
            }
        });

        five.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = output.getText().toString();
                int num = Integer.parseInt(text);
            }
        });

        six.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = output.getText().toString();
                int num = Integer.parseInt(text);
            }
        });

        seven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = output.getText().toString();
                int num = Integer.parseInt(text);
            }
        });

        eight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = output.getText().toString();
                int num = Integer.parseInt(text);
            }
        });

        nine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = output.getText().toString();
                int num = Integer.parseInt(text);
            }
        });

        zero.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = output.getText().toString();
                int num = Integer.parseInt(text);
            }
        });

        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                output.setText("+");
                c='+';
                flag=1;
            }
        });

        equal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(c=='+'){
                    answer = number1+number2;
                    String text = String.valueOf(answer);
                }
            }
        });

        }
}