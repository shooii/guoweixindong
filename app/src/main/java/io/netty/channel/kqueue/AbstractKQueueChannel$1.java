package io.netty.channel.kqueue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractKQueueChannel$1 implements Runnable {
    final /* synthetic */ AbstractKQueueChannel this$0;
    final /* synthetic */ AbstractKQueueChannel$AbstractKQueueUnsafe val$unsafe;

    public AbstractKQueueChannel$1(AbstractKQueueChannel abstractKQueueChannel, AbstractKQueueChannel$AbstractKQueueUnsafe abstractKQueueChannel$AbstractKQueueUnsafe) {
        this.this$0 = abstractKQueueChannel;
        this.val$unsafe = abstractKQueueChannel$AbstractKQueueUnsafe;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.val$unsafe.readPending || this.this$0.mo165config().isAutoRead()) {
            return;
        }
        this.val$unsafe.clearReadFilter0();
    }
}
