package io.netty.channel.kqueue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractKQueueChannel$AbstractKQueueUnsafe$1 implements Runnable {
    final /* synthetic */ AbstractKQueueChannel$AbstractKQueueUnsafe this$1;

    public AbstractKQueueChannel$AbstractKQueueUnsafe$1(AbstractKQueueChannel$AbstractKQueueUnsafe abstractKQueueChannel$AbstractKQueueUnsafe) {
        this.this$1 = abstractKQueueChannel$AbstractKQueueUnsafe;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractKQueueChannel$AbstractKQueueUnsafe abstractKQueueChannel$AbstractKQueueUnsafe = this.this$1;
        abstractKQueueChannel$AbstractKQueueUnsafe.this$0.readReadyRunnablePending = false;
        abstractKQueueChannel$AbstractKQueueUnsafe.readReady(abstractKQueueChannel$AbstractKQueueUnsafe.recvBufAllocHandle());
    }
}
