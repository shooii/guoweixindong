package io.netty.handler.codec.http2;

import io.netty.channel.ChannelHandlerContext;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class StreamBufferingEncoder$PendingStream {
    final ChannelHandlerContext ctx;
    final Queue<StreamBufferingEncoder$Frame> frames = new ArrayDeque(2);
    final int streamId;

    public StreamBufferingEncoder$PendingStream(ChannelHandlerContext channelHandlerContext, int i) {
        this.ctx = channelHandlerContext;
        this.streamId = i;
    }

    public void close(Throwable th) {
        Iterator<StreamBufferingEncoder$Frame> it = this.frames.iterator();
        while (it.hasNext()) {
            it.next().release(th);
        }
    }

    public void sendFrames() {
        Iterator<StreamBufferingEncoder$Frame> it = this.frames.iterator();
        while (it.hasNext()) {
            it.next().send(this.ctx, this.streamId);
        }
    }
}
