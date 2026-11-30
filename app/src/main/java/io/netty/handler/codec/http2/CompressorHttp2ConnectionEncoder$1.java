package io.netty.handler.codec.http2;

import io.netty.channel.embedded.EmbeddedChannel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CompressorHttp2ConnectionEncoder$1 extends Http2ConnectionAdapter {
    final /* synthetic */ CompressorHttp2ConnectionEncoder this$0;

    public CompressorHttp2ConnectionEncoder$1(CompressorHttp2ConnectionEncoder compressorHttp2ConnectionEncoder) {
        this.this$0 = compressorHttp2ConnectionEncoder;
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamRemoved(Http2Stream http2Stream) {
        EmbeddedChannel embeddedChannel = (EmbeddedChannel) http2Stream.getProperty(CompressorHttp2ConnectionEncoder.access$000(this.this$0));
        if (embeddedChannel != null) {
            this.this$0.cleanup(http2Stream, embeddedChannel);
        }
    }
}
