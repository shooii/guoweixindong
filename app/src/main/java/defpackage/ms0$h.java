package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ms0$h implements og {
    public final ng[] a;
    public final rh4 b;
    public final zj4 c;

    public ms0$h(ng[] ngVarArr, rh4 rh4Var, zj4 zj4Var) {
        ng[] ngVarArr2 = new ng[ngVarArr.length + 2];
        this.a = ngVarArr2;
        System.arraycopy(ngVarArr, 0, ngVarArr2, 0, ngVarArr.length);
        this.b = rh4Var;
        this.c = zj4Var;
        ngVarArr2[ngVarArr.length] = rh4Var;
        ngVarArr2[ngVarArr.length + 1] = zj4Var;
    }

    @Override // defpackage.og
    public zt3 a(zt3 zt3Var) {
        this.c.l(zt3Var.a);
        this.c.k(zt3Var.b);
        return zt3Var;
    }

    @Override // defpackage.og
    public long b(long j) {
        return this.c.isActive() ? this.c.b(j) : j;
    }

    @Override // defpackage.og
    public ng[] c() {
        return this.a;
    }

    @Override // defpackage.og
    public long d() {
        return this.b.w();
    }

    @Override // defpackage.og
    public boolean e(boolean z) {
        this.b.F(z);
        return z;
    }

    public ms0$h(ng... ngVarArr) {
        this(ngVarArr, new rh4(), new zj4());
    }
}
