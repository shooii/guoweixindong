package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i21$a implements Callable {
    public final /* synthetic */ i21 a;

    public i21$a(i21 i21Var) {
        this.a = i21Var;
    }

    public Void a() {
        synchronized (this.a) {
            try {
                if (i21.a(this.a) == null) {
                    return null;
                }
                i21.e(this.a);
                if (i21.k(this.a)) {
                    i21.l(this.a);
                    i21.R(this.a, 0);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        return a();
    }
}
