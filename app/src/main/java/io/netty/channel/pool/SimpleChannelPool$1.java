package io.netty.channel.pool;

import io.netty.channel.Channel;
import io.netty.channel.ChannelInitializer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SimpleChannelPool$1 extends ChannelInitializer<Channel> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final /* synthetic */ SimpleChannelPool this$0;
    final /* synthetic */ ChannelPoolHandler val$handler;

    public SimpleChannelPool$1(SimpleChannelPool simpleChannelPool, ChannelPoolHandler channelPoolHandler) {
        this.this$0 = simpleChannelPool;
        this.val$handler = channelPoolHandler;
    }

    @Override // io.netty.channel.ChannelInitializer
    public void initChannel(Channel channel) throws Exception {
        this.val$handler.channelCreated(channel);
    }
}
