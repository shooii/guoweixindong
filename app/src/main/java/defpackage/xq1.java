package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xq1 {
    public final List a;
    public final List b;
    public final List c;
    public final long d;

    public xq1(xq1$a xq1_a) {
        this.a = Collections.unmodifiableList(xq1_a.a);
        this.b = Collections.unmodifiableList(xq1_a.b);
        this.c = Collections.unmodifiableList(xq1_a.c);
        this.d = xq1_a.d;
    }

    public long a() {
        return this.d;
    }

    public List b() {
        return this.b;
    }

    public List c() {
        return this.a;
    }

    public List d() {
        return this.c;
    }

    public boolean e() {
        return this.d > 0;
    }
}
