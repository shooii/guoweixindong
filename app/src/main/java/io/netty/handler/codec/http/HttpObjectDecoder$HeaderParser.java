package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.TooLongFrameException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class HttpObjectDecoder$HeaderParser {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected final int maxLength;
    protected final ByteBuf seq;
    int size;

    public HttpObjectDecoder$HeaderParser(ByteBuf byteBuf, int i) {
        this.seq = byteBuf;
        this.maxLength = i;
    }

    public TooLongFrameException newException(int i) {
        return new TooLongHttpHeaderException("HTTP header is larger than " + i + " bytes.");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    public ByteBuf parse(ByteBuf byteBuf) {
        int i;
        int i2 = byteBuf.readableBytes();
        int i3 = byteBuf.readerIndex();
        int i4 = this.maxLength - this.size;
        int iIndexOf = byteBuf.indexOf(i3, ((int) Math.min(((long) i4) + 2, i2)) + i3, (byte) 10);
        if (iIndexOf == -1) {
            if (i2 <= i4) {
                return null;
            }
            throw newException(this.maxLength);
        }
        if (iIndexOf > i3) {
            i = iIndexOf - 1;
            if (byteBuf.getByte(i) != 13) {
                i = iIndexOf;
            }
        } else {
            i = iIndexOf;
        }
        int i5 = i - i3;
        if (i5 == 0) {
            this.seq.clear();
            byteBuf.readerIndex(iIndexOf + 1);
            return this.seq;
        }
        int i6 = this.size + i5;
        int i7 = this.maxLength;
        if (i6 > i7) {
            throw newException(i7);
        }
        this.size = i6;
        this.seq.clear();
        this.seq.writeBytes(byteBuf, i3, i5);
        byteBuf.readerIndex(iIndexOf + 1);
        return this.seq;
    }

    public void reset() {
        this.size = 0;
    }
}
