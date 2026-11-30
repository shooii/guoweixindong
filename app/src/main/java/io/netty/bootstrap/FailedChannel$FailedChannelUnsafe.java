package io.netty.bootstrap;

import io.netty.channel.AbstractChannel$AbstractUnsafe;
import io.netty.channel.ChannelPromise;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class FailedChannel$FailedChannelUnsafe extends AbstractChannel$AbstractUnsafe {
    final /* synthetic */ FailedChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private FailedChannel$FailedChannelUnsafe(FailedChannel failedChannel) {
        super(failedChannel);
        this.this$0 = failedChannel;
    }

    @Override // io.netty.channel.Channel$Unsafe
    public void connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        channelPromise.setFailure(new UnsupportedOperationException());
    }

    public /* synthetic */ FailedChannel$FailedChannelUnsafe(FailedChannel failedChannel, FailedChannel$1 failedChannel$1) {
        this(failedChannel);
    }
}
