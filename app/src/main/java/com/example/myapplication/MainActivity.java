package com.example.myapplication;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Button button1, button2, button3, button4;
    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }
    public void onClick1(View v) {
        Toast.makeText(MainActivity.this, "Кнопка номер 1 нажата", Toast.LENGTH_SHORT).show();
    }
    public void onClick2(View v) {
        Toast.makeText(MainActivity.this, "Кнопка номер 2 нажата", Toast.LENGTH_LONG).show();
    }
    public void onClick3(View v) {
        showDialogButton3();
    }
    public void onClick4(View v) {
        final String[] items = {"Мухомор", "Бледная поганка", "Опенок", "Подосиновик", "Подберезовик"};
        final boolean[] selectedItems = {false, false, false, false, false}; // Теперь длина 5

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Выберите варианты")
                .setMultiChoiceItems(items, selectedItems, new DialogInterface.OnMultiChoiceClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which, boolean isChecked) {
                        selectedItems[which] = isChecked;
                    }
                })
                .setPositiveButton("Готово", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                        if (selectedItems[0] && selectedItems[1]
                                && !selectedItems[2] && !selectedItems[3] && !selectedItems[4]) {
                            Toast.makeText(MainActivity.this, "Все верно", Toast.LENGTH_SHORT).show();



                        } else {
                            findViewById(R.id.button1).setVisibility(View.GONE);
                            findViewById(R.id.button2).setVisibility(View.GONE);
                            findViewById(R.id.button3).setVisibility(View.GONE);
                            findViewById(R.id.button4).setVisibility(View.GONE);
                            }}
                })
                .show();
    }

    public void colorChanger(){
        findViewById(R.id.button1).setBackgroundColor(Color.RED);
        findViewById(R.id.button2).setBackgroundColor(Color.RED);
        findViewById(R.id.button3).setBackgroundColor(Color.RED);
        findViewById(R.id.button4).setBackgroundColor(Color.RED);
    }

    private void showDialogButton3() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Кнопка 3")
                .setIcon(R.drawable.test_icon)
                .setMessage("Пример текста диалогового окна")
                .setPositiveButton("Да", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                        colorChanger();
                        dialog.dismiss();


                    }
                })
                .setNegativeButton("Отмена", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                        Toast.makeText(MainActivity.this, "Диалог закрыт", Toast.LENGTH_SHORT).show();
                    }

                });
        builder.create().show();
    }
}