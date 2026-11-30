package io.netty.util.concurrent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PromiseNotifier$2 extends PromiseNotifier {
    final /* synthetic */ Future val$future;
    final /* synthetic */ Promise val$promise;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromiseNotifier$2(boolean z, Promise[] promiseArr, Promise promise, Future future) {
        super(z, promiseArr);
        this.val$promise = promise;
        this.val$future = future;
    }

    @Override // io.netty.util.concurrent.PromiseNotifier, io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future future) throws Exception {
        if (this.val$promise.isCancelled() && future.isCancelled()) {
            return;
        }
        super.operationComplete(this.val$future);
    }
}
