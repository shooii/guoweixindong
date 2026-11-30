package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractChannel$AbstractUnsafe$5$1 implements Runnable {
    final /* synthetic */ AbstractChannel$AbstractUnsafe$5 this$2;

    public AbstractChannel$AbstractUnsafe$5$1(AbstractChannel$AbstractUnsafe$5 abstractChannel$AbstractUnsafe$5) {
        this.this$2 = abstractChannel$AbstractUnsafe$5;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractChannel$AbstractUnsafe$5 abstractChannel$AbstractUnsafe$5 = this.this$2;
        ChannelOutboundBuffer channelOutboundBuffer = abstractChannel$AbstractUnsafe$5.val$outboundBuffer;
        if (channelOutboundBuffer != null) {
            channelOutboundBuffer.failFlushed(abstractChannel$AbstractUnsafe$5.val$cause, abstractChannel$AbstractUnsafe$5.val$notify);
            AbstractChannel$AbstractUnsafe$5 abstractChannel$AbstractUnsafe$6 = this.this$2;
            abstractChannel$AbstractUnsafe$6.val$outboundBuffer.close(abstractChannel$AbstractUnsafe$6.val$closeCause);
        }
        AbstractChannel$AbstractUnsafe$5 abstractChannel$AbstractUnsafe$7 = this.this$2;
        AbstractChannel$AbstractUnsafe.access$1000(abstractChannel$AbstractUnsafe$7.this$1, abstractChannel$AbstractUnsafe$7.val$wasActive);
    }
}
