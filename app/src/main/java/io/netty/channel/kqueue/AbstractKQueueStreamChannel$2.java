package io.netty.channel.kqueue;

import io.netty.channel.AbstractChannel$AbstractUnsafe;
import io.netty.channel.ChannelPromise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractKQueueStreamChannel$2 implements Runnable {
    final /* synthetic */ AbstractKQueueStreamChannel this$0;
    final /* synthetic */ ChannelPromise val$promise;

    public AbstractKQueueStreamChannel$2(AbstractKQueueStreamChannel abstractKQueueStreamChannel, ChannelPromise channelPromise) {
        this.this$0 = abstractKQueueStreamChannel;
        this.val$promise = channelPromise;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((AbstractChannel$AbstractUnsafe) this.this$0.unsafe()).shutdownOutput(this.val$promise);
    }
}
