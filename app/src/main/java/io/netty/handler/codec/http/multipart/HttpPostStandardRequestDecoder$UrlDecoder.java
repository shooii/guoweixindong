package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpPostStandardRequestDecoder$UrlDecoder implements ByteProcessor {
    private byte hiByte;
    private int nextEscapedIdx;
    private final ByteBuf output;

    public HttpPostStandardRequestDecoder$UrlDecoder(ByteBuf byteBuf) {
        this.output = byteBuf;
    }

    public static /* synthetic */ int access$100(HttpPostStandardRequestDecoder$UrlDecoder httpPostStandardRequestDecoder$UrlDecoder) {
        return httpPostStandardRequestDecoder$UrlDecoder.nextEscapedIdx;
    }

    @Override // io.netty.util.ByteProcessor
    public boolean process(byte b) {
        int i = this.nextEscapedIdx;
        if (i != 0) {
            if (i == 1) {
                this.hiByte = b;
                this.nextEscapedIdx = i + 1;
            } else {
                int iDecodeHexNibble = StringUtil.decodeHexNibble((char) this.hiByte);
                int iDecodeHexNibble2 = StringUtil.decodeHexNibble((char) b);
                if (iDecodeHexNibble == -1 || iDecodeHexNibble2 == -1) {
                    this.nextEscapedIdx++;
                    return false;
                }
                this.output.writeByte((iDecodeHexNibble << 4) + iDecodeHexNibble2);
                this.nextEscapedIdx = 0;
            }
        } else if (b == 37) {
            this.nextEscapedIdx = 1;
        } else {
            ByteBuf byteBuf = this.output;
            if (b == 43) {
                byteBuf.writeByte(32);
            } else {
                byteBuf.writeByte(b);
            }
        }
        return true;
    }
}
