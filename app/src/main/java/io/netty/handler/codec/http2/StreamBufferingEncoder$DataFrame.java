package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.ReferenceCountUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class StreamBufferingEncoder$DataFrame extends StreamBufferingEncoder$Frame {
    final ByteBuf data;
    final boolean endOfStream;
    final int padding;
    final /* synthetic */ StreamBufferingEncoder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamBufferingEncoder$DataFrame(StreamBufferingEncoder streamBufferingEncoder, ByteBuf byteBuf, int i, boolean z, ChannelPromise channelPromise) {
        super(channelPromise);
        this.this$0 = streamBufferingEncoder;
        this.data = byteBuf;
        this.padding = i;
        this.endOfStream = z;
    }

    @Override // io.netty.handler.codec.http2.StreamBufferingEncoder$Frame
    public void release(Throwable th) {
        super.release(th);
        ReferenceCountUtil.safeRelease(this.data);
    }

    @Override // io.netty.handler.codec.http2.StreamBufferingEncoder$Frame
    public void send(ChannelHandlerContext channelHandlerContext, int i) {
        this.this$0.writeData(channelHandlerContext, i, this.data, this.padding, this.endOfStream, this.promise);
    }
}
