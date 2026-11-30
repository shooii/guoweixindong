package defpackage;

import android.app.Notification$Builder;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i53$e {
    public static Notification$Builder a(Context context, String str) {
        return new Notification$Builder(context, str);
    }

    public static Notification$Builder b(Notification$Builder notification$Builder, int i) {
        return notification$Builder.setBadgeIconType(i);
    }

    public static Notification$Builder c(Notification$Builder notification$Builder, boolean z) {
        return notification$Builder.setColorized(z);
    }

    public static Notification$Builder d(Notification$Builder notification$Builder, int i) {
        return notification$Builder.setGroupAlertBehavior(i);
    }

    public static Notification$Builder e(Notification$Builder notification$Builder, CharSequence charSequence) {
        return notification$Builder.setSettingsText(charSequence);
    }

    public static Notification$Builder f(Notification$Builder notification$Builder, String str) {
        return notification$Builder.setShortcutId(str);
    }

    public static Notification$Builder g(Notification$Builder notification$Builder, long j) {
        return notification$Builder.setTimeoutAfter(j);
    }
}
