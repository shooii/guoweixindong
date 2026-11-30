package defpackage;

import android.view.accessibility.AccessibilityNodeInfo$CollectionInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f2$e {
    public final Object a;

    public f2$e(Object obj) {
        this.a = obj;
    }

    public static f2$e a(int i, int i2, boolean z, int i3) {
        return new f2$e(AccessibilityNodeInfo$CollectionInfo.obtain(i, i2, z, i3));
    }
}
