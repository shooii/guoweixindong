package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class au2$b implements ga5$b {
    public final /* synthetic */ jt2 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ au2 d;

    public au2$b(au2 au2Var, jt2 jt2Var, int i, long j) {
        this.d = au2Var;
        this.a = jt2Var;
        this.b = i;
        this.c = j;
    }

    @Override // defpackage.ga5$b
    public void a(long j) {
        au2.r2(this.d, this.a, this.b, this.c, j);
    }

    @Override // defpackage.ga5$b
    public void b() {
        this.d.C2(this.a, this.b, this.c);
    }
}
