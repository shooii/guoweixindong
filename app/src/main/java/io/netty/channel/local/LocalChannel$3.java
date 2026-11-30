package io.netty.channel.local;

import io.netty.channel.ChannelPromise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LocalChannel$3 implements Runnable {
    final /* synthetic */ LocalChannel this$0;
    final /* synthetic */ LocalChannel val$peer;

    public LocalChannel$3(LocalChannel localChannel, LocalChannel localChannel2) {
        this.this$0 = localChannel;
        this.val$peer = localChannel2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChannelPromise channelPromiseAccess$200 = LocalChannel.access$200(this.val$peer);
        if (channelPromiseAccess$200 == null || !channelPromiseAccess$200.trySuccess()) {
            return;
        }
        this.val$peer.pipeline().fireChannelActive();
    }
}
