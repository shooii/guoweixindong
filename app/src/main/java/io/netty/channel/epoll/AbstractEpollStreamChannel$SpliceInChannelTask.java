package io.netty.channel.epoll;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelPromise;
import io.netty.channel.RecvByteBufAllocator$Handle;
import io.netty.channel.unix.FileDescriptor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AbstractEpollStreamChannel$SpliceInChannelTask extends AbstractEpollStreamChannel$SpliceInTask implements ChannelFutureListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final AbstractEpollStreamChannel ch;
    final /* synthetic */ AbstractEpollStreamChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractEpollStreamChannel$SpliceInChannelTask(AbstractEpollStreamChannel abstractEpollStreamChannel, AbstractEpollStreamChannel abstractEpollStreamChannel2, int i, ChannelPromise channelPromise) {
        super(abstractEpollStreamChannel, i, channelPromise);
        this.this$0 = abstractEpollStreamChannel;
        this.ch = abstractEpollStreamChannel2;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        if (channelFuture.isSuccess()) {
            return;
        }
        this.promise.setFailure(channelFuture.cause());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v9, types: [io.netty.channel.ChannelPromise, java.util.concurrent.Future] */
    /* JADX WARN: Type inference failed for: r4v1, types: [io.netty.channel.Channel$Unsafe] */
    @Override // io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInTask
    public boolean spliceIn(RecvByteBufAllocator$Handle recvByteBufAllocator$Handle) {
        if (this.len == 0) {
            this.promise.setSuccess();
            return true;
        }
        try {
            FileDescriptor fileDescriptorAccess$500 = AbstractEpollStreamChannel.access$500(this.ch);
            if (fileDescriptorAccess$500 == null) {
                FileDescriptor[] fileDescriptorArrPipe = FileDescriptor.pipe();
                AbstractEpollStreamChannel.access$602(this.ch, fileDescriptorArrPipe[0]);
                fileDescriptorAccess$500 = AbstractEpollStreamChannel.access$502(this.ch, fileDescriptorArrPipe[1]);
            }
            int iSpliceIn = spliceIn(fileDescriptorAccess$500, recvByteBufAllocator$Handle);
            if (iSpliceIn > 0) {
                int i = this.len;
                if (i != Integer.MAX_VALUE) {
                    i -= iSpliceIn;
                    this.len = i;
                }
                ?? AddListener = i == 0 ? this.promise : this.ch.newPromise().addListener((GenericFutureListener<? extends Future<? super Void>>) this);
                boolean zIsAutoRead = this.this$0.mo155config().isAutoRead();
                this.ch.unsafe().write(new AbstractEpollStreamChannel$SpliceOutTask(this.this$0, this.ch, iSpliceIn, zIsAutoRead), AddListener);
                this.ch.unsafe().flush();
                if (zIsAutoRead && !AddListener.isDone()) {
                    this.this$0.mo155config().setAutoRead(false);
                }
            }
            return this.len == 0;
        } catch (Throwable th) {
            this.promise.setFailure(th);
            return true;
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
