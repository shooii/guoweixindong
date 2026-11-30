package io.netty.util.concurrent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultPromise$2 implements Runnable {
    final /* synthetic */ Future val$future;
    final /* synthetic */ GenericFutureListener val$listener;

    public DefaultPromise$2(Future future, GenericFutureListener genericFutureListener) {
        this.val$future = future;
        this.val$listener = genericFutureListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        DefaultPromise.access$300(this.val$future, this.val$listener);
    }
}
