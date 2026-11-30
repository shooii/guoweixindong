package io.netty.channel.socket.oio;

import io.netty.channel.ChannelPromise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class OioSocketChannel$2 implements Runnable {
    final /* synthetic */ OioSocketChannel this$0;
    final /* synthetic */ ChannelPromise val$promise;

    public OioSocketChannel$2(OioSocketChannel oioSocketChannel, ChannelPromise channelPromise) {
        this.this$0 = oioSocketChannel;
        this.val$promise = channelPromise;
    }

    @Override // java.lang.Runnable
    public void run() {
        OioSocketChannel.access$100(this.this$0, this.val$promise);
    }
}
