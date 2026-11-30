package io.netty.handler.codec.http2;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class StreamBufferingEncoder$HeadersFrame extends StreamBufferingEncoder$Frame {
    final boolean endOfStream;
    final boolean exclusive;
    final Http2Headers headers;
    final int padding;
    final int streamDependency;
    final /* synthetic */ StreamBufferingEncoder this$0;
    final short weight;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamBufferingEncoder$HeadersFrame(StreamBufferingEncoder streamBufferingEncoder, Http2Headers http2Headers, int i, short s, boolean z, int i2, boolean z2, ChannelPromise channelPromise) {
        super(channelPromise);
        this.this$0 = streamBufferingEncoder;
        this.headers = http2Headers;
        this.streamDependency = i;
        this.weight = s;
        this.exclusive = z;
        this.padding = i2;
        this.endOfStream = z2;
    }

    @Override // io.netty.handler.codec.http2.StreamBufferingEncoder$Frame
    public void send(ChannelHandlerContext channelHandlerContext, int i) {
        this.this$0.writeHeaders(channelHandlerContext, i, this.headers, this.streamDependency, this.weight, this.exclusive, this.padding, this.endOfStream, this.promise);
    }
}
