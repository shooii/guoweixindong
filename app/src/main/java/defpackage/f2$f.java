package defpackage;

import android.view.accessibility.AccessibilityNodeInfo$CollectionItemInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f2$f {
    public final Object a;

    public f2$f(Object obj) {
        this.a = obj;
    }

    public static f2$f a(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        return new f2$f(AccessibilityNodeInfo$CollectionItemInfo.obtain(i, i2, i3, i4, z, z2));
    }
}
