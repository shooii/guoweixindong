package io.netty.handler.codec.compression;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class JZlibEncoder$2 implements Runnable {
    final /* synthetic */ JZlibEncoder this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;
    final /* synthetic */ ChannelPromise val$promise;

    public JZlibEncoder$2(JZlibEncoder jZlibEncoder, ChannelPromise channelPromise, ChannelHandlerContext channelHandlerContext) {
        this.this$0 = jZlibEncoder;
        this.val$promise = channelPromise;
        this.val$ctx = channelHandlerContext;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.val$promise.isDone()) {
            return;
        }
        this.val$ctx.close(this.val$promise);
    }
}
