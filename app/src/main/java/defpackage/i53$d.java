package defpackage;

import android.app.Notification$Action$Builder;
import android.app.Notification$Builder;
import android.widget.RemoteViews;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i53$d {
    public static Notification$Action$Builder a(Notification$Action$Builder notification$Action$Builder, boolean z) {
        return notification$Action$Builder.setAllowGeneratedReplies(z);
    }

    public static Notification$Builder b(Notification$Builder notification$Builder, RemoteViews remoteViews) {
        return notification$Builder.setCustomBigContentView(remoteViews);
    }

    public static Notification$Builder c(Notification$Builder notification$Builder, RemoteViews remoteViews) {
        return notification$Builder.setCustomContentView(remoteViews);
    }

    public static Notification$Builder d(Notification$Builder notification$Builder, RemoteViews remoteViews) {
        return notification$Builder.setCustomHeadsUpContentView(remoteViews);
    }

    public static Notification$Builder e(Notification$Builder notification$Builder, CharSequence[] charSequenceArr) {
        return notification$Builder.setRemoteInputHistory(charSequenceArr);
    }
}
