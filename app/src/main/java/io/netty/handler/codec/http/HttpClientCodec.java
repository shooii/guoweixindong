package io.netty.handler.codec.http;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.CombinedChannelDuplexHandler;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpClientCodec extends CombinedChannelDuplexHandler<HttpResponseDecoder, HttpRequestEncoder> implements HttpClientUpgradeHandler$SourceCodec {
    public static final boolean DEFAULT_FAIL_ON_MISSING_RESPONSE = false;
    public static final boolean DEFAULT_PARSE_HTTP_AFTER_CONNECT_REQUEST = false;
    private boolean done;
    private final boolean failOnMissingResponse;
    private final boolean parseHttpAfterConnectRequest;
    private final Queue<HttpMethod> queue;
    private final AtomicLong requestResponseCounter;

    public HttpClientCodec(int i, int i2, int i3, boolean z, boolean z2, int i4, boolean z3, boolean z4, boolean z5) {
        this.queue = new ArrayDeque();
        this.requestResponseCounter = new AtomicLong();
        init(new HttpClientCodec$Decoder(this, i, i2, i3, z2, i4, z4, z5), new HttpClientCodec$Encoder(this, null));
        this.parseHttpAfterConnectRequest = z3;
        this.failOnMissingResponse = z;
    }

    public static /* synthetic */ Queue access$100(HttpClientCodec httpClientCodec) {
        return httpClientCodec.queue;
    }

    public static /* synthetic */ boolean access$200(HttpClientCodec httpClientCodec) {
        return httpClientCodec.failOnMissingResponse;
    }

    public static /* synthetic */ boolean access$300(HttpClientCodec httpClientCodec) {
        return httpClientCodec.done;
    }

    public static /* synthetic */ boolean access$302(HttpClientCodec httpClientCodec, boolean z) {
        httpClientCodec.done = z;
        return z;
    }

    public static /* synthetic */ AtomicLong access$400(HttpClientCodec httpClientCodec) {
        return httpClientCodec.requestResponseCounter;
    }

    public static /* synthetic */ boolean access$500(HttpClientCodec httpClientCodec) {
        return httpClientCodec.parseHttpAfterConnectRequest;
    }

    public boolean isSingleDecode() {
        return ((HttpResponseDecoder) inboundHandler()).isSingleDecode();
    }

    @Override // io.netty.handler.codec.http.HttpClientUpgradeHandler$SourceCodec
    public void prepareUpgradeFrom(ChannelHandlerContext channelHandlerContext) {
        ((HttpClientCodec$Encoder) outboundHandler()).upgraded = true;
    }

    public void setSingleDecode(boolean z) {
        ((HttpResponseDecoder) inboundHandler()).setSingleDecode(z);
    }

    @Override // io.netty.handler.codec.http.HttpClientUpgradeHandler$SourceCodec
    public void upgradeFrom(ChannelHandlerContext channelHandlerContext) {
        channelHandlerContext.pipeline().remove((ChannelHandler) this);
    }

    public HttpClientCodec(int i, int i2, int i3) {
        this(i, i2, i3, false);
    }

    public HttpClientCodec(int i, int i2, int i3, boolean z) {
        this(i, i2, i3, z, true);
    }

    public HttpClientCodec(int i, int i2, int i3, boolean z, boolean z2) {
        this(i, i2, i3, z, z2, false);
    }

    public HttpClientCodec(int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        this.queue = new ArrayDeque();
        this.requestResponseCounter = new AtomicLong();
        init(new HttpClientCodec$Decoder(this, i, i2, i3, z2), new HttpClientCodec$Encoder(this, null));
        this.failOnMissingResponse = z;
        this.parseHttpAfterConnectRequest = z3;
    }

    public HttpClientCodec(int i, int i2, int i3, boolean z, boolean z2, int i4) {
        this(i, i2, i3, z, z2, i4, false);
    }

    public HttpClientCodec(int i, int i2, int i3, boolean z, boolean z2, int i4, boolean z3) {
        this(i, i2, i3, z, z2, i4, z3, false);
    }

    public HttpClientCodec(int i, int i2, int i3, boolean z, boolean z2, int i4, boolean z3, boolean z4) {
        this(i, i2, i3, z, z2, i4, z3, z4, true);
    }

    public HttpClientCodec() {
        this(4096, 8192, 8192, false);
    }
}
