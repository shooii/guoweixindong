package defpackage;

import android.util.Rational;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vb5$a {
    public final Rational b;
    public final int c;
    public int a = 1;
    public int d = 0;

    public vb5$a(Rational rational, int i) {
        this.b = rational;
        this.c = i;
    }

    public vb5 a() {
        hw3.h(this.b, "The crop aspect ratio must be set.");
        return new vb5(this.a, this.b, this.c, this.d);
    }

    public vb5$a b(int i) {
        this.d = i;
        return this;
    }

    public vb5$a c(int i) {
        this.a = i;
        return this;
    }
}
