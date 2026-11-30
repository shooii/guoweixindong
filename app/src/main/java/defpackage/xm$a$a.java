package defpackage;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xm$a$a {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    public static /* synthetic */ void a(xm$a$a$a xm_a_a_a, int i, long j, long j2) {
        xm$a$a$a.a(xm_a_a_a).G(i, j, j2);
    }

    public void b(Handler handler, xm$a xm_a) {
        fw3.n(handler);
        fw3.n(xm_a);
        d(xm_a);
        this.a.add(new xm$a$a$a(handler, xm_a));
    }

    public void c(int i, long j, long j2) {
        int i2;
        long j3;
        long j4;
        for (xm$a$a$a xm_a_a_a : this.a) {
            if (xm$a$a$a.b(xm_a_a_a)) {
                i2 = i;
                j3 = j;
                j4 = j2;
            } else {
                i2 = i;
                j3 = j;
                j4 = j2;
                xm$a$a$a.c(xm_a_a_a).post(new wm(xm_a_a_a, i2, j3, j4));
            }
            i = i2;
            j = j3;
            j2 = j4;
        }
    }

    public void d(xm$a xm_a) {
        for (xm$a$a$a xm_a_a_a : this.a) {
            if (xm$a$a$a.a(xm_a_a_a) == xm_a) {
                xm_a_a_a.d();
                this.a.remove(xm_a_a_a);
            }
        }
    }
}
