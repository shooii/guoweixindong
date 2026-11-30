package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpServerCodec$HttpServerRequestDecoder extends HttpRequestDecoder {
    final /* synthetic */ HttpServerCodec this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpServerCodec$HttpServerRequestDecoder(HttpServerCodec httpServerCodec, int i, int i2, int i3, boolean z, int i4, boolean z2, boolean z3) {
        super(i, i2, i3, z, i4, z2, z3);
        this.this$0 = httpServerCodec;
    }

    @Override // io.netty.handler.codec.http.HttpObjectDecoder, io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        super.decode(channelHandlerContext, byteBuf, list);
        int size = list.size();
        for (int size2 = list.size(); size2 < size; size2++) {
            Object obj = list.get(size2);
            if (obj instanceof HttpRequest) {
                HttpServerCodec.access$100(this.this$0).add(((HttpRequest) obj).method());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpServerCodec$HttpServerRequestDecoder(HttpServerCodec httpServerCodec, int i, int i2, int i3, boolean z) {
        super(i, i2, i3, z);
        this.this$0 = httpServerCodec;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpServerCodec$HttpServerRequestDecoder(HttpServerCodec httpServerCodec, int i, int i2, int i3, boolean z, int i4) {
        super(i, i2, i3, z, i4);
        this.this$0 = httpServerCodec;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpServerCodec$HttpServerRequestDecoder(HttpServerCodec httpServerCodec, int i, int i2, int i3, boolean z, int i4, boolean z2) {
        super(i, i2, i3, z, i4, z2);
        this.this$0 = httpServerCodec;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpServerCodec$HttpServerRequestDecoder(HttpServerCodec httpServerCodec, int i, int i2, int i3) {
        super(i, i2, i3);
        this.this$0 = httpServerCodec;
    }
}
