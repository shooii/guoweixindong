package io.netty.channel.local;

import io.netty.channel.Channel;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.RecvByteBufAllocator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LocalServerChannel$1 extends DefaultChannelConfig {
    final /* synthetic */ LocalServerChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalServerChannel$1(LocalServerChannel localServerChannel, Channel channel, RecvByteBufAllocator recvByteBufAllocator) {
        super(channel, recvByteBufAllocator);
        this.this$0 = localServerChannel;
    }
}
