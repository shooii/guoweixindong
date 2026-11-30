package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class nu$c implements hn0 {
    public final byte[] a;
    public final nu$b b;

    public nu$c(byte[] bArr, nu$b nu_b) {
        this.a = bArr;
        this.b = nu_b;
    }

    @Override // defpackage.hn0
    public Class a() {
        return this.b.a();
    }

    @Override // defpackage.hn0
    public void d(mx3 mx3Var, hn0$a hn0_a) {
        hn0_a.f(this.b.b(this.a));
    }

    @Override // defpackage.hn0
    public qn0 e() {
        return qn0.LOCAL;
    }

    @Override // defpackage.hn0
    public void b() {
    }

    @Override // defpackage.hn0
    public void cancel() {
    }
}
