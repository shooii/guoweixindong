package io.netty.util.concurrent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PromiseNotifier$1 implements FutureListener {
    final /* synthetic */ Future val$future;

    public PromiseNotifier$1(Future future) {
        this.val$future = future;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future future) {
        if (future.isCancelled()) {
            this.val$future.cancel(false);
        }
    }
}
