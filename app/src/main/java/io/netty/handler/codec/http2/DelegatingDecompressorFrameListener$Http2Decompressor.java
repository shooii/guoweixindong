package io.netty.handler.codec.http2;

import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DelegatingDecompressorFrameListener$Http2Decompressor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private int compressed;
    private int decompressed;
    private final EmbeddedChannel decompressor;

    public DelegatingDecompressorFrameListener$Http2Decompressor(EmbeddedChannel embeddedChannel) {
        this.decompressor = embeddedChannel;
    }

    public int consumeBytes(int i, int i2) throws Http2Exception {
        ObjectUtil.checkPositiveOrZero(i2, "decompressedBytes");
        int i3 = this.decompressed;
        if (i3 - i2 < 0) {
            throw Http2Exception.streamError(i, Http2Error.INTERNAL_ERROR, "Attempting to return too many bytes for stream %d. decompressed: %d decompressedBytes: %d", Integer.valueOf(i), Integer.valueOf(this.decompressed), Integer.valueOf(i2));
        }
        double d = ((double) i2) / ((double) i3);
        int i4 = this.compressed;
        int iMin = Math.min(i4, (int) Math.ceil(((double) i4) * d));
        int i5 = this.compressed;
        if (i5 - iMin < 0) {
            throw Http2Exception.streamError(i, Http2Error.INTERNAL_ERROR, "overflow when converting decompressed bytes to compressed bytes for stream %d.decompressedBytes: %d decompressed: %d compressed: %d consumedCompressed: %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(this.decompressed), Integer.valueOf(this.compressed), Integer.valueOf(iMin));
        }
        this.decompressed -= i2;
        this.compressed = i5 - iMin;
        return iMin;
    }

    public EmbeddedChannel decompressor() {
        return this.decompressor;
    }

    public void incrementCompressedBytes(int i) {
        this.compressed += i;
    }

    public void incrementDecompressedBytes(int i) {
        this.decompressed += i;
    }
}
