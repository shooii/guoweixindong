package io.netty.channel.embedded;

import io.netty.channel.Channel$Unsafe;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPromise;
import io.netty.channel.EventLoop;
import io.netty.channel.RecvByteBufAllocator$Handle;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class EmbeddedChannel$EmbeddedUnsafe$1 implements Channel$Unsafe {
    final /* synthetic */ EmbeddedChannel$EmbeddedUnsafe this$1;

    public EmbeddedChannel$EmbeddedUnsafe$1(EmbeddedChannel$EmbeddedUnsafe embeddedChannel$EmbeddedUnsafe) {
        this.this$1 = embeddedChannel$EmbeddedUnsafe;
    }

    @Override // io.netty.channel.Channel$Unsafe
    public void beginRead() {
        this.this$1.beginRead();
        this.this$1.this$0.runPendingTasks();
    }

    @Override // io.netty.channel.Channel$Unsafe
    public void bind(SocketAddress socketAddress, ChannelPromise channelPromise) {
        this.this$1.bind(socketAddress, channelPromise);
        this.this$1.this$0.runPendingTasks();
    }

    @Override // io.netty.channel.Channel$Unsafe
    public void close(ChannelPromise channelPromise) {
        this.this$1.close(channelPromise);
        this.this$1.this$0.runPendingTasks();
    }

    @Override // io.netty.channel.Channel$Unsafe
    public void closeForcibly() {
        this.this$1.closeForcibly();
        this.this$1.this$0.runPendingTasks();
    }

    @Override // io.netty.channel.Channel$Unsafe
    public void connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        this.this$1.connect(socketAddress, socketAddress2, channelPromise);
        this.this$1.this$0.runPendingTasks();
    }

    @Override // io.netty.channel.Channel$Unsafe
    public void deregister(ChannelPromise channelPromise) {
        this.this$1.deregister(channelPromise);
        this.this$1.this$0.runPendingTasks();
    }

    @Override // io.netty.channel.Channel$Unsafe
    public void disconnect(ChannelPromise channelPromise) {
        this.this$1.disconnect(channelPromise);
        this.this$1.this$0.runPendingTasks();
    }

    @Override // io.netty.channel.Channel$Unsafe
    public void flush() {
        this.this$1.flush();
        this.this$1.this$0.runPendingTasks();
    }

    @Override // io.netty.channel.Channel$Unsafe
    public SocketAddress localAddress() {
        return this.this$1.localAddress();
    }

    @Override // io.netty.channel.Channel$Unsafe
    public ChannelOutboundBuffer outboundBuffer() {
        return this.this$1.outboundBuffer();
    }

    @Override // io.netty.channel.Channel$Unsafe
    public RecvByteBufAllocator$Handle recvBufAllocHandle() {
        return this.this$1.recvBufAllocHandle();
    }

    @Override // io.netty.channel.Channel$Unsafe
    public void register(EventLoop eventLoop, ChannelPromise channelPromise) {
        this.this$1.register(eventLoop, channelPromise);
        this.this$1.this$0.runPendingTasks();
    }

    @Override // io.netty.channel.Channel$Unsafe
    public SocketAddress remoteAddress() {
        return this.this$1.remoteAddress();
    }

    @Override // io.netty.channel.Channel$Unsafe
    public ChannelPromise voidPromise() {
        return this.this$1.voidPromise();
    }

    @Override // io.netty.channel.Channel$Unsafe
    public void write(Object obj, ChannelPromise channelPromise) {
        this.this$1.write(obj, channelPromise);
        this.this$1.this$0.runPendingTasks();
    }
}
