package io.netty.channel.embedded;

import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class EmbeddedChannel$2 extends ChannelInitializer<Channel> {
    final /* synthetic */ EmbeddedChannel this$0;
    final /* synthetic */ ChannelHandler[] val$handlers;

    public EmbeddedChannel$2(EmbeddedChannel embeddedChannel, ChannelHandler[] channelHandlerArr) {
        this.this$0 = embeddedChannel;
        this.val$handlers = channelHandlerArr;
    }

    @Override // io.netty.channel.ChannelInitializer
    public void initChannel(Channel channel) throws Exception {
        ChannelPipeline channelPipelinePipeline = channel.pipeline();
        for (ChannelHandler channelHandler : this.val$handlers) {
            if (channelHandler == null) {
                return;
            }
            channelPipelinePipeline.addLast(new ChannelHandler[]{channelHandler});
        }
    }
}
