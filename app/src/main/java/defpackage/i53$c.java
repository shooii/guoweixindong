package defpackage;

import android.app.Notification$Action$Builder;
import android.app.Notification$Builder;
import android.app.PendingIntent;
import android.graphics.drawable.Icon;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i53$c {
    public static Notification$Action$Builder a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
        return new Notification$Action$Builder(icon, charSequence, pendingIntent);
    }

    public static Notification$Builder b(Notification$Builder notification$Builder, Icon icon) {
        return notification$Builder.setLargeIcon(icon);
    }

    public static Notification$Builder c(Notification$Builder notification$Builder, Object obj) {
        return notification$Builder.setSmallIcon((Icon) obj);
    }
}
