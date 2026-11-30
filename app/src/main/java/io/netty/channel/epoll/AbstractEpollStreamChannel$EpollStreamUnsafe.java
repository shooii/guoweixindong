package io.netty.channel.epoll;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.RecvByteBufAllocator$ExtendedHandle;
import java.io.IOException;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractEpollStreamChannel$EpollStreamUnsafe extends AbstractEpollChannel$AbstractEpollUnsafe {
    final /* synthetic */ AbstractEpollStreamChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractEpollStreamChannel$EpollStreamUnsafe(AbstractEpollStreamChannel abstractEpollStreamChannel) {
        super(abstractEpollStreamChannel);
        this.this$0 = abstractEpollStreamChannel;
    }

    private void handleReadException(ChannelPipeline channelPipeline, ByteBuf byteBuf, Throwable th, boolean z, EpollRecvByteAllocatorHandle epollRecvByteAllocatorHandle) {
        if (byteBuf != null) {
            if (byteBuf.isReadable()) {
                this.readPending = false;
                channelPipeline.fireChannelRead(byteBuf);
            } else {
                byteBuf.release();
            }
        }
        epollRecvByteAllocatorHandle.readComplete();
        channelPipeline.fireChannelReadComplete();
        channelPipeline.fireExceptionCaught(th);
        if (z || (th instanceof OutOfMemoryError) || (th instanceof IOException)) {
            shutdownInput(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[Catch: all -> 0x0040, TryCatch #1 {all -> 0x0040, blocks: (B:9:0x0037, B:25:0x006d, B:29:0x0083, B:41:0x00a5, B:44:0x00ae, B:15:0x0048, B:17:0x0050, B:19:0x005a, B:21:0x005f, B:23:0x0067), top: B:73:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x005a A[Catch: all -> 0x0040, TryCatch #1 {all -> 0x0040, blocks: (B:9:0x0037, B:25:0x006d, B:29:0x0083, B:41:0x00a5, B:44:0x00ae, B:15:0x0048, B:17:0x0050, B:19:0x005a, B:21:0x005f, B:23:0x0067), top: B:73:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x005f A[Catch: all -> 0x0040, TryCatch #1 {all -> 0x0040, blocks: (B:9:0x0037, B:25:0x006d, B:29:0x0083, B:41:0x00a5, B:44:0x00ae, B:15:0x0048, B:17:0x0050, B:19:0x005a, B:21:0x005f, B:23:0x0067), top: B:73:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0067 A[Catch: all -> 0x0040, TryCatch #1 {all -> 0x0040, blocks: (B:9:0x0037, B:25:0x006d, B:29:0x0083, B:41:0x00a5, B:44:0x00ae, B:15:0x0048, B:17:0x0050, B:19:0x005a, B:21:0x005f, B:23:0x0067), top: B:73:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x008a  */
    /* JADX WARN: Code duplicated, block: B:40:0x009d A[Catch: all -> 0x0097, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0097, blocks: (B:26:0x0071, B:28:0x0080, B:40:0x009d), top: B:77:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ae A[Catch: all -> 0x0040, PHI: r4
  0x00ae: PHI (r4v13 java.util.Queue) = (r4v5 java.util.Queue), (r4v14 java.util.Queue), (r4v14 java.util.Queue) binds: [B:42:0x00ab, B:22:0x0065, B:23:0x0067] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x0040, blocks: (B:9:0x0037, B:25:0x006d, B:29:0x0083, B:41:0x00a5, B:44:0x00ae, B:15:0x0048, B:17:0x0050, B:19:0x005a, B:21:0x005f, B:23:0x0067), top: B:73:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d7 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:60:0x00db A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e1 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:71:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[LOOP:0: B:7:0x0033->B:83:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    @Override // io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe
    public void epollInReady() {
        Queue queue;
        ByteBuf byteBuf;
        ByteBuf byteBufAllocate;
        Throwable th;
        boolean z;
        boolean zIsAutoRead;
        AbstractEpollStreamChannel$SpliceInTask abstractEpollStreamChannel$SpliceInTask;
        boolean zSpliceIn;
        EpollChannelConfig epollChannelConfigMo155config = this.this$0.mo155config();
        if (this.this$0.shouldBreakEpollInReady(epollChannelConfigMo155config)) {
            clearEpollIn0();
            return;
        }
        EpollRecvByteAllocatorHandle epollRecvByteAllocatorHandleRecvBufAllocHandle = recvBufAllocHandle();
        epollRecvByteAllocatorHandleRecvBufAllocHandle.edgeTriggered(this.this$0.isFlagSet(Native.EPOLLET));
        ChannelPipeline channelPipelinePipeline = this.this$0.pipeline();
        ByteBufAllocator allocator = epollChannelConfigMo155config.getAllocator();
        epollRecvByteAllocatorHandleRecvBufAllocHandle.reset(epollChannelConfigMo155config);
        epollInBefore();
        Queue queueAccess$400 = null;
        while (true) {
            boolean z2 = false;
            if (queueAccess$400 != null) {
                abstractEpollStreamChannel$SpliceInTask = (AbstractEpollStreamChannel$SpliceInTask) queueAccess$400.peek();
                if (abstractEpollStreamChannel$SpliceInTask == null) {
                    byteBufAllocate = epollRecvByteAllocatorHandleRecvBufAllocHandle.allocate(allocator);
                    epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead(this.this$0.doReadBytes(byteBufAllocate));
                    if (epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead() <= 0) {
                        epollRecvByteAllocatorHandleRecvBufAllocHandle.incMessagesRead(1);
                        this.readPending = false;
                        channelPipelinePipeline.fireChannelRead(byteBufAllocate);
                        if (this.this$0.shouldBreakEpollInReady(epollChannelConfigMo155config)) {
                            if (!epollRecvByteAllocatorHandleRecvBufAllocHandle.continueReading()) {
                            }
                        }
                        z = false;
                        break;
                    }
                    byteBufAllocate.release();
                    if (epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead() < 0) {
                    }
                    if (z) {
                        break;
                    }
                    this.readPending = false;
                    break;
                }
                zSpliceIn = abstractEpollStreamChannel$SpliceInTask.spliceIn(epollRecvByteAllocatorHandleRecvBufAllocHandle);
                if (epollRecvByteAllocatorHandleRecvBufAllocHandle.isReceivedRdHup()) {
                    shutdownInput(true);
                }
                if (!zSpliceIn) {
                    if (this.this$0.isActive()) {
                        queueAccess$400.remove();
                    }
                    if (!epollRecvByteAllocatorHandleRecvBufAllocHandle.continueReading()) {
                    }
                }
                z = false;
                break;
            }
            try {
                queueAccess$400 = AbstractEpollStreamChannel.access$400(this.this$0);
                try {
                    if (queueAccess$400 != null) {
                        abstractEpollStreamChannel$SpliceInTask = (AbstractEpollStreamChannel$SpliceInTask) queueAccess$400.peek();
                        if (abstractEpollStreamChannel$SpliceInTask == null) {
                            zSpliceIn = abstractEpollStreamChannel$SpliceInTask.spliceIn(epollRecvByteAllocatorHandleRecvBufAllocHandle);
                            if (epollRecvByteAllocatorHandleRecvBufAllocHandle.isReceivedRdHup()) {
                                shutdownInput(true);
                            }
                            if (!zSpliceIn) {
                                if (this.this$0.isActive()) {
                                    queueAccess$400.remove();
                                }
                                if (!epollRecvByteAllocatorHandleRecvBufAllocHandle.continueReading()) {
                                }
                            }
                            z = false;
                            break;
                        }
                    }
                    epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead(this.this$0.doReadBytes(byteBufAllocate));
                    if (epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead() <= 0) {
                        epollRecvByteAllocatorHandleRecvBufAllocHandle.incMessagesRead(1);
                        this.readPending = false;
                        channelPipelinePipeline.fireChannelRead(byteBufAllocate);
                        if (this.this$0.shouldBreakEpollInReady(epollChannelConfigMo155config)) {
                            if (!epollRecvByteAllocatorHandleRecvBufAllocHandle.continueReading()) {
                            }
                        }
                        z = false;
                        break;
                    }
                    byteBufAllocate.release();
                    z = epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead() < 0;
                    if (z) {
                        break;
                    }
                    try {
                        this.readPending = false;
                        break;
                    } catch (Throwable th2) {
                        th = th2;
                        queue = queueAccess$400;
                        byteBuf = null;
                        z2 = z;
                        th = th;
                        try {
                            this.handleReadException(channelPipelinePipeline, byteBuf, th, z2, epollRecvByteAllocatorHandleRecvBufAllocHandle);
                            if (queue == null) {
                                return;
                            }
                            if (zIsAutoRead) {
                                return;
                            } else {
                                return;
                            }
                        } finally {
                            if (queue == null) {
                                this.epollInFinally(epollChannelConfigMo155config);
                            } else if (!epollChannelConfigMo155config.isAutoRead()) {
                                this.this$0.clearEpollIn();
                            }
                        }
                    }
                } catch (Throwable th3) {
                    this = this;
                    th = th3;
                    queue = queueAccess$400;
                    byteBuf = byteBufAllocate;
                    this.handleReadException(channelPipelinePipeline, byteBuf, th, z2, epollRecvByteAllocatorHandleRecvBufAllocHandle);
                    if (queue == null) {
                        return;
                    }
                    if (zIsAutoRead) {
                        return;
                    } else {
                        return;
                    }
                }
                byteBufAllocate = epollRecvByteAllocatorHandleRecvBufAllocHandle.allocate(allocator);
            } catch (Throwable th4) {
                th = th4;
                queue = queueAccess$400;
                byteBuf = null;
                th = th;
                this.handleReadException(channelPipelinePipeline, byteBuf, th, z2, epollRecvByteAllocatorHandleRecvBufAllocHandle);
                if (queue == null) {
                    return;
                }
                if (zIsAutoRead) {
                    return;
                } else {
                    return;
                }
            }
        }
        epollRecvByteAllocatorHandleRecvBufAllocHandle.readComplete();
        channelPipelinePipeline.fireChannelReadComplete();
        if (z) {
            shutdownInput(false);
        }
        if (queueAccess$400 == null) {
            epollInFinally(epollChannelConfigMo155config);
        } else {
            if (epollChannelConfigMo155config.isAutoRead()) {
                return;
            }
            this.this$0.clearEpollIn();
        }
    }

    @Override // io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe
    public EpollRecvByteAllocatorHandle newEpollHandle(RecvByteBufAllocator$ExtendedHandle recvByteBufAllocator$ExtendedHandle) {
        return new EpollRecvByteAllocatorStreamingHandle(recvByteBufAllocator$ExtendedHandle);
    }

    @Override // io.netty.channel.AbstractChannel$AbstractUnsafe
    public Executor prepareToClose() {
        return super.prepareToClose();
    }
}
