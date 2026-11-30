package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class k03 {
    public final AtomicInteger b = new AtomicInteger(0);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final pw4 a = new pw4();

    public kw4 a(Executor executor, Callable callable, e70 e70Var) {
        ew3.m(this.b.get() > 0);
        if (e70Var.a()) {
            return sw4.b();
        }
        f70 f70Var = new f70();
        mw4 mw4Var = new mw4(f70Var.b());
        this.a.a(new xy6(executor, e70Var, f70Var, mw4Var), new f17(this, e70Var, f70Var, callable, mw4Var));
        return mw4Var.a();
    }

    public abstract void b();

    public void c() {
        this.b.incrementAndGet();
    }

    public abstract void d();

    public void e(Executor executor) {
        f(executor);
    }

    public kw4 f(Executor executor) {
        ew3.m(this.b.get() > 0);
        mw4 mw4Var = new mw4();
        this.a.a(executor, new mw6(this, mw4Var));
        return mw4Var.a();
    }

    public final /* synthetic */ void g(e70 e70Var, f70 f70Var, Callable callable, mw4 mw4Var) {
        try {
            if (e70Var.a()) {
                f70Var.a();
                return;
            }
            try {
                if (!this.c.get()) {
                    b();
                    this.c.set(true);
                }
                if (e70Var.a()) {
                    f70Var.a();
                    return;
                }
                Object objCall = callable.call();
                if (e70Var.a()) {
                    f70Var.a();
                } else {
                    mw4Var.c(objCall);
                }
            } catch (RuntimeException e) {
                throw new zz2("Internal error has occurred when executing ML Kit tasks", 13, e);
            }
        } catch (Exception e2) {
            if (e70Var.a()) {
                f70Var.a();
            } else {
                mw4Var.b(e2);
            }
        }
    }

    public final /* synthetic */ void h(mw4 mw4Var) {
        int iDecrementAndGet = this.b.decrementAndGet();
        ew3.m(iDecrementAndGet >= 0);
        if (iDecrementAndGet == 0) {
            d();
            this.c.set(false);
        }
        n77.a();
        mw4Var.c(null);
    }
}
