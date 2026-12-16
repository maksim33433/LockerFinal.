package com.example.locker;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class ScreenReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction() != null &&
                (intent.getAction().equals(Intent.ACTION_SCREEN_ON) ||
                 intent.getAction().equals(Intent.ACTION_USER_PRESENT))) {
            if (LockerService.isLocked && LockerService.instance != null) {
                LockerService.instance.showLockNow();
            }
        }
    }
}
