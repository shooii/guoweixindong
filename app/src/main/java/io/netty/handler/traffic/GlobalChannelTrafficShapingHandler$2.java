package io.netty.handler.traffic;

import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class GlobalChannelTrafficShapingHandler$2 implements Runnable {
    final /* synthetic */ GlobalChannelTrafficShapingHandler this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;
    final /* synthetic */ GlobalChannelTrafficShapingHandler$PerChannel val$forSchedule;
    final /* synthetic */ long val$futureNow;

    public GlobalChannelTrafficShapingHandler$2(GlobalChannelTrafficShapingHandler globalChannelTrafficShapingHandler, ChannelHandlerContext channelHandlerContext, GlobalChannelTrafficShapingHandler$PerChannel globalChannelTrafficShapingHandler$PerChannel, long j) {
        this.this$0 = globalChannelTrafficShapingHandler;
        this.val$ctx = channelHandlerContext;
        this.val$forSchedule = globalChannelTrafficShapingHandler$PerChannel;
        this.val$futureNow = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        GlobalChannelTrafficShapingHandler.access$100(this.this$0, this.val$ctx, this.val$forSchedule, this.val$futureNow);
    }
}
