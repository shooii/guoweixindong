package io.netty.channel;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ThreadPerChannelEventLoopGroup$1 implements FutureListener<Object> {
    final /* synthetic */ ThreadPerChannelEventLoopGroup this$0;

    public ThreadPerChannelEventLoopGroup$1(ThreadPerChannelEventLoopGroup threadPerChannelEventLoopGroup) {
        this.this$0 = threadPerChannelEventLoopGroup;
    }

    public void operationComplete(Future<Object> future) throws Exception {
        if (this.this$0.isTerminated()) {
            ThreadPerChannelEventLoopGroup.access$000(this.this$0).trySuccess((Object) null);
        }
    }
}
