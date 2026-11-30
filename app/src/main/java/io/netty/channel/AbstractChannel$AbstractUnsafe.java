package io.netty.channel;

import io.netty.channel.socket.ChannelOutputShutdownEvent;
import io.netty.channel.socket.ChannelOutputShutdownException;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.io.IOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.NoRouteToHostException;
import java.net.SocketAddress;
import java.net.SocketException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.NotYetConnectedException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class AbstractChannel$AbstractUnsafe implements Channel$Unsafe {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private boolean inFlush0;
    private boolean neverRegistered = true;
    private volatile ChannelOutboundBuffer outboundBuffer;
    private RecvByteBufAllocator$Handle recvHandle;
    final /* synthetic */ AbstractChannel this$0;

    public AbstractChannel$AbstractUnsafe(AbstractChannel abstractChannel) {
        this.this$0 = abstractChannel;
        this.outboundBuffer = new ChannelOutboundBuffer(abstractChannel);
    }

    public static /* synthetic */ void access$1000(AbstractChannel$AbstractUnsafe abstractChannel$AbstractUnsafe, boolean z) {
        abstractChannel$AbstractUnsafe.fireChannelInactiveAndDeregister(z);
    }

    public static /* synthetic */ void access$1100(AbstractChannel$AbstractUnsafe abstractChannel$AbstractUnsafe, Runnable runnable) {
        abstractChannel$AbstractUnsafe.invokeLater(runnable);
    }

    public static /* synthetic */ void access$200(AbstractChannel$AbstractUnsafe abstractChannel$AbstractUnsafe, ChannelPromise channelPromise) {
        abstractChannel$AbstractUnsafe.register0(channelPromise);
    }

    public static /* synthetic */ void access$900(AbstractChannel$AbstractUnsafe abstractChannel$AbstractUnsafe, ChannelPromise channelPromise) {
        abstractChannel$AbstractUnsafe.doClose0(channelPromise);
    }

    private void close(ChannelPromise channelPromise, Throwable th, ClosedChannelException closedChannelException, boolean z) {
        if (channelPromise.setUncancellable()) {
            boolean zAccess$800 = AbstractChannel.access$800(this.this$0);
            AbstractChannel abstractChannel = this.this$0;
            if (zAccess$800) {
                if (AbstractChannel.access$400(abstractChannel).isDone()) {
                    safeSetSuccess(channelPromise);
                    return;
                } else {
                    if (channelPromise instanceof VoidChannelPromise) {
                        return;
                    }
                    AbstractChannel.access$400(this.this$0).addListener2((GenericFutureListener<? extends Future<? super Void>>) new AbstractChannel$AbstractUnsafe$4(this, channelPromise));
                    return;
                }
            }
            AbstractChannel.access$802(abstractChannel, true);
            boolean zIsActive = this.this$0.isActive();
            ChannelOutboundBuffer channelOutboundBuffer = this.outboundBuffer;
            this.outboundBuffer = null;
            Executor executorPrepareToClose = prepareToClose();
            if (executorPrepareToClose != null) {
                executorPrepareToClose.execute(new AbstractChannel$AbstractUnsafe$5(this, channelPromise, channelOutboundBuffer, th, z, closedChannelException, zIsActive));
                return;
            }
            try {
                doClose0(channelPromise);
                if (channelOutboundBuffer != null) {
                    channelOutboundBuffer.failFlushed(th, z);
                    channelOutboundBuffer.close(closedChannelException);
                }
                if (this.inFlush0) {
                    invokeLater(new AbstractChannel$AbstractUnsafe$6(this, zIsActive));
                } else {
                    fireChannelInactiveAndDeregister(zIsActive);
                }
            } catch (Throwable th2) {
                if (channelOutboundBuffer == null) {
                    throw th2;
                }
                channelOutboundBuffer.failFlushed(th, z);
                channelOutboundBuffer.close(closedChannelException);
                throw th2;
            }
        }
    }

    private void closeOutboundBufferForShutdown(ChannelPipeline channelPipeline, ChannelOutboundBuffer channelOutboundBuffer, Throwable th) {
        channelOutboundBuffer.failFlushed(th, false);
        channelOutboundBuffer.close(th, true);
        channelPipeline.fireUserEventTriggered(ChannelOutputShutdownEvent.INSTANCE);
    }

    private void deregister(ChannelPromise channelPromise, boolean z) {
        if (channelPromise.setUncancellable()) {
            if (AbstractChannel.access$000(this.this$0)) {
                invokeLater(new AbstractChannel$AbstractUnsafe$7(this, z, channelPromise));
            } else {
                safeSetSuccess(channelPromise);
            }
        }
    }

    private void doClose0(ChannelPromise channelPromise) {
        try {
            this.this$0.doClose();
            AbstractChannel.access$400(this.this$0).setClosed();
            safeSetSuccess(channelPromise);
        } catch (Throwable th) {
            AbstractChannel.access$400(this.this$0).setClosed();
            safeSetFailure(channelPromise, th);
        }
    }

    private void fireChannelInactiveAndDeregister(boolean z) {
        deregister(voidPromise(), z && !this.this$0.isActive());
    }

    private void invokeLater(Runnable runnable) {
        try {
            this.this$0.eventLoop().execute(runnable);
        } catch (RejectedExecutionException e) {
            AbstractChannel.access$300().warn("Can't invoke task later as EventLoop rejected it", e);
        }
    }

    private ClosedChannelException newClosedChannelException(Throwable th, String str) {
        StacklessClosedChannelException stacklessClosedChannelExceptionNewInstance = StacklessClosedChannelException.newInstance(AbstractChannel$AbstractUnsafe.class, str);
        if (th != null) {
            stacklessClosedChannelExceptionNewInstance.initCause(th);
        }
        return stacklessClosedChannelExceptionNewInstance;
    }

    private void register0(ChannelPromise channelPromise) {
        try {
            if (channelPromise.setUncancellable() && ensureOpen(channelPromise)) {
                boolean z = this.neverRegistered;
                this.this$0.doRegister();
                this.neverRegistered = false;
                AbstractChannel.access$002(this.this$0, true);
                AbstractChannel.access$500(this.this$0).invokeHandlerAddedIfNeeded();
                safeSetSuccess(channelPromise);
                AbstractChannel.access$500(this.this$0).m113fireChannelRegistered();
                if (this.this$0.isActive()) {
                    AbstractChannel abstractChannel = this.this$0;
                    if (z) {
                        AbstractChannel.access$500(abstractChannel).m109fireChannelActive();
                    } else if (abstractChannel.config().isAutoRead()) {
                        beginRead();
                    }
                }
            }
        } catch (Throwable th) {
            closeForcibly();
            AbstractChannel.access$400(this.this$0).setClosed();
            safeSetFailure(channelPromise, th);
        }
    }

    private void shutdownOutput(ChannelPromise channelPromise, Throwable th) {
        if (channelPromise.setUncancellable()) {
            ChannelOutboundBuffer channelOutboundBuffer = this.outboundBuffer;
            if (channelOutboundBuffer == null) {
                channelPromise.setFailure(new ClosedChannelException());
                return;
            }
            this.outboundBuffer = null;
            ChannelOutputShutdownException channelOutputShutdownException = th == null ? new ChannelOutputShutdownException("Channel output shutdown") : new ChannelOutputShutdownException("Channel output shutdown", th);
            try {
                this.this$0.doShutdownOutput();
                channelPromise.setSuccess();
                closeOutboundBufferForShutdown(AbstractChannel.access$500(this.this$0), channelOutboundBuffer, channelOutputShutdownException);
            } catch (Throwable th2) {
                try {
                    channelPromise.setFailure(th2);
                } finally {
                    closeOutboundBufferForShutdown(AbstractChannel.access$500(this.this$0), channelOutboundBuffer, channelOutputShutdownException);
                }
            }
        }
    }

    public final Throwable annotateConnectException(Throwable th, SocketAddress socketAddress) {
        if (th instanceof ConnectException) {
            return new AbstractChannel$AnnotatedConnectException((ConnectException) th, socketAddress);
        }
        if (th instanceof NoRouteToHostException) {
            return new AbstractChannel$AnnotatedNoRouteToHostException((NoRouteToHostException) th, socketAddress);
        }
        return th instanceof SocketException ? new AbstractChannel$AnnotatedSocketException((SocketException) th, socketAddress) : th;
    }

    @Override // io.netty.channel.Channel$Unsafe
    public final void beginRead() {
        assertEventLoop();
        try {
            this.this$0.doBeginRead();
        } catch (Exception e) {
            invokeLater(new AbstractChannel$AbstractUnsafe$8(this, e));
            close(voidPromise());
        }
    }

    @Override // io.netty.channel.Channel$Unsafe
    public final void bind(SocketAddress socketAddress, ChannelPromise channelPromise) {
        assertEventLoop();
        if (channelPromise.setUncancellable() && ensureOpen(channelPromise)) {
            if (Boolean.TRUE.equals(this.this$0.config().getOption(ChannelOption.SO_BROADCAST)) && (socketAddress instanceof InetSocketAddress) && !((InetSocketAddress) socketAddress).getAddress().isAnyLocalAddress() && !PlatformDependent.isWindows() && !PlatformDependent.maybeSuperUser()) {
                AbstractChannel.access$300().warn("A non-root user can't receive a broadcast packet if the socket is not bound to a wildcard address; binding to a non-wildcard address (" + socketAddress + ") anyway as requested.");
            }
            boolean zIsActive = this.this$0.isActive();
            try {
                this.this$0.doBind(socketAddress);
                if (!zIsActive && this.this$0.isActive()) {
                    invokeLater(new AbstractChannel$AbstractUnsafe$2(this));
                }
                safeSetSuccess(channelPromise);
            } catch (Throwable th) {
                safeSetFailure(channelPromise, th);
                closeIfClosed();
            }
        }
    }

    @Override // io.netty.channel.Channel$Unsafe
    public final void closeForcibly() {
        assertEventLoop();
        try {
            this.this$0.doClose();
        } catch (Exception e) {
            AbstractChannel.access$300().warn("Failed to close a channel.", e);
        }
    }

    public final void closeIfClosed() {
        if (this.this$0.isOpen()) {
            return;
        }
        close(voidPromise());
    }

    @Override // io.netty.channel.Channel$Unsafe
    public final void disconnect(ChannelPromise channelPromise) {
        assertEventLoop();
        if (channelPromise.setUncancellable()) {
            boolean zIsActive = this.this$0.isActive();
            try {
                this.this$0.doDisconnect();
                AbstractChannel.access$602(this.this$0, null);
                AbstractChannel.access$702(this.this$0, null);
                if (zIsActive && !this.this$0.isActive()) {
                    invokeLater(new AbstractChannel$AbstractUnsafe$3(this));
                }
                safeSetSuccess(channelPromise);
                closeIfClosed();
            } catch (Throwable th) {
                safeSetFailure(channelPromise, th);
                closeIfClosed();
            }
        }
    }

    public final boolean ensureOpen(ChannelPromise channelPromise) {
        if (this.this$0.isOpen()) {
            return true;
        }
        safeSetFailure(channelPromise, newClosedChannelException(AbstractChannel.access$1200(this.this$0), "ensureOpen(ChannelPromise)"));
        return false;
    }

    @Override // io.netty.channel.Channel$Unsafe
    public final void flush() {
        assertEventLoop();
        ChannelOutboundBuffer channelOutboundBuffer = this.outboundBuffer;
        if (channelOutboundBuffer == null) {
            return;
        }
        channelOutboundBuffer.addFlush();
        flush0();
    }

    public void flush0() {
        ChannelOutboundBuffer channelOutboundBuffer;
        if (this.inFlush0 || (channelOutboundBuffer = this.outboundBuffer) == null || channelOutboundBuffer.isEmpty()) {
            return;
        }
        this.inFlush0 = true;
        if (!this.this$0.isActive()) {
            try {
                if (!channelOutboundBuffer.isEmpty()) {
                    if (this.this$0.isOpen()) {
                        channelOutboundBuffer.failFlushed(new NotYetConnectedException(), true);
                    } else {
                        channelOutboundBuffer.failFlushed(newClosedChannelException(AbstractChannel.access$1200(this.this$0), "flush0()"), false);
                    }
                }
                return;
            } finally {
                this.inFlush0 = false;
            }
        }
        try {
            this.this$0.doWrite(channelOutboundBuffer);
            this.inFlush0 = false;
        } catch (Throwable th) {
            try {
                handleWriteError(th);
            } finally {
                this.inFlush0 = false;
            }
        }
    }

    public final void handleWriteError(Throwable th) {
        if ((th instanceof IOException) && this.this$0.config().isAutoClose()) {
            AbstractChannel.access$1202(this.this$0, th);
            close(voidPromise(), th, newClosedChannelException(th, "flush0()"), false);
            return;
        }
        try {
            shutdownOutput(voidPromise(), th);
        } catch (Throwable th2) {
            AbstractChannel.access$1202(this.this$0, th);
            close(voidPromise(), th2, newClosedChannelException(th, "flush0()"), false);
        }
    }

    @Override // io.netty.channel.Channel$Unsafe
    public final SocketAddress localAddress() {
        return this.this$0.localAddress0();
    }

    @Override // io.netty.channel.Channel$Unsafe
    public final ChannelOutboundBuffer outboundBuffer() {
        return this.outboundBuffer;
    }

    public Executor prepareToClose() {
        return null;
    }

    @Override // io.netty.channel.Channel$Unsafe
    public RecvByteBufAllocator$Handle recvBufAllocHandle() {
        RecvByteBufAllocator$Handle recvByteBufAllocator$Handle = this.recvHandle;
        if (recvByteBufAllocator$Handle != null) {
            return recvByteBufAllocator$Handle;
        }
        RecvByteBufAllocator$Handle recvByteBufAllocator$HandleNewHandle = this.this$0.config().getRecvByteBufAllocator().newHandle();
        this.recvHandle = recvByteBufAllocator$HandleNewHandle;
        return recvByteBufAllocator$HandleNewHandle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.channel.Channel$Unsafe
    public final void register(EventLoop eventLoop, ChannelPromise channelPromise) {
        ObjectUtil.checkNotNull(eventLoop, "eventLoop");
        if (this.this$0.isRegistered()) {
            channelPromise.setFailure(new IllegalStateException("registered to an event loop already"));
            return;
        }
        if (!this.this$0.isCompatible(eventLoop)) {
            channelPromise.setFailure(new IllegalStateException("incompatible event loop type: ".concat(eventLoop.getClass().getName())));
            return;
        }
        AbstractChannel.access$102(this.this$0, eventLoop);
        if (eventLoop.inEventLoop()) {
            register0(channelPromise);
            return;
        }
        try {
            eventLoop.execute(new AbstractChannel$AbstractUnsafe$1(this, channelPromise));
        } catch (Throwable th) {
            AbstractChannel.access$300().warn("Force-closing a channel whose registration task was not accepted by an event loop: {}", this.this$0, th);
            closeForcibly();
            AbstractChannel.access$400(this.this$0).setClosed();
            safeSetFailure(channelPromise, th);
        }
    }

    @Override // io.netty.channel.Channel$Unsafe
    public final SocketAddress remoteAddress() {
        return this.this$0.remoteAddress0();
    }

    public final void safeSetFailure(ChannelPromise channelPromise, Throwable th) {
        if ((channelPromise instanceof VoidChannelPromise) || channelPromise.tryFailure(th)) {
            return;
        }
        AbstractChannel.access$300().warn("Failed to mark a promise as failure because it's done already: {}", channelPromise, th);
    }

    public final void safeSetSuccess(ChannelPromise channelPromise) {
        if ((channelPromise instanceof VoidChannelPromise) || channelPromise.trySuccess()) {
            return;
        }
        AbstractChannel.access$300().warn("Failed to mark a promise as success because it is done already: {}", channelPromise);
    }

    @Override // io.netty.channel.Channel$Unsafe
    public final ChannelPromise voidPromise() {
        assertEventLoop();
        return AbstractChannel.access$1300(this.this$0);
    }

    @Override // io.netty.channel.Channel$Unsafe
    public final void write(Object obj, ChannelPromise channelPromise) {
        assertEventLoop();
        ChannelOutboundBuffer channelOutboundBuffer = this.outboundBuffer;
        if (channelOutboundBuffer == null) {
            try {
                ReferenceCountUtil.release(obj);
                return;
            } finally {
                safeSetFailure(channelPromise, newClosedChannelException(AbstractChannel.access$1200(this.this$0), "write(Object, ChannelPromise)"));
            }
        }
        try {
            obj = this.this$0.filterOutboundMessage(obj);
            int size = AbstractChannel.access$500(this.this$0).estimatorHandle().size(obj);
            if (size < 0) {
                size = 0;
            }
            channelOutboundBuffer.addMessage(obj, size, channelPromise);
        } catch (Throwable th) {
            try {
                ReferenceCountUtil.release(obj);
            } finally {
                safeSetFailure(channelPromise, th);
            }
        }
    }

    private void assertEventLoop() {
    }

    @Override // io.netty.channel.Channel$Unsafe
    public final void deregister(ChannelPromise channelPromise) {
        assertEventLoop();
        deregister(channelPromise, false);
    }

    public final void shutdownOutput(ChannelPromise channelPromise) {
        assertEventLoop();
        shutdownOutput(channelPromise, null);
    }

    @Override // io.netty.channel.Channel$Unsafe
    public void close(ChannelPromise channelPromise) {
        assertEventLoop();
        ClosedChannelException closedChannelExceptionNewInstance = StacklessClosedChannelException.newInstance(AbstractChannel.class, "close(ChannelPromise)");
        close(channelPromise, closedChannelExceptionNewInstance, closedChannelExceptionNewInstance, false);
    }
}
