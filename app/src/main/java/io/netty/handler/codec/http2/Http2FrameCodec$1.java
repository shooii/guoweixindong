package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Http2FrameCodec$1 implements Http2StreamVisitor {
    final /* synthetic */ Http2FrameCodec this$0;
    final /* synthetic */ Http2FrameStreamVisitor val$streamVisitor;

    public Http2FrameCodec$1(Http2FrameCodec http2FrameCodec, Http2FrameStreamVisitor http2FrameStreamVisitor) {
        this.this$0 = http2FrameCodec;
        this.val$streamVisitor = http2FrameStreamVisitor;
    }

    @Override // io.netty.handler.codec.http2.Http2StreamVisitor
    public boolean visit(Http2Stream http2Stream) throws Http2Exception {
        try {
            return this.val$streamVisitor.visit((Http2FrameStream) http2Stream.getProperty(this.this$0.streamKey));
        } catch (Throwable th) {
            Http2FrameCodec http2FrameCodec = this.this$0;
            http2FrameCodec.onError(http2FrameCodec.ctx, false, th);
            return false;
        }
    }
}
