package io.netty.channel.kqueue;

import io.netty.channel.AbstractChannel$AbstractUnsafe;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelPromise;
import io.netty.channel.RecvByteBufAllocator$ExtendedHandle;
import io.netty.channel.RecvByteBufAllocator$Handle;
import io.netty.channel.socket.ChannelInputShutdownEvent;
import io.netty.channel.socket.ChannelInputShutdownReadComplete;
import io.netty.channel.unix.UnixChannelUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.io.IOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.channels.ConnectionPendingException;
import java.nio.channels.NotYetConnectedException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class AbstractKQueueChannel$AbstractKQueueUnsafe extends AbstractChannel$AbstractUnsafe {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private KQueueRecvByteAllocatorHandle allocHandle;
    boolean maybeMoreDataToRead;
    boolean readPending;
    private final Runnable readReadyRunnable;
    final /* synthetic */ AbstractKQueueChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractKQueueChannel$AbstractKQueueUnsafe(AbstractKQueueChannel abstractKQueueChannel) {
        super(abstractKQueueChannel);
        this.this$0 = abstractKQueueChannel;
        this.readReadyRunnable = new AbstractKQueueChannel$AbstractKQueueUnsafe$1(this);
    }

    private boolean doFinishConnect() throws Exception {
        boolean zFinishConnect = this.this$0.socket.finishConnect();
        AbstractKQueueChannel abstractKQueueChannel = this.this$0;
        if (!zFinishConnect) {
            abstractKQueueChannel.writeFilter(true);
            return false;
        }
        abstractKQueueChannel.writeFilter(false);
        if (AbstractKQueueChannel.access$400(this.this$0) instanceof InetSocketAddress) {
            AbstractKQueueChannel abstractKQueueChannel2 = this.this$0;
            AbstractKQueueChannel.access$602(abstractKQueueChannel2, (SocketAddress) UnixChannelUtil.computeRemoteAddr((InetSocketAddress) AbstractKQueueChannel.access$400(abstractKQueueChannel2), this.this$0.socket.remoteAddress()));
        }
        AbstractKQueueChannel.access$402(this.this$0, null);
        return true;
    }

    private void finishConnect() {
        try {
            boolean zIsActive = this.this$0.isActive();
            if (doFinishConnect()) {
                fulfillConnectPromise(AbstractKQueueChannel.access$000(this.this$0), zIsActive);
                if (AbstractKQueueChannel.access$500(this.this$0) != null) {
                }
            }
        } catch (Throwable th) {
            try {
                fulfillConnectPromise(AbstractKQueueChannel.access$000(this.this$0), annotateConnectException(th, AbstractKQueueChannel.access$400(this.this$0)));
            } finally {
                if (AbstractKQueueChannel.access$500(this.this$0) != null) {
                    AbstractKQueueChannel.access$500(this.this$0).cancel(false);
                }
                AbstractKQueueChannel.access$002(this.this$0, (ChannelPromise) null);
            }
        }
    }

    private void fireEventAndClose(Object obj) {
        this.this$0.pipeline().fireUserEventTriggered(obj);
        close(voidPromise());
    }

    private void fulfillConnectPromise(ChannelPromise channelPromise, boolean z) {
        if (channelPromise == null) {
            return;
        }
        this.this$0.active = true;
        boolean zIsActive = this.this$0.isActive();
        boolean zTrySuccess = channelPromise.trySuccess();
        if (!z && zIsActive) {
            this.this$0.pipeline().fireChannelActive();
        }
        if (zTrySuccess) {
            return;
        }
        close(voidPromise());
    }

    public final void clearReadFilter0() {
        try {
            this.readPending = false;
            this.this$0.readFilter(false);
        } catch (IOException e) {
            this.this$0.pipeline().fireExceptionCaught(e);
            this.this$0.unsafe().close(this.this$0.unsafe().voidPromise());
        }
    }

    @Override // io.netty.channel.AbstractChannel$AbstractUnsafe, io.netty.channel.Channel$Unsafe
    public /* bridge */ /* synthetic */ void close(ChannelPromise channelPromise) {
        super.close(channelPromise);
    }

    @Override // io.netty.channel.Channel$Unsafe
    public void connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        if (channelPromise.setUncancellable() && ensureOpen(channelPromise)) {
            try {
                if (AbstractKQueueChannel.access$000(this.this$0) != null) {
                    throw new ConnectionPendingException();
                }
                boolean zIsActive = this.this$0.isActive();
                if (this.this$0.doConnect(socketAddress, socketAddress2)) {
                    fulfillConnectPromise(channelPromise, zIsActive);
                    return;
                }
                AbstractKQueueChannel.access$002(this.this$0, channelPromise);
                AbstractKQueueChannel.access$402(this.this$0, socketAddress);
                int connectTimeoutMillis = this.this$0.mo165config().getConnectTimeoutMillis();
                if (connectTimeoutMillis > 0) {
                    AbstractKQueueChannel abstractKQueueChannel = this.this$0;
                    AbstractKQueueChannel.access$502(abstractKQueueChannel, abstractKQueueChannel.eventLoop().schedule(new AbstractKQueueChannel$AbstractKQueueUnsafe$2(this, socketAddress), connectTimeoutMillis, TimeUnit.MILLISECONDS));
                }
                channelPromise.addListener((GenericFutureListener<? extends Future<? super Void>>) new AbstractKQueueChannel$AbstractKQueueUnsafe$3(this));
            } catch (Throwable th) {
                closeIfClosed();
                channelPromise.tryFailure(annotateConnectException(th, socketAddress));
            }
        }
    }

    public final void executeReadReadyRunnable(ChannelConfig channelConfig) {
        AbstractKQueueChannel abstractKQueueChannel = this.this$0;
        if (abstractKQueueChannel.readReadyRunnablePending || !abstractKQueueChannel.isActive() || this.this$0.shouldBreakReadReady(channelConfig)) {
            return;
        }
        AbstractKQueueChannel abstractKQueueChannel2 = this.this$0;
        abstractKQueueChannel2.readReadyRunnablePending = true;
        abstractKQueueChannel2.eventLoop().execute(this.readReadyRunnable);
    }

    public final boolean failConnectPromise(Throwable th) {
        if (AbstractKQueueChannel.access$000(this.this$0) == null) {
            return false;
        }
        ChannelPromise channelPromiseAccess$000 = AbstractKQueueChannel.access$000(this.this$0);
        AbstractKQueueChannel.access$002(this.this$0, (ChannelPromise) null);
        if (!(th instanceof ConnectException)) {
            th = new ConnectException("failed to connect").initCause(th);
        }
        if (!channelPromiseAccess$000.tryFailure(th)) {
            return false;
        }
        closeIfClosed();
        return true;
    }

    @Override // io.netty.channel.AbstractChannel$AbstractUnsafe
    public final void flush0() {
        if (AbstractKQueueChannel.access$300(this.this$0)) {
            return;
        }
        super.flush0();
    }

    public final void readEOF() {
        KQueueRecvByteAllocatorHandle kQueueRecvByteAllocatorHandleRecvBufAllocHandle = recvBufAllocHandle();
        kQueueRecvByteAllocatorHandleRecvBufAllocHandle.readEOF();
        if (this.this$0.isActive()) {
            readReady(kQueueRecvByteAllocatorHandleRecvBufAllocHandle);
        } else {
            shutdownInput(true);
        }
        AbstractKQueueChannel.access$200(this.this$0);
    }

    public final void readReady(long j) {
        KQueueRecvByteAllocatorHandle kQueueRecvByteAllocatorHandleRecvBufAllocHandle = recvBufAllocHandle();
        kQueueRecvByteAllocatorHandleRecvBufAllocHandle.numberBytesPending(j);
        readReady(kQueueRecvByteAllocatorHandleRecvBufAllocHandle);
    }

    public abstract void readReady(KQueueRecvByteAllocatorHandle kQueueRecvByteAllocatorHandle);

    public final void readReadyBefore() {
        this.maybeMoreDataToRead = false;
    }

    public final void readReadyFinally(ChannelConfig channelConfig) {
        boolean z;
        this.maybeMoreDataToRead = this.allocHandle.maybeMoreDataToRead();
        if (this.allocHandle.isReadEOF() || ((z = this.readPending) && this.maybeMoreDataToRead)) {
            executeReadReadyRunnable(channelConfig);
        } else {
            if (z || channelConfig.isAutoRead()) {
                return;
            }
            clearReadFilter0();
        }
    }

    @Override // io.netty.channel.AbstractChannel$AbstractUnsafe, io.netty.channel.Channel$Unsafe
    public KQueueRecvByteAllocatorHandle recvBufAllocHandle() {
        KQueueRecvByteAllocatorHandle kQueueRecvByteAllocatorHandle = this.allocHandle;
        if (kQueueRecvByteAllocatorHandle != null) {
            return kQueueRecvByteAllocatorHandle;
        }
        KQueueRecvByteAllocatorHandle kQueueRecvByteAllocatorHandle2 = new KQueueRecvByteAllocatorHandle((RecvByteBufAllocator$ExtendedHandle) super.recvBufAllocHandle());
        this.allocHandle = kQueueRecvByteAllocatorHandle2;
        return kQueueRecvByteAllocatorHandle2;
    }

    public void shutdownInput(boolean z) {
        if (z && AbstractKQueueChannel.access$000(this.this$0) != null) {
            finishConnect();
        }
        if (this.this$0.socket.isInputShutdown()) {
            if (z) {
                return;
            }
            AbstractKQueueChannel abstractKQueueChannel = this.this$0;
            if (abstractKQueueChannel.inputClosedSeenErrorOnRead) {
                return;
            }
            abstractKQueueChannel.inputClosedSeenErrorOnRead = true;
            abstractKQueueChannel.pipeline().fireUserEventTriggered(ChannelInputShutdownReadComplete.INSTANCE);
            return;
        }
        if (!AbstractKQueueChannel.access$100(this.this$0.mo165config())) {
            close(voidPromise());
            return;
        }
        try {
            this.this$0.socket.shutdown(true, false);
        } catch (IOException unused) {
            fireEventAndClose(ChannelInputShutdownEvent.INSTANCE);
            return;
        } catch (NotYetConnectedException unused2) {
        }
        clearReadFilter0();
        this.this$0.pipeline().fireUserEventTriggered(ChannelInputShutdownEvent.INSTANCE);
    }

    public final void writeReady() {
        if (AbstractKQueueChannel.access$000(this.this$0) != null) {
            finishConnect();
        } else {
            if (this.this$0.socket.isOutputShutdown()) {
                return;
            }
            super.flush0();
        }
    }

    @Override // io.netty.channel.AbstractChannel$AbstractUnsafe, io.netty.channel.Channel$Unsafe
    public /* bridge */ /* synthetic */ RecvByteBufAllocator$Handle recvBufAllocHandle() {
        return recvBufAllocHandle();
    }

    private void fulfillConnectPromise(ChannelPromise channelPromise, Throwable th) {
        if (channelPromise == null) {
            return;
        }
        channelPromise.tryFailure(th);
        closeIfClosed();
    }
}
