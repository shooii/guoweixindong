package io.netty.channel.embedded;

import io.netty.channel.AbstractChannel$AbstractUnsafe;
import io.netty.channel.Channel$Unsafe;
import io.netty.channel.ChannelPromise;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class EmbeddedChannel$EmbeddedUnsafe extends AbstractChannel$AbstractUnsafe {
    final /* synthetic */ EmbeddedChannel this$0;
    final Channel$Unsafe wrapped;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private EmbeddedChannel$EmbeddedUnsafe(EmbeddedChannel embeddedChannel) {
        super(embeddedChannel);
        this.this$0 = embeddedChannel;
        this.wrapped = new EmbeddedChannel$EmbeddedUnsafe$1(this);
    }

    @Override // io.netty.channel.Channel$Unsafe
    public void connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        safeSetSuccess(channelPromise);
    }

    public /* synthetic */ EmbeddedChannel$EmbeddedUnsafe(EmbeddedChannel embeddedChannel, EmbeddedChannel$1 embeddedChannel$1) {
        this(embeddedChannel);
    }
}
