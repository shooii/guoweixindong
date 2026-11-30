package io.netty.handler.traffic;

import io.netty.channel.ChannelPromise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class GlobalChannelTrafficShapingHandler$ToSend {
    final ChannelPromise promise;
    final long relativeTimeAction;
    final long size;
    final Object toSend;

    private GlobalChannelTrafficShapingHandler$ToSend(long j, Object obj, long j2, ChannelPromise channelPromise) {
        this.relativeTimeAction = j;
        this.toSend = obj;
        this.size = j2;
        this.promise = channelPromise;
    }

    public /* synthetic */ GlobalChannelTrafficShapingHandler$ToSend(long j, Object obj, long j2, ChannelPromise channelPromise, GlobalChannelTrafficShapingHandler$1 globalChannelTrafficShapingHandler$1) {
        this(j, obj, j2, channelPromise);
    }
}
