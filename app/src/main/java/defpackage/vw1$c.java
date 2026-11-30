package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vw1$c implements kw1 {
    public final /* synthetic */ iy$a a;
    public final /* synthetic */ dw1 b;

    public vw1$c(iy$a iy_a, dw1 dw1Var) {
        this.a = iy_a;
        this.b = dw1Var;
    }

    @Override // defpackage.kw1
    public void a(Throwable th) {
        this.a.f(th);
    }

    @Override // defpackage.kw1
    public void onSuccess(Object obj) {
        try {
            this.a.c(this.b.apply(obj));
        } catch (Throwable th) {
            this.a.f(th);
        }
    }
}
