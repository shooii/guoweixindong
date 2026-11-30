package io.netty.channel.epoll;

import io.netty.util.concurrent.GlobalEventExecutor;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class EpollSocketChannel$EpollSocketChannelUnsafe extends AbstractEpollStreamChannel$EpollStreamUnsafe {
    final /* synthetic */ EpollSocketChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private EpollSocketChannel$EpollSocketChannelUnsafe(EpollSocketChannel epollSocketChannel) {
        super(epollSocketChannel);
        this.this$0 = epollSocketChannel;
    }

    @Override // io.netty.channel.epoll.AbstractEpollStreamChannel$EpollStreamUnsafe, io.netty.channel.AbstractChannel$AbstractUnsafe
    public Executor prepareToClose() {
        try {
            if (!this.this$0.isOpen() || this.this$0.config().getSoLinger() <= 0) {
                return null;
            }
            ((EpollEventLoop) this.this$0.eventLoop()).remove(this.this$0);
            return GlobalEventExecutor.INSTANCE;
        } catch (Throwable unused) {
            return null;
        }
    }

    public /* synthetic */ EpollSocketChannel$EpollSocketChannelUnsafe(EpollSocketChannel epollSocketChannel, EpollSocketChannel$1 epollSocketChannel$1) {
        this(epollSocketChannel);
    }
}
