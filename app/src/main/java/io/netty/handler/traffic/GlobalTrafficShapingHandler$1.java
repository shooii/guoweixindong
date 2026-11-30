package io.netty.handler.traffic;

import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class GlobalTrafficShapingHandler$1 implements Runnable {
    final /* synthetic */ GlobalTrafficShapingHandler this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;
    final /* synthetic */ GlobalTrafficShapingHandler$PerChannel val$forSchedule;
    final /* synthetic */ long val$futureNow;

    public GlobalTrafficShapingHandler$1(GlobalTrafficShapingHandler globalTrafficShapingHandler, ChannelHandlerContext channelHandlerContext, GlobalTrafficShapingHandler$PerChannel globalTrafficShapingHandler$PerChannel, long j) {
        this.this$0 = globalTrafficShapingHandler;
        this.val$ctx = channelHandlerContext;
        this.val$forSchedule = globalTrafficShapingHandler$PerChannel;
        this.val$futureNow = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        GlobalTrafficShapingHandler.access$200(this.this$0, this.val$ctx, this.val$forSchedule, this.val$futureNow);
    }
}
