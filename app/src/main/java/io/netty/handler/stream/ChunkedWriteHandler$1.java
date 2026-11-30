package io.netty.handler.stream;

import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ChunkedWriteHandler$1 implements Runnable {
    final /* synthetic */ ChunkedWriteHandler this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;

    public ChunkedWriteHandler$1(ChunkedWriteHandler chunkedWriteHandler, ChannelHandlerContext channelHandlerContext) {
        this.this$0 = chunkedWriteHandler;
        this.val$ctx = channelHandlerContext;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChunkedWriteHandler.access$000(this.this$0, this.val$ctx);
    }
}
