package io.netty.handler.stream;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ChunkedWriteHandler$3 implements ChannelFutureListener {
    final /* synthetic */ ChunkedWriteHandler this$0;
    final /* synthetic */ ChunkedWriteHandler$PendingWrite val$currentWrite;
    final /* synthetic */ boolean val$resume;

    public ChunkedWriteHandler$3(ChunkedWriteHandler chunkedWriteHandler, ChunkedWriteHandler$PendingWrite chunkedWriteHandler$PendingWrite, boolean z) {
        this.this$0 = chunkedWriteHandler;
        this.val$currentWrite = chunkedWriteHandler$PendingWrite;
        this.val$resume = z;
    }

    public void operationComplete(ChannelFuture channelFuture) {
        ChunkedWriteHandler.access$200(this.this$0, channelFuture, this.val$currentWrite, this.val$resume);
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
