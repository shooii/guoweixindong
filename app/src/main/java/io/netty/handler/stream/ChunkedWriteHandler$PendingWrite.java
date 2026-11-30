package io.netty.handler.stream;

import io.netty.channel.ChannelProgressivePromise;
import io.netty.channel.ChannelPromise;
import io.netty.util.ReferenceCountUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ChunkedWriteHandler$PendingWrite {
    final Object msg;
    final ChannelPromise promise;

    public ChunkedWriteHandler$PendingWrite(Object obj, ChannelPromise channelPromise) {
        this.msg = obj;
        this.promise = channelPromise;
    }

    public void fail(Throwable th) {
        ReferenceCountUtil.release(this.msg);
        this.promise.tryFailure(th);
    }

    public void progress(long j, long j2) {
        ChannelPromise channelPromise = this.promise;
        if (channelPromise instanceof ChannelProgressivePromise) {
            ((ChannelProgressivePromise) channelPromise).tryProgress(j, j2);
        }
    }

    public void success(long j) {
        if (this.promise.isDone()) {
            return;
        }
        progress(j, j);
        this.promise.trySuccess();
    }
}
