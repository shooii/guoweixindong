package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class y23$b {
    public final Class a;
    public final Class b;
    public final i03 c;

    public y23$b(Class cls, Class cls2, i03 i03Var) {
        this.a = cls;
        this.b = cls2;
        this.c = i03Var;
    }

    public boolean a(Class cls) {
        return this.a.isAssignableFrom(cls);
    }

    public boolean b(Class cls, Class cls2) {
        return a(cls) && this.b.isAssignableFrom(cls2);
    }
}
