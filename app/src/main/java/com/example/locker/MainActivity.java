package com.example.locker;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 150, 50, 50);

        TextView info = new TextView(this);
        info.setText("Пароль: 2280");
        info.setTextSize(24);
        
        Button btnOverlay = new Button(this);
        btnOverlay.setText("1. Разрешить поверх окон");

        Button btnAccess = new Button(this);
        btnAccess.setText("2. Включить службу");

        layout.addView(info);
        layout.addView(btnOverlay);
        layout.addView(btnAccess);
        setContentView(layout);

        // Кнопка 1: Запрос разрешения на оверлей (КРИТИЧЕСКИ ВАЖНО)
        btnOverlay.setOnClickListener(v -> {
            if (!Settings.canDrawOverlays(this)) {
                Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + getPackageName()));
                startActivity(intent);
            } else {
                Toast.makeText(this, "Уже разрешено", Toast.LENGTH_SHORT).show();
            }
        });

        // Кнопка 2: Включение службы спец. возможностей
        btnAccess.setOnClickListener(v -> {
            LockerService.password = "2280"; // Жестко задаем пароль
            LockerService.isLocked = true;   // Включаем блокировку сразу
            Intent intent = new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);
            startActivity(intent);
            Toast.makeText(this, "Найди Locker в списке и включи", Toast.LENGTH_LONG).show();
        });
    }
}
