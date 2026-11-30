package io.netty.handler.ssl;

import io.netty.internal.tcnative.AsyncTask;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ReferenceCountedOpenSslEngine$AsyncTaskDecorator extends ReferenceCountedOpenSslEngine$TaskDecorator<AsyncTask> implements AsyncRunnable {
    final /* synthetic */ ReferenceCountedOpenSslEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferenceCountedOpenSslEngine$AsyncTaskDecorator(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine, AsyncTask asyncTask) {
        super(referenceCountedOpenSslEngine, asyncTask);
        this.this$0 = referenceCountedOpenSslEngine;
    }

    @Override // io.netty.handler.ssl.AsyncRunnable
    public void run(Runnable runnable) {
        if (ReferenceCountedOpenSslEngine.access$400(this.this$0)) {
            return;
        }
        ((AsyncTask) this.task).runAsync(new ReferenceCountedOpenSslEngine$TaskDecorator(this.this$0, runnable));
    }
}
