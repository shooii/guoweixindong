package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ws1$a extends d3 {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ x2 b;
    public final /* synthetic */ ws1 c;

    public ws1$a(ws1 ws1Var, AtomicReference atomicReference, x2 x2Var) {
        this.c = ws1Var;
        this.a = atomicReference;
        this.b = x2Var;
    }

    @Override // defpackage.d3
    public void b(Object obj, u2 u2Var) {
        d3 d3Var = (d3) this.a.get();
        if (d3Var != null) {
            d3Var.b(obj, u2Var);
        } else {
            uk5.a("Operation cannot be started before fragment is in created state");
        }
    }

    @Override // defpackage.d3
    public void c() {
        d3 d3Var = (d3) this.a.getAndSet(null);
        if (d3Var != null) {
            d3Var.c();
        }
    }
}
