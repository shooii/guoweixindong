package io.netty.handler.codec.http2;

import defpackage.qg2;
import io.netty.channel.Channel$Unsafe;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPromise;
import io.netty.channel.EventLoop;
import io.netty.channel.RecvByteBufAllocator$Handle;
import io.netty.channel.VoidChannelPromise;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.net.SocketAddress;
import java.nio.channels.ClosedChannelException;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class AbstractHttp2StreamChannel$Http2ChannelUnsafe implements Channel$Unsafe {
    private boolean closeInitiated;
    private boolean readEOS;
    private RecvByteBufAllocator$Handle recvHandle;
    final /* synthetic */ AbstractHttp2StreamChannel this$0;
    private final VoidChannelPromise unsafeVoidPromise;
    private boolean writeDoneAndNoFlush;

    private AbstractHttp2StreamChannel$Http2ChannelUnsafe(AbstractHttp2StreamChannel abstractHttp2StreamChannel) {
        this.this$0 = abstractHttp2StreamChannel;
        this.unsafeVoidPromise = new VoidChannelPromise(abstractHttp2StreamChannel, false);
    }

    public static /* synthetic */ void access$1100(AbstractHttp2StreamChannel$Http2ChannelUnsafe abstractHttp2StreamChannel$Http2ChannelUnsafe, ChannelPromise channelPromise) {
        abstractHttp2StreamChannel$Http2ChannelUnsafe.safeSetSuccess(channelPromise);
    }

    public static /* synthetic */ void access$2000(AbstractHttp2StreamChannel$Http2ChannelUnsafe abstractHttp2StreamChannel$Http2ChannelUnsafe, ChannelFuture channelFuture, ChannelPromise channelPromise) {
        abstractHttp2StreamChannel$Http2ChannelUnsafe.firstWriteComplete(channelFuture, channelPromise);
    }

    public static /* synthetic */ void access$2100(AbstractHttp2StreamChannel$Http2ChannelUnsafe abstractHttp2StreamChannel$Http2ChannelUnsafe, ChannelFuture channelFuture, ChannelPromise channelPromise) {
        abstractHttp2StreamChannel$Http2ChannelUnsafe.writeComplete(channelFuture, channelPromise);
    }

    private void fireChannelInactiveAndDeregister(ChannelPromise channelPromise, boolean z) {
        if (channelPromise.setUncancellable()) {
            if (AbstractHttp2StreamChannel.access$400(this.this$0)) {
                invokeLater(new AbstractHttp2StreamChannel$Http2ChannelUnsafe$2(this, z, channelPromise));
            } else {
                channelPromise.setSuccess();
            }
        }
    }

    private void firstWriteComplete(ChannelFuture channelFuture, ChannelPromise channelPromise) {
        Throwable thCause = channelFuture.cause();
        if (thCause == null) {
            channelPromise.setSuccess();
        } else {
            closeForcibly();
            channelPromise.setFailure(wrapStreamClosedError(thCause));
        }
    }

    private void invokeLater(Runnable runnable) {
        try {
            this.this$0.eventLoop().execute(runnable);
        } catch (RejectedExecutionException e) {
            AbstractHttp2StreamChannel.access$1200().warn("Can't invoke task later as EventLoop rejected it", (Throwable) e);
        }
    }

    private Object pollQueuedMessage() {
        if (AbstractHttp2StreamChannel.access$800(this.this$0) == null) {
            return null;
        }
        return AbstractHttp2StreamChannel.access$800(this.this$0).poll();
    }

    private void safeSetSuccess(ChannelPromise channelPromise) {
        if ((channelPromise instanceof VoidChannelPromise) || channelPromise.trySuccess()) {
            return;
        }
        AbstractHttp2StreamChannel.access$1200().warn("Failed to mark a promise as success because it is done already: {}", channelPromise);
    }

    private void updateLocalWindowIfNeeded() {
        if (AbstractHttp2StreamChannel.access$1600(this.this$0) != 0) {
            int iAccess$1600 = AbstractHttp2StreamChannel.access$1600(this.this$0);
            AbstractHttp2StreamChannel.access$1602(this.this$0, 0);
            AbstractHttp2StreamChannel abstractHttp2StreamChannel = this.this$0;
            ChannelFuture channelFutureWrite0 = abstractHttp2StreamChannel.write0(abstractHttp2StreamChannel.parentContext(), new DefaultHttp2WindowUpdateFrame(iAccess$1600).stream((Http2FrameStream) AbstractHttp2StreamChannel.access$700(this.this$0)));
            this.writeDoneAndNoFlush = true;
            boolean zIsDone = channelFutureWrite0.isDone();
            AbstractHttp2StreamChannel abstractHttp2StreamChannel2 = this.this$0;
            if (zIsDone) {
                AbstractHttp2StreamChannel.access$000(channelFutureWrite0, abstractHttp2StreamChannel2);
            } else {
                channelFutureWrite0.addListener(AbstractHttp2StreamChannel.access$1700(abstractHttp2StreamChannel2));
            }
        }
    }

    private Http2StreamFrame validateStreamFrame(Http2StreamFrame http2StreamFrame) {
        if (http2StreamFrame.stream() == null || http2StreamFrame.stream() == AbstractHttp2StreamChannel.access$700(this.this$0)) {
            return http2StreamFrame;
        }
        String string = http2StreamFrame.toString();
        ReferenceCountUtil.release(http2StreamFrame);
        qg2.a("Stream ", http2StreamFrame.stream(), " must not be set on the frame: ", string);
        return null;
    }

    private Throwable wrapStreamClosedError(Throwable th) {
        return ((th instanceof Http2Exception) && ((Http2Exception) th).error() == Http2Error.STREAM_CLOSED) ? new ClosedChannelException().initCause(th) : th;
    }

    private void writeComplete(ChannelFuture channelFuture, ChannelPromise channelPromise) {
        Throwable thCause = channelFuture.cause();
        if (thCause == null) {
            channelPromise.setSuccess();
            return;
        }
        Throwable thWrapStreamClosedError = wrapStreamClosedError(thCause);
        if (thWrapStreamClosedError instanceof IOException) {
            if (AbstractHttp2StreamChannel.access$2200(this.this$0).isAutoClose()) {
                closeForcibly();
            } else {
                AbstractHttp2StreamChannel.access$902(this.this$0, true);
            }
        }
        channelPromise.setFailure(thWrapStreamClosedError);
    }

    private void writeHttp2StreamFrame(Http2StreamFrame http2StreamFrame, ChannelPromise channelPromise) {
        if (!AbstractHttp2StreamChannel.access$1800(this.this$0) && !Http2CodecUtil.isStreamIdValid(this.this$0.stream().id()) && !(http2StreamFrame instanceof Http2HeadersFrame)) {
            ReferenceCountUtil.release(http2StreamFrame);
            channelPromise.setFailure(new IllegalArgumentException("The first frame must be a headers frame. Was: " + http2StreamFrame.name()));
            return;
        }
        boolean zAccess$1802 = AbstractHttp2StreamChannel.access$1800(this.this$0) ? false : AbstractHttp2StreamChannel.access$1802(this.this$0, true);
        AbstractHttp2StreamChannel abstractHttp2StreamChannel = this.this$0;
        ChannelFuture channelFutureWrite0 = abstractHttp2StreamChannel.write0(abstractHttp2StreamChannel.parentContext(), http2StreamFrame);
        if (channelFutureWrite0.isDone()) {
            if (zAccess$1802) {
                firstWriteComplete(channelFutureWrite0, channelPromise);
                return;
            } else {
                writeComplete(channelFutureWrite0, channelPromise);
                return;
            }
        }
        long size = AbstractHttp2StreamChannel$FlowControlledFrameSizeEstimator.access$1900().size(http2StreamFrame);
        AbstractHttp2StreamChannel.access$200(this.this$0, size, false);
        channelFutureWrite0.addListener(new AbstractHttp2StreamChannel$Http2ChannelUnsafe$3(this, zAccess$1802, channelPromise, size));
        this.writeDoneAndNoFlush = true;
    }

    public void beginRead() {
        if (this.this$0.isActive()) {
            updateLocalWindowIfNeeded();
            int i = AbstractHttp2StreamChannel$5.$SwitchMap$io$netty$handler$codec$http2$AbstractHttp2StreamChannel$ReadStatus[AbstractHttp2StreamChannel.access$1300(this.this$0).ordinal()];
            if (i == 1) {
                AbstractHttp2StreamChannel.access$1302(this.this$0, AbstractHttp2StreamChannel$ReadStatus.IN_PROGRESS);
                doBeginRead();
            } else {
                if (i != 2) {
                    return;
                }
                AbstractHttp2StreamChannel.access$1302(this.this$0, AbstractHttp2StreamChannel$ReadStatus.REQUESTED);
            }
        }
    }

    public void bind(SocketAddress socketAddress, ChannelPromise channelPromise) {
        if (channelPromise.setUncancellable()) {
            channelPromise.setFailure(new UnsupportedOperationException());
        }
    }

    public void close(ChannelPromise channelPromise) {
        if (channelPromise.setUncancellable()) {
            if (this.closeInitiated) {
                if (AbstractHttp2StreamChannel.access$500(this.this$0).isDone()) {
                    channelPromise.setSuccess();
                    return;
                } else {
                    if (channelPromise instanceof VoidChannelPromise) {
                        return;
                    }
                    AbstractHttp2StreamChannel.access$500(this.this$0).addListener(new AbstractHttp2StreamChannel$Http2ChannelUnsafe$1(this, channelPromise));
                    return;
                }
            }
            this.closeInitiated = true;
            AbstractHttp2StreamChannel.access$602(this.this$0, false);
            boolean zIsActive = this.this$0.isActive();
            if (this.this$0.parent().isActive() && !this.readEOS && Http2CodecUtil.isStreamIdValid(AbstractHttp2StreamChannel.access$700(this.this$0).id())) {
                write(new DefaultHttp2ResetFrame(Http2Error.CANCEL).stream(this.this$0.stream()), this.this$0.unsafe().voidPromise());
                flush();
            }
            if (AbstractHttp2StreamChannel.access$800(this.this$0) != null) {
                while (true) {
                    Object objPoll = AbstractHttp2StreamChannel.access$800(this.this$0).poll();
                    if (objPoll == null) {
                        break;
                    } else {
                        ReferenceCountUtil.release(objPoll);
                    }
                }
                AbstractHttp2StreamChannel.access$802(this.this$0, null);
            }
            AbstractHttp2StreamChannel.access$902(this.this$0, true);
            AbstractHttp2StreamChannel.access$500(this.this$0).setSuccess();
            channelPromise.setSuccess();
            fireChannelInactiveAndDeregister(voidPromise(), zIsActive);
        }
    }

    public void closeForcibly() {
        close(this.this$0.unsafe().voidPromise());
    }

    public void connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        if (channelPromise.setUncancellable()) {
            channelPromise.setFailure(new UnsupportedOperationException());
        }
    }

    public void deregister(ChannelPromise channelPromise) {
        fireChannelInactiveAndDeregister(channelPromise, false);
    }

    public void disconnect(ChannelPromise channelPromise) {
        close(channelPromise);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0045 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:? A[LOOP:1: B:12:0x002f->B:39:?, LOOP_END, SYNTHETIC] */
    public void doBeginRead() {
        boolean zContinueReading;
        while (AbstractHttp2StreamChannel.access$1300(this.this$0) != AbstractHttp2StreamChannel$ReadStatus.IDLE) {
            Object objPollQueuedMessage = pollQueuedMessage();
            if (objPollQueuedMessage == null) {
                if (this.readEOS) {
                    AbstractHttp2StreamChannel.access$1400(this.this$0).closeForcibly();
                }
                flush();
                return;
            }
            RecvByteBufAllocator$Handle recvByteBufAllocator$HandleRecvBufAllocHandle = recvBufAllocHandle();
            recvByteBufAllocator$HandleRecvBufAllocHandle.reset(this.this$0.config());
            boolean z = false;
            while (true) {
                doRead0((Http2Frame) objPollQueuedMessage, recvByteBufAllocator$HandleRecvBufAllocHandle);
                if (!this.readEOS) {
                    zContinueReading = recvByteBufAllocator$HandleRecvBufAllocHandle.continueReading();
                    if (!zContinueReading) {
                        break;
                    }
                    z = zContinueReading;
                    objPollQueuedMessage = pollQueuedMessage();
                    if (objPollQueuedMessage == null) {
                        zContinueReading = z;
                        break;
                    }
                } else {
                    objPollQueuedMessage = pollQueuedMessage();
                    if (objPollQueuedMessage == null) {
                        zContinueReading = z;
                        break;
                    }
                }
            }
            if (zContinueReading && this.this$0.isParentReadInProgress() && !this.readEOS) {
                AbstractHttp2StreamChannel.access$1500(this.this$0);
            } else {
                notifyReadComplete(recvByteBufAllocator$HandleRecvBufAllocHandle, true);
            }
        }
    }

    public void doRead0(Http2Frame http2Frame, RecvByteBufAllocator$Handle recvByteBufAllocator$Handle) {
        int iInitialFlowControlledBytes;
        if (http2Frame instanceof Http2DataFrame) {
            iInitialFlowControlledBytes = ((Http2DataFrame) http2Frame).initialFlowControlledBytes();
            AbstractHttp2StreamChannel abstractHttp2StreamChannel = this.this$0;
            AbstractHttp2StreamChannel.access$1602(abstractHttp2StreamChannel, AbstractHttp2StreamChannel.access$1600(abstractHttp2StreamChannel) + iInitialFlowControlledBytes);
        } else {
            iInitialFlowControlledBytes = 9;
        }
        recvByteBufAllocator$Handle.attemptedBytesRead(iInitialFlowControlledBytes);
        recvByteBufAllocator$Handle.lastBytesRead(iInitialFlowControlledBytes);
        recvByteBufAllocator$Handle.incMessagesRead(1);
        this.this$0.pipeline().fireChannelRead(http2Frame);
    }

    public void flush() {
        if (!this.writeDoneAndNoFlush || this.this$0.isParentReadInProgress()) {
            return;
        }
        this.writeDoneAndNoFlush = false;
        AbstractHttp2StreamChannel abstractHttp2StreamChannel = this.this$0;
        abstractHttp2StreamChannel.flush0(abstractHttp2StreamChannel.parentContext());
    }

    public SocketAddress localAddress() {
        return this.this$0.parent().unsafe().localAddress();
    }

    public void notifyReadComplete(RecvByteBufAllocator$Handle recvByteBufAllocator$Handle, boolean z) {
        if (AbstractHttp2StreamChannel.access$600(this.this$0) || z) {
            AbstractHttp2StreamChannel.access$602(this.this$0, false);
            AbstractHttp2StreamChannel$ReadStatus abstractHttp2StreamChannel$ReadStatusAccess$1300 = AbstractHttp2StreamChannel.access$1300(this.this$0);
            AbstractHttp2StreamChannel$ReadStatus abstractHttp2StreamChannel$ReadStatus = AbstractHttp2StreamChannel$ReadStatus.REQUESTED;
            AbstractHttp2StreamChannel abstractHttp2StreamChannel = this.this$0;
            if (abstractHttp2StreamChannel$ReadStatusAccess$1300 == abstractHttp2StreamChannel$ReadStatus) {
                AbstractHttp2StreamChannel.access$1302(abstractHttp2StreamChannel, AbstractHttp2StreamChannel$ReadStatus.IN_PROGRESS);
            } else {
                AbstractHttp2StreamChannel.access$1302(abstractHttp2StreamChannel, AbstractHttp2StreamChannel$ReadStatus.IDLE);
            }
            recvByteBufAllocator$Handle.readComplete();
            this.this$0.pipeline().fireChannelReadComplete();
            flush();
            if (this.readEOS) {
                AbstractHttp2StreamChannel.access$1400(this.this$0).closeForcibly();
            }
        }
    }

    public ChannelOutboundBuffer outboundBuffer() {
        return null;
    }

    public void readEOS() {
        this.readEOS = true;
    }

    public RecvByteBufAllocator$Handle recvBufAllocHandle() {
        if (this.recvHandle == null) {
            RecvByteBufAllocator$Handle recvByteBufAllocator$HandleNewHandle = this.this$0.config().getRecvByteBufAllocator().newHandle();
            this.recvHandle = recvByteBufAllocator$HandleNewHandle;
            recvByteBufAllocator$HandleNewHandle.reset(this.this$0.config());
        }
        return this.recvHandle;
    }

    public void register(EventLoop eventLoop, ChannelPromise channelPromise) {
        if (channelPromise.setUncancellable()) {
            if (AbstractHttp2StreamChannel.access$400(this.this$0)) {
                channelPromise.setFailure(new UnsupportedOperationException("Re-register is not supported"));
                return;
            }
            AbstractHttp2StreamChannel.access$402(this.this$0, true);
            channelPromise.setSuccess();
            this.this$0.pipeline().fireChannelRegistered();
            if (this.this$0.isActive()) {
                this.this$0.pipeline().fireChannelActive();
            }
        }
    }

    public SocketAddress remoteAddress() {
        return this.this$0.parent().unsafe().remoteAddress();
    }

    public ChannelPromise voidPromise() {
        return this.unsafeVoidPromise;
    }

    public void write(Object obj, ChannelPromise channelPromise) {
        if (!channelPromise.setUncancellable()) {
            ReferenceCountUtil.release(obj);
            return;
        }
        if (!this.this$0.isActive() || (AbstractHttp2StreamChannel.access$900(this.this$0) && ((obj instanceof Http2HeadersFrame) || (obj instanceof Http2DataFrame)))) {
            ReferenceCountUtil.release(obj);
            channelPromise.setFailure(new ClosedChannelException());
            return;
        }
        try {
            if (obj instanceof Http2StreamFrame) {
                writeHttp2StreamFrame(validateStreamFrame((Http2StreamFrame) obj).stream(this.this$0.stream()), channelPromise);
                return;
            }
            String string = obj.toString();
            ReferenceCountUtil.release(obj);
            channelPromise.setFailure(new IllegalArgumentException("Message must be an " + StringUtil.simpleClassName((Class<?>) Http2StreamFrame.class) + ": " + string));
        } catch (Throwable th) {
            channelPromise.tryFailure(th);
        }
    }

    public /* synthetic */ AbstractHttp2StreamChannel$Http2ChannelUnsafe(AbstractHttp2StreamChannel abstractHttp2StreamChannel, AbstractHttp2StreamChannel$1 abstractHttp2StreamChannel$1) {
        this(abstractHttp2StreamChannel);
    }
}
