package com.example.locker;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 150, 50, 50);

        EditText input = new EditText(this);
        input.setHint("Введи пароль для блокировки");
        Button btn = new Button(this);
        btn.setText("Включить блокировку");

        layout.addView(input);
        layout.addView(btn);
        setContentView(layout);

        btn.setOnClickListener(v -> {
            if (!input.getText().toString().isEmpty()) {
                LockerService.password = input.getText().toString();
                Intent intent = new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);
                startActivity(intent);
                Toast.makeText(this, "Включи Locker в списке служб", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Пароль не может быть пустым", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
