package defpackage;

import android.app.Notification$Action$Builder;
import android.app.Notification$BubbleMetadata;
import android.app.Notification$Builder;
import android.content.LocusId;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i53$g {
    public static Notification$Builder a(Notification$Builder notification$Builder, boolean z) {
        return notification$Builder.setAllowSystemGeneratedContextualActions(z);
    }

    public static Notification$Builder b(Notification$Builder notification$Builder, Notification$BubbleMetadata notification$BubbleMetadata) {
        return notification$Builder.setBubbleMetadata(notification$BubbleMetadata);
    }

    public static Notification$Action$Builder c(Notification$Action$Builder notification$Action$Builder, boolean z) {
        return notification$Action$Builder.setContextual(z);
    }

    public static Notification$Builder d(Notification$Builder notification$Builder, Object obj) {
        return notification$Builder.setLocusId((LocusId) obj);
    }
}
