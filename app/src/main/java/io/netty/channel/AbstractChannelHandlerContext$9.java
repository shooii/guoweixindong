package io.netty.channel;

import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractChannelHandlerContext$9 implements Runnable {
    final /* synthetic */ AbstractChannelHandlerContext this$0;
    final /* synthetic */ SocketAddress val$localAddress;
    final /* synthetic */ AbstractChannelHandlerContext val$next;
    final /* synthetic */ ChannelPromise val$promise;
    final /* synthetic */ SocketAddress val$remoteAddress;

    public AbstractChannelHandlerContext$9(AbstractChannelHandlerContext abstractChannelHandlerContext, AbstractChannelHandlerContext abstractChannelHandlerContext2, SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        this.this$0 = abstractChannelHandlerContext;
        this.val$next = abstractChannelHandlerContext2;
        this.val$remoteAddress = socketAddress;
        this.val$localAddress = socketAddress2;
        this.val$promise = channelPromise;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractChannelHandlerContext.access$1000(this.val$next, this.val$remoteAddress, this.val$localAddress, this.val$promise);
    }
}
