package com.tencent.bugly.proguard;

import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ai$2 implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ LinkedBlockingQueue b;
    final /* synthetic */ ai c;

    public ai$2(ai aiVar, int i, LinkedBlockingQueue linkedBlockingQueue) {
        this.c = aiVar;
        this.a = i;
        this.b = linkedBlockingQueue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        for (int i = 0; i < this.a && (runnable = (Runnable) this.b.poll()) != null; i++) {
            runnable.run();
        }
    }
}
