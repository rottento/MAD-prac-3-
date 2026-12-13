
package com.example.madprac3;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

    public class MainActivity extends AppCompatActivity {

        EditText display;
        Button eql, Clr, nine, add, six, seven, eight, sub;
        Button five, four, three, mul, zero, one, two, div;

        int a, b;
    String op;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);

        eql = findViewById(R.id.eql);
        Clr = findViewById(R.id.Clr);
        nine = findViewById(R.id.nine);
        add = findViewById(R.id.add);
        six = findViewById(R.id.six);
        seven = findViewById(R.id.seven);
        eight = findViewById(R.id.eight);
        sub = findViewById(R.id.sub);
        five = findViewById(R.id.five);
        four = findViewById(R.id.four);
        three = findViewById(R.id.three);
        mul = findViewById(R.id.mul);
        zero = findViewById(R.id.zero);
        one = findViewById(R.id.one);
        two = findViewById(R.id.two);
        div = findViewById(R.id.div);

        nine.setOnClickListener(v -> display.append("9"));
        eight.setOnClickListener(v -> display.append("8"));
        seven.setOnClickListener(v -> display.append("7"));
        six.setOnClickListener(v -> display.append("6"));
        five.setOnClickListener(v -> display.append("5"));
        four.setOnClickListener(v -> display.append("4"));
        three.setOnClickListener(v -> display.append("3"));
        two.setOnClickListener(v -> display.append("2"));
        one.setOnClickListener(v -> display.append("1"));
        zero.setOnClickListener(v -> display.append("0"));

        add.setOnClickListener(v -> operation("+"));
        sub.setOnClickListener(v -> operation("-"));
        mul.setOnClickListener(v -> operation("*"));
        div.setOnClickListener(v -> operation("/"));

        Clr.setOnClickListener(v -> display.setText(""));

        eql.setOnClickListener(v -> {
            b = Integer.parseInt(display.getText().toString());

            if (op.equals("+"))
                a = a + b;
            else if (op.equals("-"))
                a = a - b;
            else if (op.equals("*"))
                a = a * b;
            else if (op.equals("/"))
                a = a / b;

            display.setText(String.valueOf(a));
        });
    }

    public void operation(String s) {
        a = Integer.parseInt(display.getText().toString());
        op = s;
        display.setText(s);
    }
}
