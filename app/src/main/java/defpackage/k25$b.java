package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class k25$b {
    public static final k25$b d = new k25$b$a().d();
    public static final String e = f85.A0(1);
    public static final String f = f85.A0(2);
    public static final String g = f85.A0(3);
    public final int a;
    public final boolean b;
    public final boolean c;

    public k25$b(k25$b$a k25_b_a) {
        this.a = k25$b$a.a(k25_b_a);
        this.b = k25$b$a.b(k25_b_a);
        this.c = k25$b$a.c(k25_b_a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k25$b.class == obj.getClass()) {
            k25$b k25_b = (k25$b) obj;
            if (this.a == k25_b.a && this.b == k25_b.b && this.c == k25_b.c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }

    public /* synthetic */ k25$b(k25$b$a k25_b_a, k25$a k25_a) {
        this(k25_b_a);
    }
}
