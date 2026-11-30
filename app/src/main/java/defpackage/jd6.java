package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class jd6 implements Runnable {
    public final /* synthetic */ Callable a;
    public final /* synthetic */ mw4 b;

    public /* synthetic */ jd6(Callable callable, mw4 mw4Var) {
        this.a = callable;
        this.b = mw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Callable callable = this.a;
        mw4 mw4Var = this.b;
        try {
            mw4Var.c(callable.call());
        } catch (zz2 e) {
            mw4Var.b(e);
        } catch (Exception e2) {
            mw4Var.b(new zz2("Internal error has occurred when executing ML Kit tasks", 13, e2));
        }
    }
}
