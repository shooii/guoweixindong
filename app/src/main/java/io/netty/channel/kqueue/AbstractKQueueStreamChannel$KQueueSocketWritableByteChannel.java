package io.netty.channel.kqueue;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.unix.SocketWritableByteChannel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AbstractKQueueStreamChannel$KQueueSocketWritableByteChannel extends SocketWritableByteChannel {
    final /* synthetic */ AbstractKQueueStreamChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractKQueueStreamChannel$KQueueSocketWritableByteChannel(AbstractKQueueStreamChannel abstractKQueueStreamChannel) {
        super(abstractKQueueStreamChannel.socket);
        this.this$0 = abstractKQueueStreamChannel;
    }

    @Override // io.netty.channel.unix.SocketWritableByteChannel
    public ByteBufAllocator alloc() {
        return this.this$0.alloc();
    }
}
