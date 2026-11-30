package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractChannel$AbstractUnsafe$3 implements Runnable {
    final /* synthetic */ AbstractChannel$AbstractUnsafe this$1;

    public AbstractChannel$AbstractUnsafe$3(AbstractChannel$AbstractUnsafe abstractChannel$AbstractUnsafe) {
        this.this$1 = abstractChannel$AbstractUnsafe;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractChannel.access$500(this.this$1.this$0).m110fireChannelInactive();
    }
}
