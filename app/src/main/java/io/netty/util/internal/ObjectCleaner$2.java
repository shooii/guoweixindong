package io.netty.util.internal;

import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ObjectCleaner$2 implements PrivilegedAction<Void> {
    final /* synthetic */ Thread val$cleanupThread;

    public ObjectCleaner$2(Thread thread) {
        this.val$cleanupThread = thread;
    }

    @Override // java.security.PrivilegedAction
    /* JADX INFO: renamed from: run, reason: avoid collision after fix types in other method */
    public Void run2() {
        this.val$cleanupThread.setContextClassLoader(null);
        return null;
    }

    @Override // java.security.PrivilegedAction
    public /* bridge */ /* synthetic */ Void run() {
        return run2();
    }
}
