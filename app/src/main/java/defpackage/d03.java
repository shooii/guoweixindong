package defpackage;

import androidx.lifecycle.g$a;
import androidx.lifecycle.m;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class d03 implements Closeable, tk2 {
    public static final iy1 f = new iy1("MobileVisionBase", "");
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final xp2 b;
    public final f70 c;
    public final Executor d;
    public final kw4 e;

    public d03(xp2 xp2Var, Executor executor) {
        this.b = xp2Var;
        f70 f70Var = new f70();
        this.c = f70Var;
        this.d = executor;
        xp2Var.c();
        this.e = xp2Var.a(executor, w06.a, f70Var.b()).d(g46.a);
    }

    public static /* synthetic */ void j(Exception exc) {
        f.d("MobileVisionBase", "Error preloading model resource", exc);
    }

    public synchronized kw4 b(p92 p92Var) {
        ew3.l(p92Var, "InputImage can not be null");
        if (this.a.get()) {
            return sw4.c(new zz2("This detector is already closed!", 14));
        }
        if (p92Var.j() < 32 || p92Var.f() < 32) {
            return sw4.c(new zz2("InputImage width and height should be at least 32!", 3));
        }
        return this.b.a(this.d, new qv5(this, p92Var), this.c.b());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, defpackage.dn
    @m(g$a.ON_DESTROY)
    public synchronized void close() {
        if (this.a.getAndSet(true)) {
            return;
        }
        this.c.a();
        this.b.e(this.d);
    }

    public final /* synthetic */ Object i(p92 p92Var) {
        jy6 jy6VarJ = jy6.j("detectorTaskWithResource#run");
        jy6VarJ.b();
        try {
            Object objI = this.b.i(p92Var);
            jy6VarJ.close();
            return objI;
        } catch (Throwable th) {
            try {
                jy6VarJ.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }
}
