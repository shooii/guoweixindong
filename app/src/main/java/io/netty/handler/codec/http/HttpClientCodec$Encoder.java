package io.netty.handler.codec.http;

import io.netty.channel.ChannelHandlerContext;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpClientCodec$Encoder extends HttpRequestEncoder {
    final /* synthetic */ HttpClientCodec this$0;
    boolean upgraded;

    private HttpClientCodec$Encoder(HttpClientCodec httpClientCodec) {
        this.this$0 = httpClientCodec;
    }

    @Override // io.netty.handler.codec.http.HttpObjectEncoder, io.netty.handler.codec.MessageToMessageEncoder
    public void encode(ChannelHandlerContext channelHandlerContext, Object obj, List<Object> list) throws Exception {
        if (this.upgraded) {
            list.add(obj);
            return;
        }
        if (obj instanceof HttpRequest) {
            HttpClientCodec.access$100(this.this$0).offer(((HttpRequest) obj).method());
        }
        super.encode(channelHandlerContext, obj, list);
        if (HttpClientCodec.access$200(this.this$0) && !HttpClientCodec.access$300(this.this$0) && (obj instanceof LastHttpContent)) {
            HttpClientCodec.access$400(this.this$0).incrementAndGet();
        }
    }

    public /* synthetic */ HttpClientCodec$Encoder(HttpClientCodec httpClientCodec, HttpClientCodec$1 httpClientCodec$1) {
        this(httpClientCodec);
    }
}
