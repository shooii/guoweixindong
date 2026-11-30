package io.netty.channel;

import java.nio.channels.ClosedChannelException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractChannel$AbstractUnsafe$5 implements Runnable {
    final /* synthetic */ AbstractChannel$AbstractUnsafe this$1;
    final /* synthetic */ Throwable val$cause;
    final /* synthetic */ ClosedChannelException val$closeCause;
    final /* synthetic */ boolean val$notify;
    final /* synthetic */ ChannelOutboundBuffer val$outboundBuffer;
    final /* synthetic */ ChannelPromise val$promise;
    final /* synthetic */ boolean val$wasActive;

    public AbstractChannel$AbstractUnsafe$5(AbstractChannel$AbstractUnsafe abstractChannel$AbstractUnsafe, ChannelPromise channelPromise, ChannelOutboundBuffer channelOutboundBuffer, Throwable th, boolean z, ClosedChannelException closedChannelException, boolean z2) {
        this.this$1 = abstractChannel$AbstractUnsafe;
        this.val$promise = channelPromise;
        this.val$outboundBuffer = channelOutboundBuffer;
        this.val$cause = th;
        this.val$notify = z;
        this.val$closeCause = closedChannelException;
        this.val$wasActive = z2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            AbstractChannel$AbstractUnsafe.access$900(this.this$1, this.val$promise);
        } finally {
            AbstractChannel$AbstractUnsafe.access$1100(this.this$1, new AbstractChannel$AbstractUnsafe$5$1(this));
        }
    }
}
