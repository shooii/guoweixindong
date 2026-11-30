package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fc0$a implements kb4 {
    public final kb4 a;
    public boolean b;
    public final /* synthetic */ fc0 c;

    public fc0$a(fc0 fc0Var, kb4 kb4Var) {
        this.c = fc0Var;
        this.a = kb4Var;
    }

    @Override // defpackage.kb4
    public void a() {
        this.a.a();
    }

    @Override // defpackage.kb4
    public int b(bs1 bs1Var, ip0 ip0Var, int i) {
        if (this.c.m()) {
            return -3;
        }
        if (this.b) {
            ip0Var.n(4);
            return -4;
        }
        long jR = this.c.r();
        int iB = this.a.b(bs1Var, ip0Var, i);
        if (iB == -5) {
            zr1 zr1Var = (zr1) fw3.n(bs1Var.b);
            int i2 = zr1Var.J;
            if (i2 != 0 || zr1Var.K != 0) {
                fc0 fc0Var = this.c;
                if (fc0Var.f != 0) {
                    i2 = 0;
                }
                bs1Var.b = zr1Var.b().d0(i2).e0(fc0Var.g == Long.MIN_VALUE ? zr1Var.K : 0).P();
            }
            return -5;
        }
        long j = this.c.g;
        if (j == Long.MIN_VALUE || ((iB != -4 || ip0Var.f < j) && !(iB == -3 && jR == Long.MIN_VALUE && !ip0Var.e))) {
            return iB;
        }
        ip0Var.f();
        ip0Var.n(4);
        this.b = true;
        return -4;
    }

    @Override // defpackage.kb4
    public int c(long j) {
        if (this.c.m()) {
            return -3;
        }
        return this.a.c(j);
    }

    public void d() {
        this.b = false;
    }

    @Override // defpackage.kb4
    public boolean isReady() {
        return !this.c.m() && this.a.isReady();
    }
}
