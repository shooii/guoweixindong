package io.netty.channel.epoll;

import io.netty.channel.ChannelPromise;
import io.netty.channel.ConnectTimeoutException;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractEpollChannel$AbstractEpollUnsafe$2 implements Runnable {
    final /* synthetic */ AbstractEpollChannel$AbstractEpollUnsafe this$1;
    final /* synthetic */ SocketAddress val$remoteAddress;

    public AbstractEpollChannel$AbstractEpollUnsafe$2(AbstractEpollChannel$AbstractEpollUnsafe abstractEpollChannel$AbstractEpollUnsafe, SocketAddress socketAddress) {
        this.this$1 = abstractEpollChannel$AbstractEpollUnsafe;
        this.val$remoteAddress = socketAddress;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChannelPromise channelPromiseAccess$100 = AbstractEpollChannel.access$100(this.this$1.this$0);
        if (channelPromiseAccess$100 == null || channelPromiseAccess$100.isDone()) {
            return;
        }
        if (channelPromiseAccess$100.tryFailure(new ConnectTimeoutException("connection timed out: " + this.val$remoteAddress))) {
            AbstractEpollChannel$AbstractEpollUnsafe abstractEpollChannel$AbstractEpollUnsafe = this.this$1;
            abstractEpollChannel$AbstractEpollUnsafe.close(abstractEpollChannel$AbstractEpollUnsafe.voidPromise());
        }
    }
}
