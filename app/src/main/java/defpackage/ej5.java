package defpackage;

import android.accessibilityservice.AccessibilityService;
import android.text.TextUtils;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class ej5 {
    public static AccessibilityNodeInfo a(AccessibilityService accessibilityService, String str, String str2, String str3) {
        AccessibilityNodeInfo rootInActiveWindow;
        if ((!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str3)) && (rootInActiveWindow = accessibilityService.getRootInActiveWindow()) != null) {
            for (AccessibilityNodeInfo accessibilityNodeInfo : rootInActiveWindow.findAccessibilityNodeInfosByViewId(str)) {
                String string = TextUtils.isEmpty(accessibilityNodeInfo.getText()) ? "" : accessibilityNodeInfo.getText().toString();
                String string2 = TextUtils.isEmpty(accessibilityNodeInfo.getContentDescription()) ? "" : accessibilityNodeInfo.getContentDescription().toString();
                Log.w("SparkChain", "nText: " + string + " nDesc: " + string2 + " name: " + accessibilityNodeInfo.getViewIdResourceName());
                if (TextUtils.isEmpty(string2)) {
                    if (str3.equals(string2)) {
                        return accessibilityNodeInfo;
                    }
                } else if (str2.equals(string)) {
                    return accessibilityNodeInfo;
                }
            }
        }
        return null;
    }
}
