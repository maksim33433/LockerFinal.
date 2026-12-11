package com.example.locker;

import android.app.Activity;
import android.os.Bundle;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

public class LockerActivity extends Activity {
    public static boolean isShowing = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        isShowing = true;

        setShowWhenLocked(true);
        setTurnScreenOn(true);
        
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON,
                             WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(0xFF000000);
        layout.setPadding(60, 200, 60, 60);

        EditText input = new EditText(this);
        input.setHint("Введи пароль");
        input.setTextColor(0xFFFFFFFF);
        input.setHintTextColor(0xFFAAAAAA);

        Button btn = new Button(this);
        btn.setText("Разблокировать");

        layout.addView(input);
        layout.addView(btn);
        setContentView(layout);

        btn.setOnClickListener(v -> {
            if (input.getText().toString().equals(LockerService.password)) {
                isShowing = false;
                finish();
            } else {
                input.setText("");
                Toast.makeText(this, "Неверный пароль", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onBackPressed() {
        // блокируем кнопку назад
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        isShowing = false;
    }
}
