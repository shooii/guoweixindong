package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class bs5 implements jm$a {
    public final /* synthetic */ ny1 a;

    public bs5(ny1 ny1Var) {
        this.a = ny1Var;
    }

    @Override // defpackage.jm$a
    public final void a(boolean z) {
        ny1 ny1Var = this.a;
        ny1.n(ny1Var).sendMessage(ny1.n(ny1Var).obtainMessage(1, Boolean.valueOf(z)));
    }
}
