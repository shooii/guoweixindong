package io.netty.handler.codec.http2;

import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Http2PromisedRequestVerifier$1 implements Http2PromisedRequestVerifier {
    @Override // io.netty.handler.codec.http2.Http2PromisedRequestVerifier
    public boolean isAuthoritative(ChannelHandlerContext channelHandlerContext, Http2Headers http2Headers) {
        return true;
    }

    @Override // io.netty.handler.codec.http2.Http2PromisedRequestVerifier
    public boolean isCacheable(Http2Headers http2Headers) {
        return true;
    }

    @Override // io.netty.handler.codec.http2.Http2PromisedRequestVerifier
    public boolean isSafe(Http2Headers http2Headers) {
        return true;
    }
}
