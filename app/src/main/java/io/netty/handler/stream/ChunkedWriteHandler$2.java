package io.netty.handler.stream;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ChunkedWriteHandler$2 implements ChannelFutureListener {
    final /* synthetic */ ChunkedWriteHandler this$0;
    final /* synthetic */ ChunkedWriteHandler$PendingWrite val$currentWrite;

    public ChunkedWriteHandler$2(ChunkedWriteHandler chunkedWriteHandler, ChunkedWriteHandler$PendingWrite chunkedWriteHandler$PendingWrite) {
        this.this$0 = chunkedWriteHandler;
        this.val$currentWrite = chunkedWriteHandler$PendingWrite;
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }

    public void operationComplete(ChannelFuture channelFuture) {
        ChunkedWriteHandler.access$100(channelFuture, this.val$currentWrite);
    }
}
