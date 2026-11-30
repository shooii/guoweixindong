package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AbstractHttp2StreamChannel$1 implements Http2FrameStreamVisitor {
    @Override // io.netty.handler.codec.http2.Http2FrameStreamVisitor
    public boolean visit(Http2FrameStream http2FrameStream) {
        ((AbstractHttp2StreamChannel) ((Http2FrameCodec$DefaultHttp2FrameStream) http2FrameStream).attachment).trySetWritable();
        return true;
    }
}
