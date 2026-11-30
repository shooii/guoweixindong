package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class iy$d implements yl2 {
    public final WeakReference a;
    public final i1 b = new iy$d$a(this);

    public iy$d(iy$a iy_a) {
        this.a = new WeakReference(iy_a);
    }

    public void a(Runnable runnable, Executor executor) {
        this.b.a(runnable, executor);
    }

    public boolean b(boolean z) {
        return this.b.cancel(z);
    }

    public boolean c(Object obj) {
        return this.b.o(obj);
    }

    public boolean cancel(boolean z) {
        iy$a iy_a = (iy$a) this.a.get();
        boolean zCancel = this.b.cancel(z);
        if (zCancel && iy_a != null) {
            iy_a.b();
        }
        return zCancel;
    }

    public boolean d(Throwable th) {
        return this.b.p(th);
    }

    public Object get() {
        return this.b.get();
    }

    public boolean isCancelled() {
        return this.b.isCancelled();
    }

    public boolean isDone() {
        return this.b.isDone();
    }

    public String toString() {
        return this.b.toString();
    }

    public Object get(long j, TimeUnit timeUnit) {
        return this.b.get(j, timeUnit);
    }
}
