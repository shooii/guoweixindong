package io.netty.channel.embedded;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class EmbeddedChannel$1 implements ChannelFutureListener {
    final /* synthetic */ EmbeddedChannel this$0;

    public EmbeddedChannel$1(EmbeddedChannel embeddedChannel) {
        this.this$0 = embeddedChannel;
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        EmbeddedChannel.access$000(this.this$0, channelFuture);
    }
}
