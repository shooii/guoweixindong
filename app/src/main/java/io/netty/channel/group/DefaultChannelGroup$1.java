package io.netty.channel.group;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DefaultChannelGroup$1 implements ChannelFutureListener {
    final /* synthetic */ DefaultChannelGroup this$0;

    public DefaultChannelGroup$1(DefaultChannelGroup defaultChannelGroup) {
        this.this$0 = defaultChannelGroup;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        this.this$0.remove(channelFuture.channel());
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
