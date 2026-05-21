package com.example.a18practica;

import java.util.ArrayList;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.Toast;

public class task_54 extends Activity {

    ArrayList<Product> products = new ArrayList<Product>();
    BoxAdapter boxAdapter;

    /** Called when the activity is first created. */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task54);

        // создаем адаптер
        fillData();
        boxAdapter = new BoxAdapter(this, products);

        // настраиваем список
        ListView lvMain = (ListView) findViewById(R.id.lvMain);
        lvMain.setAdapter(boxAdapter);
    }

    // генерируем данные для адаптера
    void fillData() {
        for (int i = 1; i <= 20; i++) {
            products.add(new Product("Product " + i, i * 1000,
                    R.drawable.ic_launcher_foreground, false));
        }
    }

    // выводим информацию о корзине
    public void showResult(View v) {
        String result = "Товары в корзине:";
        int count = 0;

        for (Product p : boxAdapter.getBox()) {
            if (p.box) {
                result += "\n• " + p.name;
                count++;
            }
        }

        if (count == 0) {
            Toast.makeText(this, "Корзина пуста", Toast.LENGTH_SHORT).show();
            return;
        }

        result += "\n\nВсего товаров: " + count;

        // Создаем диалог
        new AlertDialog.Builder(this)
                .setTitle("Корзина")
                .setMessage(result)
                .setPositiveButton("OK", null)
                .setNegativeButton("Очистить корзину", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // Очищаем корзину
                        for (Product p : boxAdapter.getBox()) {
                            p.box = false;
                        }
                        boxAdapter.notifyDataSetChanged();
                        Toast.makeText(task_54.this, "Корзина очищена", Toast.LENGTH_SHORT).show();
                    }
                })
                .show();
    }
}