package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class w90 implements Iterable, yh2 {
    public static final w90$a d = new w90$a(null);
    public final char a;
    public final char b;
    public final int c;

    public w90(char c, char c2, int i) {
        if (i == 0) {
            xm5.a("Step must be non-zero.");
            throw null;
        }
        if (i == Integer.MIN_VALUE) {
            xm5.a("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = c;
        this.b = (char) py3.c(c, c2, i);
        this.c = i;
    }

    public final char a() {
        return this.a;
    }

    public final char c() {
        return this.b;
    }

    public u90 d() {
        return new x90(this.a, this.b, this.c);
    }

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return d();
    }
}
