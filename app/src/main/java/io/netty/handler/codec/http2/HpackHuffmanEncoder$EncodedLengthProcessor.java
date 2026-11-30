package io.netty.handler.codec.http2;

import io.netty.util.ByteProcessor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HpackHuffmanEncoder$EncodedLengthProcessor implements ByteProcessor {
    private long len;
    final /* synthetic */ HpackHuffmanEncoder this$0;

    private HpackHuffmanEncoder$EncodedLengthProcessor(HpackHuffmanEncoder hpackHuffmanEncoder) {
        this.this$0 = hpackHuffmanEncoder;
    }

    public int length() {
        return (int) ((this.len + 7) >> 3);
    }

    @Override // io.netty.util.ByteProcessor
    public boolean process(byte b) {
        this.len += (long) HpackHuffmanEncoder.access$200(this.this$0)[b & 255];
        return true;
    }

    public void reset() {
        this.len = 0L;
    }

    public /* synthetic */ HpackHuffmanEncoder$EncodedLengthProcessor(HpackHuffmanEncoder hpackHuffmanEncoder, HpackHuffmanEncoder$1 hpackHuffmanEncoder$1) {
        this(hpackHuffmanEncoder);
    }
}
