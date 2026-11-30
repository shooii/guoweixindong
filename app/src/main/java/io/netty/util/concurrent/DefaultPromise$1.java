package io.netty.util.concurrent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultPromise$1 implements Runnable {
    final /* synthetic */ DefaultPromise this$0;

    public DefaultPromise$1(DefaultPromise defaultPromise) {
        this.this$0 = defaultPromise;
    }

    @Override // java.lang.Runnable
    public void run() {
        DefaultPromise.access$200(this.this$0);
    }
}
