package io.netty.handler.codec.spdy;

import io.netty.channel.ChannelPromise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class SpdySession$PendingWrite {
    final ChannelPromise promise;
    final SpdyDataFrame spdyDataFrame;

    public SpdySession$PendingWrite(SpdyDataFrame spdyDataFrame, ChannelPromise channelPromise) {
        this.spdyDataFrame = spdyDataFrame;
        this.promise = channelPromise;
    }

    public void fail(Throwable th) {
        this.spdyDataFrame.release();
        this.promise.setFailure(th);
    }
}
