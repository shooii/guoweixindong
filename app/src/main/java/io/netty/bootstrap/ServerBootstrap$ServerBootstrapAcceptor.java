package io.netty.bootstrap;

import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.util.AttributeKey;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.util.Map$Entry;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ServerBootstrap$ServerBootstrapAcceptor extends ChannelInboundHandlerAdapter {
    private final Map$Entry<AttributeKey<?>, Object>[] childAttrs;
    private final EventLoopGroup childGroup;
    private final ChannelHandler childHandler;
    private final Map$Entry<ChannelOption<?>, Object>[] childOptions;
    private final Runnable enableAutoReadTask;

    public ServerBootstrap$ServerBootstrapAcceptor(Channel channel, EventLoopGroup eventLoopGroup, ChannelHandler channelHandler, Map$Entry<ChannelOption<?>, Object>[] map$EntryArr, Map$Entry<AttributeKey<?>, Object>[] map$EntryArr2) {
        this.childGroup = eventLoopGroup;
        this.childHandler = channelHandler;
        this.childOptions = map$EntryArr;
        this.childAttrs = map$EntryArr2;
        this.enableAutoReadTask = new ServerBootstrap$ServerBootstrapAcceptor$1(this, channel);
    }

    public static /* synthetic */ void access$200(Channel channel, Throwable th) {
        forceClose(channel, th);
    }

    private static void forceClose(Channel channel, Throwable th) {
        channel.unsafe().closeForcibly();
        ServerBootstrap.access$100().warn("Failed to register an accepted channel: {}", channel, th);
    }

    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) {
        Channel channel = (Channel) obj;
        channel.pipeline().addLast(new ChannelHandler[]{this.childHandler});
        AbstractBootstrap.setChannelOptions(channel, this.childOptions, ServerBootstrap.access$100());
        AbstractBootstrap.setAttributes(channel, this.childAttrs);
        try {
            this.childGroup.register(channel).addListener((GenericFutureListener<? extends Future<? super Void>>) new ServerBootstrap$ServerBootstrapAcceptor$2(this, channel));
        } catch (Throwable th) {
            forceClose(channel, th);
        }
    }

    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th) throws Exception {
        ChannelConfig channelConfigConfig = channelHandlerContext.channel().config();
        if (channelConfigConfig.isAutoRead()) {
            channelConfigConfig.setAutoRead(false);
            channelHandlerContext.channel().eventLoop().schedule(this.enableAutoReadTask, 1L, TimeUnit.SECONDS);
        }
        channelHandlerContext.fireExceptionCaught(th);
    }
}
