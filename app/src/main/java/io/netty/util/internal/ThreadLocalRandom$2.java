package io.netty.util.internal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ThreadLocalRandom$2 implements Thread$UncaughtExceptionHandler {
    @Override // java.lang.Thread$UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        ThreadLocalRandom.access$200().debug("An exception has been raised by {}", thread.getName(), th);
    }
}
