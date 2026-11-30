package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DelegatingDecompressorFrameListener$1 extends Http2ConnectionAdapter {
    final /* synthetic */ DelegatingDecompressorFrameListener this$0;

    public DelegatingDecompressorFrameListener$1(DelegatingDecompressorFrameListener delegatingDecompressorFrameListener) {
        this.this$0 = delegatingDecompressorFrameListener;
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamRemoved(Http2Stream http2Stream) {
        DelegatingDecompressorFrameListener$Http2Decompressor delegatingDecompressorFrameListener$Http2DecompressorDecompressor = this.this$0.decompressor(http2Stream);
        if (delegatingDecompressorFrameListener$Http2DecompressorDecompressor != null) {
            DelegatingDecompressorFrameListener.access$000(delegatingDecompressorFrameListener$Http2DecompressorDecompressor);
        }
    }
}
