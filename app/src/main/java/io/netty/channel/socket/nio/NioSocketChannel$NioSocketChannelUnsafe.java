package io.netty.channel.socket.nio;

import io.netty.channel.nio.AbstractNioByteChannel$NioByteUnsafe;
import io.netty.util.concurrent.GlobalEventExecutor;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class NioSocketChannel$NioSocketChannelUnsafe extends AbstractNioByteChannel$NioByteUnsafe {
    final /* synthetic */ NioSocketChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NioSocketChannel$NioSocketChannelUnsafe(NioSocketChannel nioSocketChannel) {
        super(nioSocketChannel);
        this.this$0 = nioSocketChannel;
    }

    @Override // io.netty.channel.AbstractChannel$AbstractUnsafe
    public Executor prepareToClose() {
        try {
            if (!this.this$0.javaChannel().isOpen() || this.this$0.mo169config().getSoLinger() <= 0) {
                return null;
            }
            NioSocketChannel.access$500(this.this$0);
            return GlobalEventExecutor.INSTANCE;
        } catch (Throwable unused) {
            return null;
        }
    }

    public /* synthetic */ NioSocketChannel$NioSocketChannelUnsafe(NioSocketChannel nioSocketChannel, NioSocketChannel$1 nioSocketChannel$1) {
        this(nioSocketChannel);
    }
}
