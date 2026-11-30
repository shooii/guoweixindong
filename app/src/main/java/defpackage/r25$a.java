package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class r25$a {
    public final Class a;
    public final Class b;
    public final i74 c;

    public r25$a(Class cls, Class cls2, i74 i74Var) {
        this.a = cls;
        this.b = cls2;
        this.c = i74Var;
    }

    public boolean a(Class cls, Class cls2) {
        return this.a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.b);
    }
}
