package io.netty.util.concurrent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PromiseCombiner$1$1 implements Runnable {
    final /* synthetic */ PromiseCombiner$1 this$1;
    final /* synthetic */ Future val$future;

    public PromiseCombiner$1$1(PromiseCombiner$1 promiseCombiner$1, Future future) {
        this.this$1 = promiseCombiner$1;
        this.val$future = future;
    }

    @Override // java.lang.Runnable
    public void run() {
        PromiseCombiner$1.access$100(this.this$1, this.val$future);
    }
}
