package io.netty.channel;

import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractChannelHandlerContext$8 implements Runnable {
    final /* synthetic */ AbstractChannelHandlerContext this$0;
    final /* synthetic */ SocketAddress val$localAddress;
    final /* synthetic */ AbstractChannelHandlerContext val$next;
    final /* synthetic */ ChannelPromise val$promise;

    public AbstractChannelHandlerContext$8(AbstractChannelHandlerContext abstractChannelHandlerContext, AbstractChannelHandlerContext abstractChannelHandlerContext2, SocketAddress socketAddress, ChannelPromise channelPromise) {
        this.this$0 = abstractChannelHandlerContext;
        this.val$next = abstractChannelHandlerContext2;
        this.val$localAddress = socketAddress;
        this.val$promise = channelPromise;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractChannelHandlerContext.access$900(this.val$next, this.val$localAddress, this.val$promise);
    }
}
