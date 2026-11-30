package defpackage;

import android.app.Notification;
import android.app.Notification$Action;
import android.app.Notification$Action$Builder;
import android.app.Notification$Builder;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i53$a {
    public static Notification$Builder a(Notification$Builder notification$Builder, Notification$Action notification$Action) {
        return notification$Builder.addAction(notification$Action);
    }

    public static Notification$Action$Builder b(Notification$Action$Builder notification$Action$Builder, Bundle bundle) {
        return notification$Action$Builder.addExtras(bundle);
    }

    public static Notification$Action$Builder c(Notification$Action$Builder notification$Action$Builder, RemoteInput remoteInput) {
        return notification$Action$Builder.addRemoteInput(remoteInput);
    }

    public static Notification$Action d(Notification$Action$Builder notification$Action$Builder) {
        return notification$Action$Builder.build();
    }

    public static Notification$Action$Builder e(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        return new Notification$Action$Builder(i, charSequence, pendingIntent);
    }

    public static String f(Notification notification) {
        return notification.getGroup();
    }

    public static Notification$Builder g(Notification$Builder notification$Builder, String str) {
        return notification$Builder.setGroup(str);
    }

    public static Notification$Builder h(Notification$Builder notification$Builder, boolean z) {
        return notification$Builder.setGroupSummary(z);
    }

    public static Notification$Builder i(Notification$Builder notification$Builder, boolean z) {
        return notification$Builder.setLocalOnly(z);
    }

    public static Notification$Builder j(Notification$Builder notification$Builder, String str) {
        return notification$Builder.setSortKey(str);
    }
}
