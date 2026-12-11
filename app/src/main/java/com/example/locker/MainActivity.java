package com.example.locker;

import android.app.Activity;
import android.content.Intent;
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
        LockerService.isLocked = true;

        setShowWhenLocked(true);
        setTurnScreenOn(true);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE); 

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(0xFF000000);
        layout.setPadding(60, 200, 60, 60);

        EditText input = new EditText(this);
        input.setHint("Введи пароль 2280");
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
                LockerService.isLocked = false;
                finish();
            } else {
                input.setText("");
                Toast.makeText(this, "Неверный пароль", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onBackPressed() {}

    @Override
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        if (LockerService.isLocked) {
            Intent intent = new Intent(this, LockerActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        isShowing = false;
    }
}
