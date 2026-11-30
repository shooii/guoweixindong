package io.netty.channel.kqueue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractKQueueStreamChannel$1 implements Runnable {
    final /* synthetic */ AbstractKQueueStreamChannel this$0;

    public AbstractKQueueStreamChannel$1(AbstractKQueueStreamChannel abstractKQueueStreamChannel) {
        this.this$0 = abstractKQueueStreamChannel;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((AbstractKQueueChannel$AbstractKQueueUnsafe) this.this$0.unsafe()).flush0();
    }
}
