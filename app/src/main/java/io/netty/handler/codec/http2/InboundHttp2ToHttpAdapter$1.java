package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBufAllocator;
import io.netty.handler.codec.http.FullHttpMessage;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpStatusClass;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InboundHttp2ToHttpAdapter$1 implements InboundHttp2ToHttpAdapter$ImmediateSendDetector {
    @Override // io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter$ImmediateSendDetector
    public FullHttpMessage copyIfNeeded(ByteBufAllocator byteBufAllocator, FullHttpMessage fullHttpMessage) {
        if (!(fullHttpMessage instanceof FullHttpRequest)) {
            return null;
        }
        FullHttpRequest fullHttpRequestMo56replace = ((FullHttpRequest) fullHttpMessage).mo56replace(byteBufAllocator.buffer(0));
        fullHttpRequestMo56replace.headers().remove(HttpHeaderNames.EXPECT);
        return fullHttpRequestMo56replace;
    }

    @Override // io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter$ImmediateSendDetector
    public boolean mustSendImmediately(FullHttpMessage fullHttpMessage) {
        if (fullHttpMessage instanceof FullHttpResponse) {
            return ((FullHttpResponse) fullHttpMessage).status().codeClass() == HttpStatusClass.INFORMATIONAL;
        }
        if (fullHttpMessage instanceof FullHttpRequest) {
            return fullHttpMessage.headers().contains(HttpHeaderNames.EXPECT);
        }
        return false;
    }
}
