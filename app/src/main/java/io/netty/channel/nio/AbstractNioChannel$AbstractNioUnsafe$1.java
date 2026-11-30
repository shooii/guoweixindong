package io.netty.channel.nio;

import io.netty.channel.ChannelPromise;
import io.netty.channel.ConnectTimeoutException;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractNioChannel$AbstractNioUnsafe$1 implements Runnable {
    final /* synthetic */ AbstractNioChannel$AbstractNioUnsafe this$1;
    final /* synthetic */ SocketAddress val$remoteAddress;

    public AbstractNioChannel$AbstractNioUnsafe$1(AbstractNioChannel$AbstractNioUnsafe abstractNioChannel$AbstractNioUnsafe, SocketAddress socketAddress) {
        this.this$1 = abstractNioChannel$AbstractNioUnsafe;
        this.val$remoteAddress = socketAddress;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChannelPromise channelPromiseAccess$200 = AbstractNioChannel.access$200(this.this$1.this$0);
        if (channelPromiseAccess$200 == null || channelPromiseAccess$200.isDone()) {
            return;
        }
        if (channelPromiseAccess$200.tryFailure(new ConnectTimeoutException("connection timed out: " + this.val$remoteAddress))) {
            AbstractNioChannel$AbstractNioUnsafe abstractNioChannel$AbstractNioUnsafe = this.this$1;
            abstractNioChannel$AbstractNioUnsafe.close(abstractNioChannel$AbstractNioUnsafe.voidPromise());
        }
    }
}
