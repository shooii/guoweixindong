package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l81$d {
    public final m81 a;
    public final y64 b;
    public final /* synthetic */ l81 c;

    public l81$d(l81 l81Var, y64 y64Var, m81 m81Var) {
        this.c = l81Var;
        this.b = y64Var;
        this.a = m81Var;
    }

    public void a() {
        synchronized (this.c) {
            this.a.r(this.b);
        }
    }
}
