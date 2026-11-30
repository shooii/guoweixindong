package io.netty.handler.traffic;

import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ChannelTrafficShapingHandler$1 implements Runnable {
    final /* synthetic */ ChannelTrafficShapingHandler this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;
    final /* synthetic */ long val$futureNow;

    public ChannelTrafficShapingHandler$1(ChannelTrafficShapingHandler channelTrafficShapingHandler, ChannelHandlerContext channelHandlerContext, long j) {
        this.this$0 = channelTrafficShapingHandler;
        this.val$ctx = channelHandlerContext;
        this.val$futureNow = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChannelTrafficShapingHandler.access$100(this.this$0, this.val$ctx, this.val$futureNow);
    }
}
