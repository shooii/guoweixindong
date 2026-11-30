package io.netty.handler.codec.http;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.CombinedChannelDuplexHandler;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpServerCodec extends CombinedChannelDuplexHandler<HttpRequestDecoder, HttpResponseEncoder> implements HttpServerUpgradeHandler$SourceCodec {
    private final Queue<HttpMethod> queue;

    public HttpServerCodec(int i, int i2, int i3, boolean z, int i4, boolean z2, boolean z3) {
        this.queue = new ArrayDeque();
        init(new HttpServerCodec$HttpServerRequestDecoder(this, i, i2, i3, z, i4, z2, z3), new HttpServerCodec$HttpServerResponseEncoder(this, null));
    }

    public static /* synthetic */ Queue access$100(HttpServerCodec httpServerCodec) {
        return httpServerCodec.queue;
    }

    @Override // io.netty.handler.codec.http.HttpServerUpgradeHandler$SourceCodec
    public void upgradeFrom(ChannelHandlerContext channelHandlerContext) {
        channelHandlerContext.pipeline().remove((ChannelHandler) this);
    }

    public HttpServerCodec(int i, int i2, int i3) {
        this.queue = new ArrayDeque();
        init(new HttpServerCodec$HttpServerRequestDecoder(this, i, i2, i3), new HttpServerCodec$HttpServerResponseEncoder(this, null));
    }

    public HttpServerCodec(int i, int i2, int i3, boolean z) {
        this.queue = new ArrayDeque();
        init(new HttpServerCodec$HttpServerRequestDecoder(this, i, i2, i3, z), new HttpServerCodec$HttpServerResponseEncoder(this, null));
    }

    public HttpServerCodec(int i, int i2, int i3, boolean z, int i4) {
        this.queue = new ArrayDeque();
        init(new HttpServerCodec$HttpServerRequestDecoder(this, i, i2, i3, z, i4), new HttpServerCodec$HttpServerResponseEncoder(this, null));
    }

    public HttpServerCodec(int i, int i2, int i3, boolean z, int i4, boolean z2) {
        this.queue = new ArrayDeque();
        init(new HttpServerCodec$HttpServerRequestDecoder(this, i, i2, i3, z, i4, z2), new HttpServerCodec$HttpServerResponseEncoder(this, null));
    }

    public HttpServerCodec() {
        this(4096, 8192, 8192);
    }
}
