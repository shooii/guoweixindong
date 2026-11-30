package io.netty.channel.kqueue;

import io.netty.util.concurrent.GlobalEventExecutor;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class KQueueSocketChannel$KQueueSocketChannelUnsafe extends AbstractKQueueStreamChannel$KQueueStreamUnsafe {
    final /* synthetic */ KQueueSocketChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private KQueueSocketChannel$KQueueSocketChannelUnsafe(KQueueSocketChannel kQueueSocketChannel) {
        super(kQueueSocketChannel);
        this.this$0 = kQueueSocketChannel;
    }

    @Override // io.netty.channel.kqueue.AbstractKQueueStreamChannel$KQueueStreamUnsafe, io.netty.channel.AbstractChannel$AbstractUnsafe
    public Executor prepareToClose() {
        try {
            if (!this.this$0.isOpen() || this.this$0.config().getSoLinger() <= 0) {
                return null;
            }
            ((KQueueEventLoop) this.this$0.eventLoop()).remove(this.this$0);
            return GlobalEventExecutor.INSTANCE;
        } catch (Throwable unused) {
            return null;
        }
    }

    public /* synthetic */ KQueueSocketChannel$KQueueSocketChannelUnsafe(KQueueSocketChannel kQueueSocketChannel, KQueueSocketChannel$1 kQueueSocketChannel$1) {
        this(kQueueSocketChannel);
    }
}
