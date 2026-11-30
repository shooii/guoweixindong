package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class UniformStreamByteDistributor$1 extends Http2ConnectionAdapter {
    final /* synthetic */ UniformStreamByteDistributor this$0;

    public UniformStreamByteDistributor$1(UniformStreamByteDistributor uniformStreamByteDistributor) {
        this.this$0 = uniformStreamByteDistributor;
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamAdded(Http2Stream http2Stream) {
        http2Stream.setProperty(UniformStreamByteDistributor.access$000(this.this$0), new UniformStreamByteDistributor$State(this.this$0, http2Stream));
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamClosed(Http2Stream http2Stream) {
        UniformStreamByteDistributor.access$100(this.this$0, http2Stream).close();
    }
}
