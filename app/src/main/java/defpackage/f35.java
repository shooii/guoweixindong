package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class f35 implements Cloneable {
    public c35 a = z43.b();

    public final f35 a() {
        try {
            return (f35) super.clone();
        } catch (CloneNotSupportedException e) {
            t42.a(e);
            return null;
        }
    }

    public final c35 b() {
        return this.a;
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return a();
    }

    public boolean equals(Object obj) {
        if (obj instanceof f35) {
            return b85.c(this.a, ((f35) obj).a);
        }
        return false;
    }

    public int hashCode() {
        c35 c35Var = this.a;
        if (c35Var != null) {
            return c35Var.hashCode();
        }
        return 0;
    }
}
