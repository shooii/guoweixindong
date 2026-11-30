package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class jg5$b {
    public static final Comparator c = new kg5();
    public final jg5$c a;
    public final int b;

    public jg5$b(jg5$c jg5_c, int i) {
        this.a = jg5_c;
        this.b = i;
    }

    public static /* synthetic */ int a(jg5$b jg5_b, jg5$b jg5_b2) {
        return Integer.compare(jg5_b.a.b, jg5_b2.a.b);
    }

    public static /* synthetic */ Comparator b() {
        return c;
    }

    public static /* synthetic */ jg5$c c(jg5$b jg5_b) {
        return jg5_b.a;
    }

    public static /* synthetic */ int d(jg5$b jg5_b) {
        return jg5_b.b;
    }

    public /* synthetic */ jg5$b(jg5$c jg5_c, int i, jg5$a jg5_a) {
        this(jg5_c, i);
    }
}
