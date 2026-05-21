package com.example.a18practica;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btn49 = findViewById(R.id.button);
        Button btn48 = findViewById(R.id.button48);
        Button btn50 = findViewById(R.id.but50);
        Button btn51 = findViewById(R.id.but51);
        Button btn52 = findViewById(R.id.but52);
        Button btn53 = findViewById(R.id.but53);
        Button btn54 = findViewById(R.id.but54);



        btn48.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, task_48.class);
            startActivity(intent);

        });

        btn49.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, task_49.class);
            startActivity(intent);

        });

        btn50.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, task_50.class);
            startActivity(intent);

        });

        btn51.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, task_51.class);
            startActivity(intent);

        });

        btn52.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, task_52.class);
            startActivity(intent);

        });

        btn53.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, task_53.class);
            startActivity(intent);

        });

        btn54.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, task_54.class);
            startActivity(intent);

        });
    }

}