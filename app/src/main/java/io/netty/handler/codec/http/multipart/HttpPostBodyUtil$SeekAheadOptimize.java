package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class HttpPostBodyUtil$SeekAheadOptimize {
    ByteBuf buffer;
    byte[] bytes;
    int limit;
    int origPos;
    int pos;
    int readerIndex;

    public HttpPostBodyUtil$SeekAheadOptimize(ByteBuf byteBuf) {
        if (!byteBuf.hasArray()) {
            xm5.a("buffer hasn't backing byte array");
            throw null;
        }
        this.buffer = byteBuf;
        this.bytes = byteBuf.array();
        this.readerIndex = byteBuf.readerIndex();
        int iArrayOffset = byteBuf.arrayOffset() + this.readerIndex;
        this.pos = iArrayOffset;
        this.origPos = iArrayOffset;
        this.limit = byteBuf.arrayOffset() + byteBuf.writerIndex();
    }

    public int getReadPosition(int i) {
        return (i - this.origPos) + this.readerIndex;
    }

    public void setReadPosition(int i) {
        int i2 = this.pos - i;
        this.pos = i2;
        int readPosition = getReadPosition(i2);
        this.readerIndex = readPosition;
        this.buffer.readerIndex(readPosition);
    }
}
