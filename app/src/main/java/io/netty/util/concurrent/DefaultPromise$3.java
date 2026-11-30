package io.netty.util.concurrent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultPromise$3 implements Runnable {
    final /* synthetic */ DefaultPromise this$0;
    final /* synthetic */ GenericProgressiveFutureListener[] val$array;
    final /* synthetic */ long val$progress;
    final /* synthetic */ ProgressiveFuture val$self;
    final /* synthetic */ long val$total;

    public DefaultPromise$3(DefaultPromise defaultPromise, ProgressiveFuture progressiveFuture, GenericProgressiveFutureListener[] genericProgressiveFutureListenerArr, long j, long j2) {
        this.this$0 = defaultPromise;
        this.val$self = progressiveFuture;
        this.val$array = genericProgressiveFutureListenerArr;
        this.val$progress = j;
        this.val$total = j2;
    }

    @Override // java.lang.Runnable
    public void run() {
        DefaultPromise.access$400(this.val$self, this.val$array, this.val$progress, this.val$total);
    }
}
