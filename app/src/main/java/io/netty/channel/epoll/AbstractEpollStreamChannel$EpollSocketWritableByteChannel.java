package io.netty.channel.epoll;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.unix.SocketWritableByteChannel;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AbstractEpollStreamChannel$EpollSocketWritableByteChannel extends SocketWritableByteChannel {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final /* synthetic */ AbstractEpollStreamChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractEpollStreamChannel$EpollSocketWritableByteChannel(AbstractEpollStreamChannel abstractEpollStreamChannel) {
        super(abstractEpollStreamChannel.socket);
        this.this$0 = abstractEpollStreamChannel;
    }

    @Override // io.netty.channel.unix.SocketWritableByteChannel
    public ByteBufAllocator alloc() {
        return this.this$0.alloc();
    }

    @Override // io.netty.channel.unix.SocketWritableByteChannel
    public int write(ByteBuffer byteBuffer, int i, int i2) throws IOException {
        return this.this$0.socket.send(byteBuffer, i, i2);
    }
}
