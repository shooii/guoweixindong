package io.netty.channel.kqueue;

import io.netty.channel.ChannelPromise;
import io.netty.channel.ConnectTimeoutException;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractKQueueChannel$AbstractKQueueUnsafe$2 implements Runnable {
    final /* synthetic */ AbstractKQueueChannel$AbstractKQueueUnsafe this$1;
    final /* synthetic */ SocketAddress val$remoteAddress;

    public AbstractKQueueChannel$AbstractKQueueUnsafe$2(AbstractKQueueChannel$AbstractKQueueUnsafe abstractKQueueChannel$AbstractKQueueUnsafe, SocketAddress socketAddress) {
        this.this$1 = abstractKQueueChannel$AbstractKQueueUnsafe;
        this.val$remoteAddress = socketAddress;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChannelPromise channelPromiseAccess$000 = AbstractKQueueChannel.access$000(this.this$1.this$0);
        if (channelPromiseAccess$000 == null || channelPromiseAccess$000.isDone()) {
            return;
        }
        if (channelPromiseAccess$000.tryFailure(new ConnectTimeoutException("connection timed out: " + this.val$remoteAddress))) {
            AbstractKQueueChannel$AbstractKQueueUnsafe abstractKQueueChannel$AbstractKQueueUnsafe = this.this$1;
            abstractKQueueChannel$AbstractKQueueUnsafe.close(abstractKQueueChannel$AbstractKQueueUnsafe.voidPromise());
        }
    }
}
