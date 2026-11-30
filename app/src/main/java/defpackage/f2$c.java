package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeInfo$CollectionItemInfo;
import android.view.accessibility.AccessibilityNodeInfo$CollectionItemInfo$Builder;
import android.view.accessibility.AccessibilityNodeInfo$ExtraRenderingInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f2$c {
    public static f2$f a(boolean z, int i, int i2, int i3, int i4, boolean z2, String str, String str2) {
        return new f2$f(new AccessibilityNodeInfo$CollectionItemInfo$Builder().setHeading(z).setColumnIndex(i).setRowIndex(i2).setColumnSpan(i3).setRowSpan(i4).setSelected(z2).setRowTitle(str).setColumnTitle(str2).build());
    }

    public static f2 b(AccessibilityNodeInfo accessibilityNodeInfo, int i, int i2) {
        return f2.c0(accessibilityNodeInfo.getChild(i, i2));
    }

    public static String c(Object obj) {
        return ((AccessibilityNodeInfo$CollectionItemInfo) obj).getColumnTitle();
    }

    public static String d(Object obj) {
        return ((AccessibilityNodeInfo$CollectionItemInfo) obj).getRowTitle();
    }

    public static AccessibilityNodeInfo$ExtraRenderingInfo e(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getExtraRenderingInfo();
    }

    public static f2 f(AccessibilityNodeInfo accessibilityNodeInfo, int i) {
        return f2.c0(accessibilityNodeInfo.getParent(i));
    }

    public static String g(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    public static boolean h(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    public static void i(AccessibilityNodeInfo accessibilityNodeInfo, boolean z) {
        accessibilityNodeInfo.setTextSelectable(z);
    }

    public static void j(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        accessibilityNodeInfo.setUniqueId(str);
    }
}
