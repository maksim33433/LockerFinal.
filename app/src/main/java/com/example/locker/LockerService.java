package com.example.locker;

import android.accessibilityservice.AccessibilityService;
import android.content.Intent;
import android.view.accessibility.AccessibilityEvent;

public class LockerService extends AccessibilityService {
    public static String password = "12345";

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event.getEventType() == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            String packageName = event.getPackageName() != null ? event.getPackageName().toString() : "";
            if (!packageName.equals(getPackageName()) && !packageName.equals("com.android.systemui")) {
                showLock();
            }
        }
    }

    private void showLock() {
        if (LockerActivity.isShowing) return;
        Intent intent = new Intent(this, LockerActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
    }

    @Override
    public void onInterrupt() {}
}
