package io.netty.channel.socket.nio;

import io.netty.channel.ChannelOption;
import io.netty.channel.socket.DefaultServerSocketChannelConfig;
import io.netty.util.internal.PlatformDependent;
import java.net.ServerSocket;
import java.nio.channels.ServerSocketChannel;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class NioServerSocketChannel$NioServerSocketChannelConfig extends DefaultServerSocketChannelConfig {
    final /* synthetic */ NioServerSocketChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NioServerSocketChannel$NioServerSocketChannelConfig(NioServerSocketChannel nioServerSocketChannel, NioServerSocketChannel nioServerSocketChannel2, ServerSocket serverSocket) {
        super(nioServerSocketChannel2, serverSocket);
        this.this$0 = nioServerSocketChannel;
    }

    private ServerSocketChannel jdkChannel() {
        return ((NioServerSocketChannel) this.channel).javaChannel();
    }

    @Override // io.netty.channel.DefaultChannelConfig
    public void autoReadCleared() {
        NioServerSocketChannel.access$100(this.this$0);
    }

    @Override // io.netty.channel.socket.DefaultServerSocketChannelConfig, io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
    public <T> T getOption(ChannelOption<T> channelOption) {
        return (PlatformDependent.javaVersion() < 7 || !(channelOption instanceof NioChannelOption)) ? (T) super.getOption(channelOption) : (T) NioChannelOption.getOption(jdkChannel(), (NioChannelOption) channelOption);
    }

    @Override // io.netty.channel.socket.DefaultServerSocketChannelConfig, io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
    public Map<ChannelOption<?>, Object> getOptions() {
        return PlatformDependent.javaVersion() >= 7 ? getOptions(super.getOptions(), NioChannelOption.getOptions(jdkChannel())) : super.getOptions();
    }

    @Override // io.netty.channel.socket.DefaultServerSocketChannelConfig, io.netty.channel.DefaultChannelConfig, io.netty.channel.ChannelConfig
    public <T> boolean setOption(ChannelOption<T> channelOption, T t) {
        return (PlatformDependent.javaVersion() < 7 || !(channelOption instanceof NioChannelOption)) ? super.setOption(channelOption, t) : NioChannelOption.setOption(jdkChannel(), (NioChannelOption) channelOption, t);
    }

    public /* synthetic */ NioServerSocketChannel$NioServerSocketChannelConfig(NioServerSocketChannel nioServerSocketChannel, NioServerSocketChannel nioServerSocketChannel2, ServerSocket serverSocket, NioServerSocketChannel$1 nioServerSocketChannel$1) {
        this(nioServerSocketChannel, nioServerSocketChannel2, serverSocket);
    }
}
