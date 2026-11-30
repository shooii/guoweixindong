package io.netty.handler.traffic;

import io.netty.channel.ChannelPromise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class GlobalTrafficShapingHandler$ToSend {
    final ChannelPromise promise;
    final long relativeTimeAction;
    final long size;
    final Object toSend;

    private GlobalTrafficShapingHandler$ToSend(long j, Object obj, long j2, ChannelPromise channelPromise) {
        this.relativeTimeAction = j;
        this.toSend = obj;
        this.size = j2;
        this.promise = channelPromise;
    }

    public /* synthetic */ GlobalTrafficShapingHandler$ToSend(long j, Object obj, long j2, ChannelPromise channelPromise, GlobalTrafficShapingHandler$1 globalTrafficShapingHandler$1) {
        this(j, obj, j2, channelPromise);
    }
}
