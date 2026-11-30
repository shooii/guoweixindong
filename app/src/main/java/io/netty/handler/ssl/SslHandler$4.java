package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SslHandler$4 implements Runnable {
    final /* synthetic */ SslHandler this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;
    final /* synthetic */ ByteBuf val$decodedOut;

    public SslHandler$4(SslHandler sslHandler, ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) {
        this.this$0 = sslHandler;
        this.val$ctx = channelHandlerContext;
        this.val$decodedOut = byteBuf;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.val$ctx.fireChannelRead(this.val$decodedOut);
    }
}
