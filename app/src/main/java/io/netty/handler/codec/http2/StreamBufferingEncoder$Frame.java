package io.netty.handler.codec.http2;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class StreamBufferingEncoder$Frame {
    final ChannelPromise promise;

    public StreamBufferingEncoder$Frame(ChannelPromise channelPromise) {
        this.promise = channelPromise;
    }

    public void release(Throwable th) {
        ChannelPromise channelPromise = this.promise;
        if (th == null) {
            channelPromise.setSuccess();
        } else {
            channelPromise.setFailure(th);
        }
    }

    public abstract void send(ChannelHandlerContext channelHandlerContext, int i);
}
