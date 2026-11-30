package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ws1$i extends ws1$m {
    public final /* synthetic */ dw1 a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ x2 c;
    public final /* synthetic */ w2 d;
    public final /* synthetic */ ws1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws1$i(ws1 ws1Var, dw1 dw1Var, AtomicReference atomicReference, x2 x2Var, w2 w2Var) {
        super(null);
        this.e = ws1Var;
        this.a = dw1Var;
        this.b = atomicReference;
        this.c = x2Var;
        this.d = w2Var;
    }

    @Override // defpackage.ws1$m
    public void a() {
        String strL = this.e.l();
        this.b.set(((f3) this.a.apply(null)).m(strL, this.e, this.c, this.d));
    }
}
