package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gd extends nw4 {
    public static volatile gd c;
    public static final Executor d = new ed();
    public static final Executor e = new fd();
    public nw4 a;
    public final nw4 b;

    public gd() {
        vv0 vv0Var = new vv0();
        this.b = vv0Var;
        this.a = vv0Var;
    }

    public static /* synthetic */ void e(Runnable runnable) {
        h().d(runnable);
    }

    public static /* synthetic */ void f(Runnable runnable) {
        h().a(runnable);
    }

    public static Executor g() {
        return e;
    }

    public static gd h() {
        if (c != null) {
            return c;
        }
        synchronized (gd.class) {
            try {
                if (c == null) {
                    c = new gd();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c;
    }

    @Override // defpackage.nw4
    public void a(Runnable runnable) {
        this.a.a(runnable);
    }

    @Override // defpackage.nw4
    public boolean c() {
        return this.a.c();
    }

    @Override // defpackage.nw4
    public void d(Runnable runnable) {
        this.a.d(runnable);
    }
}
