package androidx.media3.exoplayer;

import defpackage.xt3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i$e {
    public boolean a;
    public xt3 b;
    public int c;
    public boolean d;
    public int e;

    public i$e(xt3 xt3Var) {
        this.b = xt3Var;
    }

    public static /* synthetic */ boolean a(i$e i_e) {
        return i_e.a;
    }

    public void b(int i) {
        this.a |= i > 0;
        this.c += i;
    }

    public void c(xt3 xt3Var) {
        this.a |= this.b != xt3Var;
        this.b = xt3Var;
    }

    public void d(int i) {
        if (this.d && this.e != 5) {
            fw3.d(i == 5);
            return;
        }
        this.a = true;
        this.d = true;
        this.e = i;
    }
}
