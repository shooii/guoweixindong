package io.netty.util.concurrent;

import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class GlobalEventExecutor$2 implements PrivilegedAction<Void> {
    final /* synthetic */ GlobalEventExecutor this$0;
    final /* synthetic */ Thread val$t;

    public GlobalEventExecutor$2(GlobalEventExecutor globalEventExecutor, Thread thread) {
        this.this$0 = globalEventExecutor;
        this.val$t = thread;
    }

    @Override // java.security.PrivilegedAction
    /* JADX INFO: renamed from: run, reason: avoid collision after fix types in other method */
    public Void run2() {
        this.val$t.setContextClassLoader(null);
        return null;
    }

    @Override // java.security.PrivilegedAction
    public /* bridge */ /* synthetic */ Void run() {
        return run2();
    }
}
