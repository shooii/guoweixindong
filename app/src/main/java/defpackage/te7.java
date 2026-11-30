package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class te7 implements xl3 {
    public final /* synthetic */ ue7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ te7(ue7 ue7Var, long j) {
        this.a = ue7Var;
        this.b = j;
    }

    @Override // defpackage.xl3
    public final void onFailure(Exception exc) {
        this.a.b(this.b, exc);
    }
}
