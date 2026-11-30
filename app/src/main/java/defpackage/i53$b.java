package defpackage;

import android.app.Notification;
import android.app.Notification$Builder;
import android.media.AudioAttributes;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i53$b {
    public static Notification$Builder a(Notification$Builder notification$Builder, String str) {
        return notification$Builder.addPerson(str);
    }

    public static Notification$Builder b(Notification$Builder notification$Builder, String str) {
        return notification$Builder.setCategory(str);
    }

    public static Notification$Builder c(Notification$Builder notification$Builder, int i) {
        return notification$Builder.setColor(i);
    }

    public static Notification$Builder d(Notification$Builder notification$Builder, Notification notification) {
        return notification$Builder.setPublicVersion(notification);
    }

    public static Notification$Builder e(Notification$Builder notification$Builder, Uri uri, Object obj) {
        return notification$Builder.setSound(uri, (AudioAttributes) obj);
    }

    public static Notification$Builder f(Notification$Builder notification$Builder, int i) {
        return notification$Builder.setVisibility(i);
    }
}
