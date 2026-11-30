package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.util.ByteProcessor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HpackHuffmanEncoder$EncodeProcessor implements ByteProcessor {
    private long current;
    private int n;
    ByteBuf out;
    final /* synthetic */ HpackHuffmanEncoder this$0;

    private HpackHuffmanEncoder$EncodeProcessor(HpackHuffmanEncoder hpackHuffmanEncoder) {
        this.this$0 = hpackHuffmanEncoder;
    }

    public void end() {
        try {
            int i = this.n;
            if (i > 0) {
                long j = (this.current << (8 - i)) | ((long) (DnsRecord.CLASS_ANY >>> i));
                this.current = j;
                this.out.writeByte((int) j);
            }
        } finally {
            this.out = null;
            this.current = 0L;
            this.n = 0;
        }
    }

    @Override // io.netty.util.ByteProcessor
    public boolean process(byte b) {
        int i = b & 255;
        byte b2 = HpackHuffmanEncoder.access$200(this.this$0)[i];
        long j = this.current << b2;
        this.current = j;
        this.current = j | ((long) HpackHuffmanEncoder.access$300(this.this$0)[i]);
        this.n += b2;
        while (true) {
            int i2 = this.n;
            if (i2 < 8) {
                return true;
            }
            int i3 = i2 - 8;
            this.n = i3;
            this.out.writeByte((int) (this.current >> i3));
        }
    }

    public /* synthetic */ HpackHuffmanEncoder$EncodeProcessor(HpackHuffmanEncoder hpackHuffmanEncoder, HpackHuffmanEncoder$1 hpackHuffmanEncoder$1) {
        this(hpackHuffmanEncoder);
    }
}
