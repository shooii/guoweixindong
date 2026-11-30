package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class kb6 extends ib6 implements af6 {
    public kb6(mb6 mb6Var) {
        super(mb6Var);
    }

    @Override // defpackage.ib6, defpackage.ue6
    public final /* bridge */ /* synthetic */ xe6 T() {
        return n();
    }

    @Override // defpackage.ib6
    public final /* bridge */ /* synthetic */ tb6 k() {
        return n();
    }

    @Override // defpackage.ib6
    public final void m() {
        super.m();
        if (((mb6) this.b).zzb != sa6.d()) {
            mb6 mb6Var = (mb6) this.b;
            mb6Var.zzb = mb6Var.zzb.c();
        }
    }

    public final mb6 n() {
        boolean zB = ((mb6) this.b).B();
        tb6 tb6Var = this.b;
        if (!zB) {
            return (mb6) tb6Var;
        }
        ((mb6) tb6Var).zzb.g();
        return (mb6) super.k();
    }
}
