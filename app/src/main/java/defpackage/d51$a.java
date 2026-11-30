package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d51$a implements kw1 {
    public final /* synthetic */ at4 a;
    public final /* synthetic */ d51 b;

    public d51$a(d51 d51Var, at4 at4Var) {
        this.b = d51Var;
        this.a = at4Var;
    }

    @Override // defpackage.kw1
    public void a(Throwable th) {
        if (this.a.s() == 2 && (th instanceof CancellationException)) {
            wn2.a("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
            return;
        }
        wn2.m("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + jw4.a(this.a.s()), th);
    }

    public void b(ct4 ct4Var) {
        hw3.g(ct4Var);
        try {
            this.b.a.a(ct4Var);
        } catch (wx3 e) {
            wn2.d("DualSurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e);
        }
    }

    @Override // defpackage.kw1
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        b((ct4) obj);
    }
}
