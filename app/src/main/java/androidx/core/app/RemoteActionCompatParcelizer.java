package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.c95;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(c95 c95Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.a = (IconCompat) c95Var.v(remoteActionCompat.a, 1);
        remoteActionCompat.b = c95Var.l(remoteActionCompat.b, 2);
        remoteActionCompat.c = c95Var.l(remoteActionCompat.c, 3);
        remoteActionCompat.d = (PendingIntent) c95Var.r(remoteActionCompat.d, 4);
        remoteActionCompat.e = c95Var.h(remoteActionCompat.e, 5);
        remoteActionCompat.f = c95Var.h(remoteActionCompat.f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, c95 c95Var) {
        c95Var.x(false, false);
        c95Var.M(remoteActionCompat.a, 1);
        c95Var.D(remoteActionCompat.b, 2);
        c95Var.D(remoteActionCompat.c, 3);
        c95Var.H(remoteActionCompat.d, 4);
        c95Var.z(remoteActionCompat.e, 5);
        c95Var.z(remoteActionCompat.f, 6);
    }
}
