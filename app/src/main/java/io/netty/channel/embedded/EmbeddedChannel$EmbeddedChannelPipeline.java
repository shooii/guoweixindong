package io.netty.channel.embedded;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.DefaultChannelPipeline;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class EmbeddedChannel$EmbeddedChannelPipeline extends DefaultChannelPipeline {
    final /* synthetic */ EmbeddedChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmbeddedChannel$EmbeddedChannelPipeline(EmbeddedChannel embeddedChannel, EmbeddedChannel embeddedChannel2) {
        super(embeddedChannel2);
        this.this$0 = embeddedChannel;
    }

    @Override // io.netty.channel.DefaultChannelPipeline
    public void onUnhandledInboundException(Throwable th) {
        EmbeddedChannel.access$200(this.this$0, th);
    }

    @Override // io.netty.channel.DefaultChannelPipeline
    public void onUnhandledInboundMessage(ChannelHandlerContext channelHandlerContext, Object obj) {
        this.this$0.handleInboundMessage(obj);
    }
}
