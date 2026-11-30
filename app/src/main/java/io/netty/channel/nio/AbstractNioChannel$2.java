package io.netty.channel.nio;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractNioChannel$2 implements Runnable {
    final /* synthetic */ AbstractNioChannel this$0;
    final /* synthetic */ boolean val$readPending;

    public AbstractNioChannel$2(AbstractNioChannel abstractNioChannel, boolean z) {
        this.this$0 = abstractNioChannel;
        this.val$readPending = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractNioChannel.access$100(this.this$0, this.val$readPending);
    }
}
