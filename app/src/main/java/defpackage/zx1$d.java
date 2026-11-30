package defpackage;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zx1$d implements ThreadFactory {
    public final ThreadFactory a;
    public final String b;
    public final zx1$e c;
    public final boolean d;
    public final AtomicInteger e = new AtomicInteger();

    public zx1$d(ThreadFactory threadFactory, String str, zx1$e zx1_e, boolean z) {
        this.a = threadFactory;
        this.b = str;
        this.c = zx1_e;
        this.d = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.a.newThread(new zx1$d$a(this, runnable));
        threadNewThread.setName("glide-" + this.b + "-thread-" + this.e.getAndIncrement());
        return threadNewThread;
    }
}
