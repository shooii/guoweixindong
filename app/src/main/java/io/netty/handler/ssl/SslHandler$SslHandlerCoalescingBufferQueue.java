package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.CompositeByteBuf;
import io.netty.channel.AbstractCoalescingBufferQueue;
import io.netty.channel.Channel;
import io.netty.util.internal.PlatformDependent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class SslHandler$SslHandlerCoalescingBufferQueue extends AbstractCoalescingBufferQueue {
    final /* synthetic */ SslHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SslHandler$SslHandlerCoalescingBufferQueue(SslHandler sslHandler, Channel channel, int i) {
        super(channel, i);
        this.this$0 = sslHandler;
    }

    @Override // io.netty.channel.AbstractCoalescingBufferQueue
    public ByteBuf compose(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, ByteBuf byteBuf2) {
        int i = this.this$0.wrapDataSize;
        if (!(byteBuf instanceof CompositeByteBuf)) {
            return SslHandler.access$2800(byteBuf, byteBuf2, i) ? byteBuf : copyAndCompose(byteBufAllocator, byteBuf, byteBuf2);
        }
        CompositeByteBuf compositeByteBuf = (CompositeByteBuf) byteBuf;
        int iNumComponents = compositeByteBuf.numComponents();
        if (iNumComponents != 0 && SslHandler.access$2800(compositeByteBuf.internalComponent(iNumComponents - 1), byteBuf2, i)) {
            return compositeByteBuf;
        }
        compositeByteBuf.addComponent(true, byteBuf2);
        return compositeByteBuf;
    }

    @Override // io.netty.channel.AbstractCoalescingBufferQueue
    public ByteBuf composeFirst(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf) {
        if (!(byteBuf instanceof CompositeByteBuf)) {
            return byteBuf;
        }
        CompositeByteBuf compositeByteBuf = (CompositeByteBuf) byteBuf;
        ByteBuf byteBufDirectBuffer = SslHandler.access$2900(this.this$0).wantsDirectBuffer ? byteBufAllocator.directBuffer(compositeByteBuf.readableBytes()) : byteBufAllocator.heapBuffer(compositeByteBuf.readableBytes());
        try {
            byteBufDirectBuffer.writeBytes(compositeByteBuf);
        } catch (Throwable th) {
            byteBufDirectBuffer.release();
            PlatformDependent.throwException(th);
        }
        compositeByteBuf.release();
        return byteBufDirectBuffer;
    }

    @Override // io.netty.channel.AbstractCoalescingBufferQueue
    public ByteBuf removeEmptyValue() {
        return null;
    }
}
