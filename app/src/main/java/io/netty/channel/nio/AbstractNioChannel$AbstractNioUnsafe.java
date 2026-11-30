package io.netty.channel.nio;

import io.netty.channel.AbstractChannel$AbstractUnsafe;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.net.SocketAddress;
import java.nio.channels.ConnectionPendingException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class AbstractNioChannel$AbstractNioUnsafe extends AbstractChannel$AbstractUnsafe implements AbstractNioChannel$NioUnsafe {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final /* synthetic */ AbstractNioChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractNioChannel$AbstractNioUnsafe(AbstractNioChannel abstractNioChannel) {
        super(abstractNioChannel);
        this.this$0 = abstractNioChannel;
    }

    private void fulfillConnectPromise(ChannelPromise channelPromise, boolean z) {
        if (channelPromise == null) {
            return;
        }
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

    private boolean isFlushPending() {
        SelectionKey selectionKey = this.this$0.selectionKey();
        return selectionKey.isValid() && (selectionKey.interestOps() & 4) != 0;
    }

    @Override // io.netty.channel.nio.AbstractNioChannel$NioUnsafe
    public final SelectableChannel ch() {
        return this.this$0.javaChannel();
    }

    @Override // io.netty.channel.Channel$Unsafe
    public final void connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        if (channelPromise.setUncancellable() && ensureOpen(channelPromise)) {
            try {
                if (AbstractNioChannel.access$200(this.this$0) != null) {
                    throw new ConnectionPendingException();
                }
                boolean zIsActive = this.this$0.isActive();
                if (this.this$0.doConnect(socketAddress, socketAddress2)) {
                    fulfillConnectPromise(channelPromise, zIsActive);
                    return;
                }
                AbstractNioChannel.access$202(this.this$0, channelPromise);
                AbstractNioChannel.access$302(this.this$0, socketAddress);
                int connectTimeoutMillis = this.this$0.config().getConnectTimeoutMillis();
                if (connectTimeoutMillis > 0) {
                    AbstractNioChannel abstractNioChannel = this.this$0;
                    AbstractNioChannel.access$402(abstractNioChannel, abstractNioChannel.m166eventLoop().schedule(new AbstractNioChannel$AbstractNioUnsafe$1(this, socketAddress), connectTimeoutMillis, TimeUnit.MILLISECONDS));
                }
                channelPromise.addListener((GenericFutureListener<? extends Future<? super Void>>) new AbstractNioChannel$AbstractNioUnsafe$2(this));
            } catch (Throwable th) {
                channelPromise.tryFailure(annotateConnectException(th, socketAddress));
                closeIfClosed();
            }
        }
    }

    @Override // io.netty.channel.nio.AbstractNioChannel$NioUnsafe
    public final void finishConnect() {
        try {
            boolean zIsActive = this.this$0.isActive();
            this.this$0.doFinishConnect();
            fulfillConnectPromise(AbstractNioChannel.access$200(this.this$0), zIsActive);
            if (AbstractNioChannel.access$400(this.this$0) != null) {
            }
        } catch (Throwable th) {
            try {
                fulfillConnectPromise(AbstractNioChannel.access$200(this.this$0), annotateConnectException(th, AbstractNioChannel.access$300(this.this$0)));
            } finally {
                if (AbstractNioChannel.access$400(this.this$0) != null) {
                    AbstractNioChannel.access$400(this.this$0).cancel(false);
                }
                AbstractNioChannel.access$202(this.this$0, null);
            }
        }
    }

    @Override // io.netty.channel.AbstractChannel$AbstractUnsafe
    public final void flush0() {
        if (isFlushPending()) {
            return;
        }
        super.flush0();
    }

    @Override // io.netty.channel.nio.AbstractNioChannel$NioUnsafe
    public final void forceFlush() {
        super.flush0();
    }

    public final void removeReadOp() {
        SelectionKey selectionKey = this.this$0.selectionKey();
        if (selectionKey.isValid()) {
            int iInterestOps = selectionKey.interestOps();
            int i = this.this$0.readInterestOp;
            if ((iInterestOps & i) != 0) {
                selectionKey.interestOps((~i) & iInterestOps);
            }
        }
    }

    private void fulfillConnectPromise(ChannelPromise channelPromise, Throwable th) {
        if (channelPromise == null) {
            return;
        }
        channelPromise.tryFailure(th);
        closeIfClosed();
    }
}
