package io.netty.channel.epoll;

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
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.channels.ConnectionPendingException;
import java.nio.channels.NotYetConnectedException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class AbstractEpollChannel$AbstractEpollUnsafe extends AbstractChannel$AbstractUnsafe {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private EpollRecvByteAllocatorHandle allocHandle;
    private final Runnable epollInReadyRunnable;
    boolean maybeMoreDataToRead;
    boolean readPending;
    final /* synthetic */ AbstractEpollChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractEpollChannel$AbstractEpollUnsafe(AbstractEpollChannel abstractEpollChannel) {
        super(abstractEpollChannel);
        this.this$0 = abstractEpollChannel;
        this.epollInReadyRunnable = new AbstractEpollChannel$AbstractEpollUnsafe$1(this);
    }

    private void clearEpollRdHup() {
        try {
            this.this$0.clearFlag(Native.EPOLLRDHUP);
        } catch (IOException e) {
            this.this$0.pipeline().fireExceptionCaught(e);
            close(voidPromise());
        }
    }

    private boolean doFinishConnect() throws Exception {
        boolean zFinishConnect = this.this$0.socket.finishConnect();
        AbstractEpollChannel abstractEpollChannel = this.this$0;
        if (!zFinishConnect) {
            abstractEpollChannel.setFlag(Native.EPOLLOUT);
            return false;
        }
        abstractEpollChannel.clearFlag(Native.EPOLLOUT);
        if (AbstractEpollChannel.access$200(this.this$0) instanceof InetSocketAddress) {
            AbstractEpollChannel abstractEpollChannel2 = this.this$0;
            AbstractEpollChannel.access$402(abstractEpollChannel2, UnixChannelUtil.computeRemoteAddr((InetSocketAddress) AbstractEpollChannel.access$200(abstractEpollChannel2), this.this$0.socket.remoteAddress()));
        }
        AbstractEpollChannel.access$202(this.this$0, null);
        return true;
    }

    private void finishConnect() {
        try {
            boolean zIsActive = this.this$0.isActive();
            if (doFinishConnect()) {
                fulfillConnectPromise(AbstractEpollChannel.access$100(this.this$0), zIsActive);
                if (AbstractEpollChannel.access$300(this.this$0) != null) {
                }
            }
        } catch (Throwable th) {
            try {
                fulfillConnectPromise(AbstractEpollChannel.access$100(this.this$0), annotateConnectException(th, AbstractEpollChannel.access$200(this.this$0)));
            } finally {
                if (AbstractEpollChannel.access$300(this.this$0) != null) {
                    AbstractEpollChannel.access$300(this.this$0).cancel(false);
                }
                AbstractEpollChannel.access$102(this.this$0, (ChannelPromise) null);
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

    public final void clearEpollIn0() {
        try {
            this.readPending = false;
            this.this$0.clearFlag(Native.EPOLLIN);
        } catch (IOException e) {
            this.this$0.pipeline().fireExceptionCaught(e);
            this.this$0.unsafe().close(this.this$0.unsafe().voidPromise());
        }
    }

    @Override // io.netty.channel.Channel$Unsafe
    public void connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        if (channelPromise.setUncancellable() && ensureOpen(channelPromise)) {
            try {
                if (AbstractEpollChannel.access$100(this.this$0) != null) {
                    throw new ConnectionPendingException();
                }
                boolean zIsActive = this.this$0.isActive();
                if (this.this$0.doConnect(socketAddress, socketAddress2)) {
                    fulfillConnectPromise(channelPromise, zIsActive);
                    return;
                }
                AbstractEpollChannel.access$102(this.this$0, channelPromise);
                AbstractEpollChannel.access$202(this.this$0, socketAddress);
                int connectTimeoutMillis = this.this$0.mo155config().getConnectTimeoutMillis();
                if (connectTimeoutMillis > 0) {
                    AbstractEpollChannel abstractEpollChannel = this.this$0;
                    AbstractEpollChannel.access$302(abstractEpollChannel, abstractEpollChannel.eventLoop().schedule(new AbstractEpollChannel$AbstractEpollUnsafe$2(this, socketAddress), connectTimeoutMillis, TimeUnit.MILLISECONDS));
                }
                channelPromise.addListener((GenericFutureListener<? extends Future<? super Void>>) new AbstractEpollChannel$AbstractEpollUnsafe$3(this));
            } catch (Throwable th) {
                closeIfClosed();
                channelPromise.tryFailure(annotateConnectException(th, socketAddress));
            }
        }
    }

    public final void epollInBefore() {
        this.maybeMoreDataToRead = false;
    }

    public final void epollInFinally(ChannelConfig channelConfig) {
        boolean z;
        this.maybeMoreDataToRead = this.allocHandle.maybeMoreDataToRead();
        if (this.allocHandle.isReceivedRdHup() || ((z = this.readPending) && this.maybeMoreDataToRead)) {
            executeEpollInReadyRunnable(channelConfig);
        } else {
            if (z || channelConfig.isAutoRead()) {
                return;
            }
            this.this$0.clearEpollIn();
        }
    }

    public abstract void epollInReady();

    public final void epollOutReady() {
        if (AbstractEpollChannel.access$100(this.this$0) != null) {
            finishConnect();
        } else {
            if (this.this$0.socket.isOutputShutdown()) {
                return;
            }
            super.flush0();
        }
    }

    public final void epollRdHupReady() {
        recvBufAllocHandle().receivedRdHup();
        if (this.this$0.isActive()) {
            epollInReady();
        } else {
            shutdownInput(true);
        }
        clearEpollRdHup();
    }

    public final void executeEpollInReadyRunnable(ChannelConfig channelConfig) {
        AbstractEpollChannel abstractEpollChannel = this.this$0;
        if (abstractEpollChannel.epollInReadyRunnablePending || !abstractEpollChannel.isActive() || this.this$0.shouldBreakEpollInReady(channelConfig)) {
            return;
        }
        AbstractEpollChannel abstractEpollChannel2 = this.this$0;
        abstractEpollChannel2.epollInReadyRunnablePending = true;
        abstractEpollChannel2.eventLoop().execute(this.epollInReadyRunnable);
    }

    @Override // io.netty.channel.AbstractChannel$AbstractUnsafe
    public final void flush0() {
        if (this.this$0.isFlagSet(Native.EPOLLOUT)) {
            return;
        }
        super.flush0();
    }

    public EpollRecvByteAllocatorHandle newEpollHandle(RecvByteBufAllocator$ExtendedHandle recvByteBufAllocator$ExtendedHandle) {
        return new EpollRecvByteAllocatorHandle(recvByteBufAllocator$ExtendedHandle);
    }

    @Override // io.netty.channel.AbstractChannel$AbstractUnsafe, io.netty.channel.Channel$Unsafe
    public EpollRecvByteAllocatorHandle recvBufAllocHandle() {
        EpollRecvByteAllocatorHandle epollRecvByteAllocatorHandle = this.allocHandle;
        if (epollRecvByteAllocatorHandle != null) {
            return epollRecvByteAllocatorHandle;
        }
        EpollRecvByteAllocatorHandle epollRecvByteAllocatorHandleNewEpollHandle = newEpollHandle((RecvByteBufAllocator$ExtendedHandle) super.recvBufAllocHandle());
        this.allocHandle = epollRecvByteAllocatorHandleNewEpollHandle;
        return epollRecvByteAllocatorHandleNewEpollHandle;
    }

    public void shutdownInput(boolean z) {
        if (this.this$0.socket.isInputShutdown()) {
            if (z) {
                return;
            }
            AbstractEpollChannel abstractEpollChannel = this.this$0;
            if (abstractEpollChannel.inputClosedSeenErrorOnRead) {
                return;
            }
            abstractEpollChannel.inputClosedSeenErrorOnRead = true;
            abstractEpollChannel.pipeline().fireUserEventTriggered(ChannelInputShutdownReadComplete.INSTANCE);
            return;
        }
        if (!AbstractEpollChannel.access$000(this.this$0.mo155config())) {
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
        clearEpollIn0();
        this.this$0.pipeline().fireUserEventTriggered(ChannelInputShutdownEvent.INSTANCE);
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
