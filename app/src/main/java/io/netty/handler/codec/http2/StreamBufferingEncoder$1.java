package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class StreamBufferingEncoder$1 extends Http2ConnectionAdapter {
    final /* synthetic */ StreamBufferingEncoder this$0;

    public StreamBufferingEncoder$1(StreamBufferingEncoder streamBufferingEncoder) {
        this.this$0 = streamBufferingEncoder;
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onGoAwayReceived(int i, long j, ByteBuf byteBuf) {
        StreamBufferingEncoder.access$302(this.this$0, new StreamBufferingEncoder$GoAwayDetail(i, j, ByteBufUtil.getBytes(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes(), false)));
        StreamBufferingEncoder streamBufferingEncoder = this.this$0;
        StreamBufferingEncoder.access$400(streamBufferingEncoder, StreamBufferingEncoder.access$300(streamBufferingEncoder));
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamClosed(Http2Stream http2Stream) {
        StreamBufferingEncoder.access$500(this.this$0);
    }
}
