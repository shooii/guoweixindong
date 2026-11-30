package io.netty.channel.nio;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractNioByteChannel$1 implements Runnable {
    final /* synthetic */ AbstractNioByteChannel this$0;

    public AbstractNioByteChannel$1(AbstractNioByteChannel abstractNioByteChannel) {
        this.this$0 = abstractNioByteChannel;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((AbstractNioChannel$AbstractNioUnsafe) this.this$0.unsafe()).flush0();
    }
}
