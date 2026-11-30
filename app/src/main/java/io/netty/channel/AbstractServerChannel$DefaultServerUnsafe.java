package io.netty.channel;

import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AbstractServerChannel$DefaultServerUnsafe extends AbstractChannel$AbstractUnsafe {
    final /* synthetic */ AbstractServerChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AbstractServerChannel$DefaultServerUnsafe(AbstractServerChannel abstractServerChannel) {
        super(abstractServerChannel);
        this.this$0 = abstractServerChannel;
    }

    @Override // io.netty.channel.Channel$Unsafe
    public void connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        safeSetFailure(channelPromise, new UnsupportedOperationException());
    }

    public /* synthetic */ AbstractServerChannel$DefaultServerUnsafe(AbstractServerChannel abstractServerChannel, AbstractServerChannel$1 abstractServerChannel$1) {
        this(abstractServerChannel);
    }
}
