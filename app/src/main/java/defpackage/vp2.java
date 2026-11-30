package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vp2 extends rp2 implements rw2 {
    public rw2$a e;

    public vp2(long j) {
        super(j);
    }

    @Override // defpackage.rw2
    public void a(int i) {
        if (i >= 40) {
            b();
        } else if (i >= 20 || i == 15) {
            m(h() / 2);
        }
    }

    @Override // defpackage.rw2
    public /* bridge */ /* synthetic */ u64 c(fi2 fi2Var, u64 u64Var) {
        return (u64) super.k(fi2Var, u64Var);
    }

    @Override // defpackage.rw2
    public void d(rw2$a rw2_a) {
        this.e = rw2_a;
    }

    @Override // defpackage.rw2
    public /* bridge */ /* synthetic */ u64 e(fi2 fi2Var) {
        return (u64) super.l(fi2Var);
    }

    @Override // defpackage.rp2
    public /* bridge */ /* synthetic */ int i(Object obj) {
        return n((u64) obj);
    }

    @Override // defpackage.rp2
    public /* bridge */ /* synthetic */ void j(Object obj, Object obj2) {
        o((fi2) obj, (u64) obj2);
    }

    public int n(u64 u64Var) {
        return u64Var == null ? super.i(null) : u64Var.m();
    }

    public void o(fi2 fi2Var, u64 u64Var) {
        rw2$a rw2_a = this.e;
        if (rw2_a == null || u64Var == null) {
            return;
        }
        rw2_a.d(u64Var);
    }
}
