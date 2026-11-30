package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zz1 implements nd1 {
    public final nd1 a;
    public final boolean b;

    public zz1(int i) {
        boolean z = (i & 1) != 0;
        this.b = z;
        if (z) {
            this.a = new si4(-1, -1, "image/heif");
        } else {
            this.a = new yz1();
        }
    }

    @Override // defpackage.nd1
    public void a(long j, long j2) {
        this.a.a(j, j2);
    }

    @Override // defpackage.nd1
    public int b(od1 od1Var, xv3 xv3Var) {
        return this.a.b(od1Var, xv3Var);
    }

    @Override // defpackage.nd1
    public boolean c(od1 od1Var) {
        return this.b ? a02.a(od1Var, false) : this.a.c(od1Var);
    }

    @Override // defpackage.nd1
    public void f(pd1 pd1Var) {
        this.a.f(pd1Var);
    }

    @Override // defpackage.nd1
    public void release() {
        this.a.release();
    }
}
