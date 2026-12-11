package com.example.locker;

import android.app.Activity;
import android.os.Bundle;

public class LockerActivity extends Activity {
    public static boolean isShowing = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        finish(); // Сразу закрываемся, так как теперь работает оверлей в службе
    }
}
