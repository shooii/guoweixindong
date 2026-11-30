package io.netty.handler.codec.http2;

import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Http2FrameCodec$2 implements Runnable {
    final /* synthetic */ Http2FrameCodec this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;
    final /* synthetic */ Object val$evt;

    public Http2FrameCodec$2(Http2FrameCodec http2FrameCodec, ChannelHandlerContext channelHandlerContext, Object obj) {
        this.this$0 = http2FrameCodec;
        this.val$ctx = channelHandlerContext;
        this.val$evt = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.val$ctx.fireUserEventTriggered(this.val$evt);
    }
}
