package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class jv5 implements km3 {
    public final /* synthetic */ mm3 a;

    public jv5(r06 r06Var, mm3 mm3Var) {
        this.a = mm3Var;
    }

    @Override // defpackage.km3
    public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        this.a.onCanceled();
    }
}
