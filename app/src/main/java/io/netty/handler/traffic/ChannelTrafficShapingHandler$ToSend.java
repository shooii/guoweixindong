package io.netty.handler.traffic;

import io.netty.channel.ChannelPromise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ChannelTrafficShapingHandler$ToSend {
    final ChannelPromise promise;
    final long relativeTimeAction;
    final Object toSend;

    private ChannelTrafficShapingHandler$ToSend(long j, Object obj, ChannelPromise channelPromise) {
        this.relativeTimeAction = j;
        this.toSend = obj;
        this.promise = channelPromise;
    }

    public /* synthetic */ ChannelTrafficShapingHandler$ToSend(long j, Object obj, ChannelPromise channelPromise, ChannelTrafficShapingHandler$1 channelTrafficShapingHandler$1) {
        this(j, obj, channelPromise);
    }
}
