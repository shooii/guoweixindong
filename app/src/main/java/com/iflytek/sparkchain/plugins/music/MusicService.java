package com.iflytek.sparkchain.plugins.music;

import android.accessibilityservice.AccessibilityService;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import defpackage.ej5;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class MusicService extends AccessibilityService {
    private final String a = "SparkChain";

    public static boolean a(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return false;
        }
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.performAction(16);
            return true;
        }
        AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent();
        if (parent == null) {
            return false;
        }
        boolean zA = a(parent);
        parent.recycle();
        return zA;
    }

    public void b(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence text = accessibilityNodeInfo.getText();
        if (text == null) {
            text = "";
        }
        Bundle bundle = new Bundle();
        bundle.putInt("ACTION_ARGUMENT_SELECTION_START_INT", 0);
        bundle.putInt("ACTION_ARGUMENT_SELECTION_END_INT", text.length());
        accessibilityNodeInfo.performAction(1);
        accessibilityNodeInfo.performAction(131072, bundle);
        accessibilityNodeInfo.performAction(32768);
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        CharSequence packageName = accessibilityEvent.getPackageName();
        if (32 == accessibilityEvent.getEventType() && !TextUtils.isEmpty(packageName)) {
            Objects.toString(packageName);
            if ("com.netease.cloudmusic".equals(packageName.toString())) {
                accessibilityEvent.toString();
                AccessibilityNodeInfo accessibilityNodeInfoA = ej5.a(this, "com.netease.cloudmusic:id/searchBar", "", "");
                if (accessibilityNodeInfoA != null) {
                    a(accessibilityNodeInfoA);
                    accessibilityNodeInfoA.recycle();
                }
                AccessibilityNodeInfo accessibilityNodeInfoA2 = ej5.a(this, "com.netease.cloudmusic:id/search_src_text", "", "");
                if (accessibilityNodeInfoA2 != null) {
                    b(accessibilityNodeInfoA2);
                    AccessibilityNodeInfo accessibilityNodeInfoA3 = ej5.a(this, "com.netease.cloudmusic:id/toSearch", "", "");
                    if (accessibilityNodeInfoA3 != null) {
                        if (a(accessibilityNodeInfoA3)) {
                            try {
                                Thread.sleep(3000L);
                                AccessibilityNodeInfo accessibilityNodeInfoA4 = ej5.a(this, "com.netease.cloudmusic:id/actionView", "", "");
                                if (accessibilityNodeInfoA4 != null) {
                                    a(accessibilityNodeInfoA4);
                                    accessibilityNodeInfoA4.recycle();
                                }
                            } catch (InterruptedException e) {
                                t42.a(e);
                                return;
                            }
                        }
                        accessibilityNodeInfoA3.recycle();
                    }
                    accessibilityNodeInfoA2.recycle();
                }
            }
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
        Log.e("SparkChain", "MusicService Interrupted");
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onServiceConnected() {
        super.onServiceConnected();
        Log.e("SparkChain", "MusicService Connected");
    }
}
