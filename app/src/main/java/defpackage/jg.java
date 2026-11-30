package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jg {
    public static final jg d = new jg$b().d();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public jg(jg$b jg_b) {
        this.a = jg$b.a(jg_b);
        this.b = jg$b.b(jg_b);
        this.c = jg$b.c(jg_b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jg.class == obj.getClass()) {
            jg jgVar = (jg) obj;
            if (this.a == jgVar.a && this.b == jgVar.b && this.c == jgVar.c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.b ? 1 : 0) << 1) + (this.c ? 1 : 0);
    }

    public /* synthetic */ jg(jg$b jg_b, jg$a jg_a) {
        this(jg_b);
    }
}
