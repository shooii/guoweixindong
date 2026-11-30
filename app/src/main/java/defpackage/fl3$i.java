package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fl3$i implements c70 {
    public final el3 a;
    public final /* synthetic */ fl3 b;

    public fl3$i(fl3 fl3Var, el3 el3Var) {
        el3Var.getClass();
        this.b = fl3Var;
        this.a = el3Var;
    }

    @Override // defpackage.c70
    public void cancel() {
        fl3.b(this.b).remove(this.a);
        if (nc2.a(fl3.a(this.b), this.a)) {
            this.a.c();
            fl3.f(this.b, null);
        }
        this.a.i(this);
        ev1 ev1VarB = this.a.b();
        if (ev1VarB != null) {
            ev1VarB.invoke();
        }
        this.a.k(null);
    }
}
