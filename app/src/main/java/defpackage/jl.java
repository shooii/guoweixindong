package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jl implements nd1 {
    public final op3 a = new op3(4);
    public final si4 b = new si4(-1, -1, "image/avif");

    @Override // defpackage.nd1
    public void a(long j, long j2) {
        this.b.a(j, j2);
    }

    @Override // defpackage.nd1
    public int b(od1 od1Var, xv3 xv3Var) {
        return this.b.b(od1Var, xv3Var);
    }

    @Override // defpackage.nd1
    public boolean c(od1 od1Var) {
        od1Var.k(4);
        return g(od1Var, 1718909296) && g(od1Var, 1635150182);
    }

    @Override // defpackage.nd1
    public void f(pd1 pd1Var) {
        this.b.f(pd1Var);
    }

    public final boolean g(od1 od1Var, int i) {
        this.a.b0(4);
        od1Var.o(this.a.f(), 0, 4);
        return this.a.S() == ((long) i);
    }

    @Override // defpackage.nd1
    public void release() {
    }
}
