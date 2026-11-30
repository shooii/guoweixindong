package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.TooLongFrameException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpObjectDecoder$LineParser extends HttpObjectDecoder$HeaderParser {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final /* synthetic */ HttpObjectDecoder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpObjectDecoder$LineParser(HttpObjectDecoder httpObjectDecoder, ByteBuf byteBuf, int i) {
        super(byteBuf, i);
        this.this$0 = httpObjectDecoder;
    }

    private boolean skipControlChars(ByteBuf byteBuf, int i, int i2) {
        int iMin = Math.min(this.maxLength, i);
        int iForEachByte = byteBuf.forEachByte(i2, iMin, HttpObjectDecoder.access$100());
        if (iForEachByte != -1) {
            byteBuf.readerIndex(iForEachByte);
            HttpObjectDecoder.access$002(this.this$0, HttpObjectDecoder$State.READ_INITIAL);
            return false;
        }
        byteBuf.skipBytes(iMin);
        int i3 = this.maxLength;
        if (i <= i3) {
            return true;
        }
        throw newException(i3);
    }

    @Override // io.netty.handler.codec.http.HttpObjectDecoder$HeaderParser
    public TooLongFrameException newException(int i) {
        return new TooLongHttpLineException("An HTTP line is larger than " + i + " bytes.");
    }

    @Override // io.netty.handler.codec.http.HttpObjectDecoder$HeaderParser
    public ByteBuf parse(ByteBuf byteBuf) {
        reset();
        int i = byteBuf.readableBytes();
        if (i == 0) {
            return null;
        }
        int i2 = byteBuf.readerIndex();
        if (HttpObjectDecoder.access$000(this.this$0) == HttpObjectDecoder$State.SKIP_CONTROL_CHARS && skipControlChars(byteBuf, i, i2)) {
            return null;
        }
        return super.parse(byteBuf);
    }
}
