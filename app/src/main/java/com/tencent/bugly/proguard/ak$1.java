package com.tencent.bugly.proguard;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ak$1 implements ThreadFactory {
    final /* synthetic */ ak a;

    public ak$1(ak akVar) {
        this.a = akVar;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("BuglyThread-" + ak.d().getAndIncrement());
        return thread;
    }
}
