package io.netty.handler.ipfilter;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;
import java.net.InetAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class UniqueIpFilter$1 implements ChannelFutureListener {
    final /* synthetic */ UniqueIpFilter this$0;
    final /* synthetic */ InetAddress val$remoteIp;

    public UniqueIpFilter$1(UniqueIpFilter uniqueIpFilter, InetAddress inetAddress) {
        this.this$0 = uniqueIpFilter;
        this.val$remoteIp = inetAddress;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        UniqueIpFilter.access$000(this.this$0).remove(this.val$remoteIp);
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
