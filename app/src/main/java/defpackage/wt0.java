package defpackage;

import java.io.FileNotFoundException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wt0 implements nm2 {
    public final int a;

    public wt0(int i) {
        this.a = i;
    }

    @Override // defpackage.nm2
    public long a(nm2$a nm2_a) {
        if (d(nm2_a.c)) {
            return -9223372036854775807L;
        }
        return Math.min((nm2_a.d - 1) * 1000, 5000);
    }

    @Override // defpackage.nm2
    public int b(int i) {
        int i2 = this.a;
        if (i2 == -1) {
            return i == 7 ? 6 : 3;
        }
        return i2;
    }

    public final boolean d(Throwable th) {
        while (th != null) {
            if (e(th)) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public final boolean e(Throwable th) {
        if ((th instanceof rp3) || (th instanceof FileNotFoundException) || (th instanceof e42) || (th instanceof sm2$h)) {
            return true;
        }
        return (th instanceof rn0) && ((rn0) th).reason == 2008;
    }

    public wt0() {
        this(-1);
    }
}
