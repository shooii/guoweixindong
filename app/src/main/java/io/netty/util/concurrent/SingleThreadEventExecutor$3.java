package io.netty.util.concurrent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SingleThreadEventExecutor$3 implements Runnable {
    final /* synthetic */ SingleThreadEventExecutor this$0;
    final /* synthetic */ Runnable val$task;

    public SingleThreadEventExecutor$3(SingleThreadEventExecutor singleThreadEventExecutor, Runnable runnable) {
        this.this$0 = singleThreadEventExecutor;
        this.val$task = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        SingleThreadEventExecutor.access$000(this.this$0).remove(this.val$task);
    }
}
