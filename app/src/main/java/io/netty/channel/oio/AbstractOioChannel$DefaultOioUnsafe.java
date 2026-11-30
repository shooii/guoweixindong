package io.netty.channel.oio;

import io.netty.channel.AbstractChannel$AbstractUnsafe;
import io.netty.channel.ChannelPromise;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AbstractOioChannel$DefaultOioUnsafe extends AbstractChannel$AbstractUnsafe {
    final /* synthetic */ AbstractOioChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AbstractOioChannel$DefaultOioUnsafe(AbstractOioChannel abstractOioChannel) {
        super(abstractOioChannel);
        this.this$0 = abstractOioChannel;
    }

    @Override // io.netty.channel.Channel$Unsafe
    public void connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        if (channelPromise.setUncancellable() && ensureOpen(channelPromise)) {
            try {
                boolean zIsActive = this.this$0.isActive();
                this.this$0.doConnect(socketAddress, socketAddress2);
                boolean zIsActive2 = this.this$0.isActive();
                safeSetSuccess(channelPromise);
                if (zIsActive || !zIsActive2) {
                    return;
                }
                this.this$0.pipeline().fireChannelActive();
            } catch (Throwable th) {
                safeSetFailure(channelPromise, annotateConnectException(th, socketAddress));
                closeIfClosed();
            }
        }
    }

    public /* synthetic */ AbstractOioChannel$DefaultOioUnsafe(AbstractOioChannel abstractOioChannel, AbstractOioChannel$1 abstractOioChannel$1) {
        this(abstractOioChannel);
    }
}
