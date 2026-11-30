package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SslClientHelloHandler$1<T> implements FutureListener<T> {
    final /* synthetic */ SslClientHelloHandler this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;
    final /* synthetic */ ByteBuf val$finalClientHello;

    public SslClientHelloHandler$1(SslClientHelloHandler sslClientHelloHandler, ByteBuf byteBuf, ChannelHandlerContext channelHandlerContext) {
        this.this$0 = sslClientHelloHandler;
        this.val$finalClientHello = byteBuf;
        this.val$ctx = channelHandlerContext;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<T> future) {
        SslClientHelloHandler.access$000(this.val$finalClientHello);
        try {
            SslClientHelloHandler.access$102(this.this$0, false);
            try {
                this.this$0.onLookupComplete(this.val$ctx, future);
            } catch (DecoderException e) {
                this.val$ctx.fireExceptionCaught(e);
            } catch (Exception e2) {
                this.val$ctx.fireExceptionCaught(new DecoderException(e2));
            } catch (Throwable th) {
                this.val$ctx.fireExceptionCaught(th);
            }
            if (SslClientHelloHandler.access$200(this.this$0)) {
                SslClientHelloHandler.access$202(this.this$0, false);
                this.val$ctx.read();
            }
        } catch (Throwable th2) {
            if (SslClientHelloHandler.access$200(this.this$0)) {
                SslClientHelloHandler.access$202(this.this$0, false);
                this.val$ctx.read();
            }
            throw th2;
        }
    }
}
