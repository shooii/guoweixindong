package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ob6 implements pa6 {
    public final int a;
    public final uk6 b;

    public ob6(zb6 zb6Var, int i, uk6 uk6Var, boolean z, boolean z2) {
        this.a = i;
        this.b = uk6Var;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.a - ((ob6) obj).a;
    }

    @Override // defpackage.pa6
    public final uk6 o() {
        return this.b;
    }

    @Override // defpackage.pa6
    public final boolean p() {
        return false;
    }

    @Override // defpackage.pa6
    public final xk6 q() {
        return this.b.zza();
    }

    @Override // defpackage.pa6
    public final boolean r() {
        return false;
    }

    @Override // defpackage.pa6
    public final ue6 s(ue6 ue6Var, xe6 xe6Var) {
        ib6 ib6Var = (ib6) ue6Var;
        ib6Var.i((tb6) xe6Var);
        return ib6Var;
    }

    @Override // defpackage.pa6
    public final int zza() {
        return this.a;
    }
}
