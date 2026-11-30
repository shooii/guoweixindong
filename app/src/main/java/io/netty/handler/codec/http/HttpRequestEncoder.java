package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.util.CharsetUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class HttpRequestEncoder extends HttpObjectEncoder<HttpRequest> {
    private static final char QUESTION_MARK = '?';
    private static final char SLASH = '/';
    private static final int SLASH_AND_SPACE_SHORT = 12064;
    private static final int SPACE_SLASH_AND_SPACE_MEDIUM = 2109216;

    @Override // io.netty.handler.codec.http.HttpObjectEncoder, io.netty.handler.codec.MessageToMessageEncoder
    public boolean acceptOutboundMessage(Object obj) throws Exception {
        return super.acceptOutboundMessage(obj) && !(obj instanceof HttpResponse);
    }

    public void encodeInitialLine(ByteBuf byteBuf, HttpRequest httpRequest) throws Exception {
        ByteBufUtil.copy(httpRequest.method().asciiName(), byteBuf);
        String strUri = httpRequest.uri();
        if (strUri.isEmpty()) {
            ByteBufUtil.writeMediumBE(byteBuf, SPACE_SLASH_AND_SPACE_MEDIUM);
        } else {
            int iIndexOf = strUri.indexOf("://");
            boolean z = false;
            CharSequence charSequenceInsert = strUri;
            if (iIndexOf != -1) {
                char cCharAt = strUri.charAt(0);
                charSequenceInsert = strUri;
                if (cCharAt != '/') {
                    int i = iIndexOf + 3;
                    int iIndexOf2 = strUri.indexOf(63, i);
                    if (iIndexOf2 == -1) {
                        int iLastIndexOf = strUri.lastIndexOf(47);
                        charSequenceInsert = strUri;
                        if (iLastIndexOf < i) {
                            z = true;
                            charSequenceInsert = strUri;
                        }
                    } else {
                        int iLastIndexOf2 = strUri.lastIndexOf(47, iIndexOf2);
                        charSequenceInsert = strUri;
                        if (iLastIndexOf2 < i) {
                            charSequenceInsert = new StringBuilder(strUri).insert(iIndexOf2, SLASH);
                        }
                    }
                }
            }
            byteBuf.writeByte(32).writeCharSequence(charSequenceInsert, CharsetUtil.UTF_8);
            if (z) {
                ByteBufUtil.writeShortBE(byteBuf, SLASH_AND_SPACE_SHORT);
            } else {
                byteBuf.writeByte(32);
            }
        }
        httpRequest.protocolVersion().encode(byteBuf);
        ByteBufUtil.writeShortBE(byteBuf, 3338);
    }

    @Override // io.netty.handler.codec.http.HttpObjectEncoder
    public /* bridge */ /* synthetic */ void encodeInitialLine(ByteBuf byteBuf, HttpMessage httpMessage) throws Exception {
        encodeInitialLine(byteBuf, (HttpRequest) httpMessage);
    }
}
