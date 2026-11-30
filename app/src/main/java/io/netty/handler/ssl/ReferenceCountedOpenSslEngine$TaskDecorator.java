package io.netty.handler.ssl;

import java.lang.Runnable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ReferenceCountedOpenSslEngine$TaskDecorator<R extends Runnable> implements Runnable {
    protected final R task;
    final /* synthetic */ ReferenceCountedOpenSslEngine this$0;

    public ReferenceCountedOpenSslEngine$TaskDecorator(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine, R r) {
        this.this$0 = referenceCountedOpenSslEngine;
        this.task = r;
    }

    @Override // java.lang.Runnable
    public void run() {
        ReferenceCountedOpenSslEngine.access$700(this.this$0, this.task);
    }
}
