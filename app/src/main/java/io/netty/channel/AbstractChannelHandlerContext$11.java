package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractChannelHandlerContext$11 implements Runnable {
    final /* synthetic */ AbstractChannelHandlerContext this$0;
    final /* synthetic */ AbstractChannelHandlerContext val$next;
    final /* synthetic */ ChannelPromise val$promise;

    public AbstractChannelHandlerContext$11(AbstractChannelHandlerContext abstractChannelHandlerContext, AbstractChannelHandlerContext abstractChannelHandlerContext2, ChannelPromise channelPromise) {
        this.this$0 = abstractChannelHandlerContext;
        this.val$next = abstractChannelHandlerContext2;
        this.val$promise = channelPromise;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractChannelHandlerContext.access$1200(this.val$next, this.val$promise);
    }
}
