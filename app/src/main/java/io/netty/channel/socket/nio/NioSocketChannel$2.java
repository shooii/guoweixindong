package io.netty.channel.socket.nio;

import io.netty.channel.ChannelPromise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class NioSocketChannel$2 implements Runnable {
    final /* synthetic */ NioSocketChannel this$0;
    final /* synthetic */ ChannelPromise val$promise;

    public NioSocketChannel$2(NioSocketChannel nioSocketChannel, ChannelPromise channelPromise) {
        this.this$0 = nioSocketChannel;
        this.val$promise = channelPromise;
    }

    @Override // java.lang.Runnable
    public void run() {
        NioSocketChannel.access$100(this.this$0, this.val$promise);
    }
}
