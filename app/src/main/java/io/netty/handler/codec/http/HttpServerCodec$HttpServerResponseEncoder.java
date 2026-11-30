package io.netty.handler.codec.http;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpServerCodec$HttpServerResponseEncoder extends HttpResponseEncoder {
    private HttpMethod method;
    final /* synthetic */ HttpServerCodec this$0;

    private HttpServerCodec$HttpServerResponseEncoder(HttpServerCodec httpServerCodec) {
        this.this$0 = httpServerCodec;
    }

    @Override // io.netty.handler.codec.http.HttpResponseEncoder
    public boolean isContentAlwaysEmpty(HttpResponse httpResponse) {
        HttpMethod httpMethod = (HttpMethod) HttpServerCodec.access$100(this.this$0).poll();
        this.method = httpMethod;
        return HttpMethod.HEAD.equals(httpMethod) || super.isContentAlwaysEmpty(httpResponse);
    }

    @Override // io.netty.handler.codec.http.HttpResponseEncoder
    public void sanitizeHeadersBeforeEncode(HttpResponse httpResponse, boolean z) {
        if (!z && HttpMethod.CONNECT.equals(this.method) && httpResponse.status().codeClass() == HttpStatusClass.SUCCESS) {
            httpResponse.headers().remove(HttpHeaderNames.TRANSFER_ENCODING);
        } else {
            super.sanitizeHeadersBeforeEncode(httpResponse, z);
        }
    }

    public /* synthetic */ HttpServerCodec$HttpServerResponseEncoder(HttpServerCodec httpServerCodec, HttpServerCodec$1 httpServerCodec$1) {
        this(httpServerCodec);
    }

    @Override // io.netty.handler.codec.http.HttpResponseEncoder, io.netty.handler.codec.http.HttpObjectEncoder
    public /* bridge */ /* synthetic */ boolean isContentAlwaysEmpty(HttpMessage httpMessage) {
        return isContentAlwaysEmpty((HttpResponse) httpMessage);
    }

    @Override // io.netty.handler.codec.http.HttpResponseEncoder, io.netty.handler.codec.http.HttpObjectEncoder
    public /* bridge */ /* synthetic */ void sanitizeHeadersBeforeEncode(HttpMessage httpMessage, boolean z) {
        sanitizeHeadersBeforeEncode((HttpResponse) httpMessage, z);
    }
}
