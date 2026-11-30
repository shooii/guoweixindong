package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class f17 implements Runnable {
    public final /* synthetic */ k03 a;
    public final /* synthetic */ e70 b;
    public final /* synthetic */ f70 c;
    public final /* synthetic */ Callable d;
    public final /* synthetic */ mw4 e;

    public /* synthetic */ f17(k03 k03Var, e70 e70Var, f70 f70Var, Callable callable, mw4 mw4Var) {
        this.a = k03Var;
        this.b = e70Var;
        this.c = f70Var;
        this.d = callable;
        this.e = mw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.g(this.b, this.c, this.d, this.e);
    }
}
