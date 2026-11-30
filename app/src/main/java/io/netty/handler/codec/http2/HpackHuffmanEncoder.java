package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.util.AsciiString;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class HpackHuffmanEncoder {
    private final int[] codes;
    private final HpackHuffmanEncoder$EncodeProcessor encodeProcessor;
    private final HpackHuffmanEncoder$EncodedLengthProcessor encodedLengthProcessor;
    private final byte[] lengths;

    private HpackHuffmanEncoder(int[] iArr, byte[] bArr) {
        this.encodedLengthProcessor = new HpackHuffmanEncoder$EncodedLengthProcessor(this, null);
        this.encodeProcessor = new HpackHuffmanEncoder$EncodeProcessor(this, null);
        this.codes = iArr;
        this.lengths = bArr;
    }

    public static /* synthetic */ byte[] access$200(HpackHuffmanEncoder hpackHuffmanEncoder) {
        return hpackHuffmanEncoder.lengths;
    }

    public static /* synthetic */ int[] access$300(HpackHuffmanEncoder hpackHuffmanEncoder) {
        return hpackHuffmanEncoder.codes;
    }

    private void encodeSlowPath(ByteBuf byteBuf, CharSequence charSequence) {
        long j = 0;
        int i = 0;
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            int iCharAt = charSequence.charAt(i2) & 255;
            int i3 = this.codes[iCharAt];
            byte b = this.lengths[iCharAt];
            j = (j << b) | ((long) i3);
            i += b;
            while (i >= 8) {
                i -= 8;
                byteBuf.writeByte((int) (j >> i));
            }
        }
        if (i > 0) {
            byteBuf.writeByte((int) ((j << (8 - i)) | ((long) (DnsRecord.CLASS_ANY >>> i))));
        }
    }

    private int getEncodedLengthSlowPath(CharSequence charSequence) {
        long j = 0;
        for (int i = 0; i < charSequence.length(); i++) {
            j += (long) this.lengths[charSequence.charAt(i) & 255];
        }
        return (int) ((j + 7) >> 3);
    }

    public void encode(ByteBuf byteBuf, CharSequence charSequence) {
        ObjectUtil.checkNotNull(byteBuf, "out");
        if (!(charSequence instanceof AsciiString)) {
            encodeSlowPath(byteBuf, charSequence);
            return;
        }
        AsciiString asciiString = (AsciiString) charSequence;
        try {
            try {
                HpackHuffmanEncoder$EncodeProcessor hpackHuffmanEncoder$EncodeProcessor = this.encodeProcessor;
                hpackHuffmanEncoder$EncodeProcessor.out = byteBuf;
                asciiString.forEachByte(hpackHuffmanEncoder$EncodeProcessor);
            } catch (Exception e) {
                PlatformDependent.throwException(e);
            }
        } finally {
            this.encodeProcessor.end();
        }
    }

    public int getEncodedLength(CharSequence charSequence) {
        if (!(charSequence instanceof AsciiString)) {
            return getEncodedLengthSlowPath(charSequence);
        }
        AsciiString asciiString = (AsciiString) charSequence;
        try {
            this.encodedLengthProcessor.reset();
            asciiString.forEachByte(this.encodedLengthProcessor);
            return this.encodedLengthProcessor.length();
        } catch (Exception e) {
            PlatformDependent.throwException(e);
            return -1;
        }
    }

    public HpackHuffmanEncoder() {
        this(HpackUtil.HUFFMAN_CODES, HpackUtil.HUFFMAN_CODE_LENGTHS);
    }
}
