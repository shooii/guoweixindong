package io.netty.handler.codec.base64;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteOrder;
import okio.Utf8;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Base64$Decoder implements ByteProcessor {
    private final byte[] b4;
    private int b4Posn;
    private byte[] decodabet;
    private ByteBuf dest;
    private int outBuffPosn;

    private Base64$Decoder() {
        this.b4 = new byte[4];
    }

    private static int decode4to3(byte[] bArr, ByteBuf byteBuf, int i, byte[] bArr2) {
        int i2;
        int i3;
        int i4;
        byte b = bArr[0];
        byte b2 = bArr[1];
        byte b3 = bArr[2];
        if (b3 == 61) {
            try {
                byteBuf.setByte(i, ((bArr2[b] & 255) << 2) | ((bArr2[b2] & 255) >>> 4));
                return 1;
            } catch (IndexOutOfBoundsException unused) {
                xm5.a("not encoded in Base64");
                return 0;
            }
        }
        byte b4 = bArr[3];
        if (b4 == 61) {
            byte b5 = bArr2[b2];
            try {
                if (byteBuf.order() == ByteOrder.BIG_ENDIAN) {
                    i4 = ((b5 & 15) << 4) | ((((bArr2[b] & Utf8.REPLACEMENT_BYTE) << 2) | ((b5 & 240) >> 4)) << 8) | ((bArr2[b3] & 252) >>> 2);
                } else {
                    i4 = ((((b5 & 15) << 4) | ((bArr2[b3] & 252) >>> 2)) << 8) | ((bArr2[b] & Utf8.REPLACEMENT_BYTE) << 2) | ((b5 & 240) >> 4);
                }
                byteBuf.setShort(i, i4);
                return 2;
            } catch (IndexOutOfBoundsException unused2) {
                xm5.a("not encoded in Base64");
                return 0;
            }
        }
        try {
            if (byteBuf.order() == ByteOrder.BIG_ENDIAN) {
                i2 = ((bArr2[b] & Utf8.REPLACEMENT_BYTE) << 18) | ((bArr2[b2] & 255) << 12) | ((bArr2[b3] & 255) << 6);
                i3 = bArr2[b4] & 255;
            } else {
                byte b6 = bArr2[b2];
                byte b7 = bArr2[b3];
                i2 = ((bArr2[b] & Utf8.REPLACEMENT_BYTE) << 2) | ((b6 & 15) << 12) | ((b6 & 240) >>> 4) | ((b7 & 3) << 22) | ((b7 & 252) << 6);
                i3 = (bArr2[b4] & 255) << 16;
            }
            byteBuf.setMedium(i, i3 | i2);
            return 3;
        } catch (IndexOutOfBoundsException unused3) {
            xm5.a("not encoded in Base64");
            return 0;
        }
    }

    public ByteBuf decode(ByteBuf byteBuf, int i, int i2, ByteBufAllocator byteBufAllocator, Base64Dialect base64Dialect) {
        this.dest = byteBufAllocator.buffer(Base64.decodedBufferSize(i2)).order(byteBuf.order());
        this.decodabet = Base64.access$100(base64Dialect);
        try {
            byteBuf.forEachByte(i, i2, this);
            return this.dest.slice(0, this.outBuffPosn);
        } catch (Throwable th) {
            this.dest.release();
            PlatformDependent.throwException(th);
            return null;
        }
    }

    @Override // io.netty.util.ByteProcessor
    public boolean process(byte b) throws Exception {
        byte[] bArr;
        byte b2;
        if (b <= 0 || (b2 = (bArr = this.decodabet)[b]) < -5) {
            f44.a("invalid Base64 input character: ", (short) (b & 255), " (decimal)");
            return false;
        }
        if (b2 >= -1) {
            byte[] bArr2 = this.b4;
            int i = this.b4Posn;
            int i2 = i + 1;
            this.b4Posn = i2;
            bArr2[i] = b;
            if (i2 > 3) {
                int i3 = this.outBuffPosn;
                this.outBuffPosn = i3 + decode4to3(bArr2, this.dest, i3, bArr);
                this.b4Posn = 0;
                return b != 61;
            }
        }
        return true;
    }

    public /* synthetic */ Base64$Decoder(Base64$1 base64$1) {
        this();
    }
}
