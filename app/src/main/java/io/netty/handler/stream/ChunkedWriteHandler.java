package io.netty.handler.stream;

import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ChunkedWriteHandler extends ChannelDuplexHandler {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) ChunkedWriteHandler.class);
    private volatile ChannelHandlerContext ctx;
    private final Queue<ChunkedWriteHandler$PendingWrite> queue = new ArrayDeque();

    @Deprecated
    public ChunkedWriteHandler(int i) {
        ObjectUtil.checkPositive(i, "maxPendingWrites");
    }

    public static /* synthetic */ void access$000(ChunkedWriteHandler chunkedWriteHandler, ChannelHandlerContext channelHandlerContext) {
        chunkedWriteHandler.resumeTransfer0(channelHandlerContext);
    }

    public static /* synthetic */ void access$100(ChannelFuture channelFuture, ChunkedWriteHandler$PendingWrite chunkedWriteHandler$PendingWrite) {
        handleEndOfInputFuture(channelFuture, chunkedWriteHandler$PendingWrite);
    }

    public static /* synthetic */ void access$200(ChunkedWriteHandler chunkedWriteHandler, ChannelFuture channelFuture, ChunkedWriteHandler$PendingWrite chunkedWriteHandler$PendingWrite, boolean z) {
        chunkedWriteHandler.handleFuture(channelFuture, chunkedWriteHandler$PendingWrite, z);
    }

    private static void closeInput(ChunkedInput<?> chunkedInput) {
        try {
            chunkedInput.close();
        } catch (Throwable th) {
            if (logger.isWarnEnabled()) {
                logger.warn("Failed to close a chunked input.", th);
            }
        }
    }

    private void discard(Throwable th) {
        while (true) {
            ChunkedWriteHandler$PendingWrite chunkedWriteHandler$PendingWritePoll = this.queue.poll();
            if (chunkedWriteHandler$PendingWritePoll == null) {
                return;
            }
            Object obj = chunkedWriteHandler$PendingWritePoll.msg;
            if (obj instanceof ChunkedInput) {
                ChunkedInput chunkedInput = (ChunkedInput) obj;
                try {
                    boolean zIsEndOfInput = chunkedInput.isEndOfInput();
                    long length = chunkedInput.length();
                    closeInput(chunkedInput);
                    if (zIsEndOfInput) {
                        chunkedWriteHandler$PendingWritePoll.success(length);
                    } else {
                        if (th == null) {
                            th = new ClosedChannelException();
                        }
                        chunkedWriteHandler$PendingWritePoll.fail(th);
                    }
                } catch (Exception e) {
                    closeInput(chunkedInput);
                    chunkedWriteHandler$PendingWritePoll.fail(e);
                    InternalLogger internalLogger = logger;
                    if (internalLogger.isWarnEnabled()) {
                        internalLogger.warn(ChunkedInput.class.getSimpleName().concat(" failed"), (Throwable) e);
                    }
                }
            } else {
                if (th == null) {
                    th = new ClosedChannelException();
                }
                chunkedWriteHandler$PendingWritePoll.fail(th);
            }
        }
    }

    private void doFlush(ChannelHandlerContext channelHandlerContext) {
        ChunkedWriteHandler$PendingWrite chunkedWriteHandler$PendingWritePeek;
        Channel channel = channelHandlerContext.channel();
        Object obj = null;
        if (!channel.isActive()) {
            discard(null);
            return;
        }
        ByteBufAllocator byteBufAllocatorAlloc = channelHandlerContext.alloc();
        boolean z = true;
        while (channel.isWritable() && (chunkedWriteHandler$PendingWritePeek = this.queue.peek()) != null) {
            if (chunkedWriteHandler$PendingWritePeek.promise.isDone()) {
                this.queue.remove();
            } else {
                Object obj2 = chunkedWriteHandler$PendingWritePeek.msg;
                if (obj2 instanceof ChunkedInput) {
                    ChunkedInput chunkedInput = (ChunkedInput) obj2;
                    try {
                        Object chunk = chunkedInput.readChunk(byteBufAllocatorAlloc);
                        try {
                            boolean zIsEndOfInput = chunkedInput.isEndOfInput();
                            if (chunk == null ? !zIsEndOfInput : false) {
                                break;
                            }
                            if (chunk == null) {
                                chunk = Unpooled.EMPTY_BUFFER;
                            }
                            if (zIsEndOfInput) {
                                this.queue.remove();
                            }
                            ChannelFuture channelFutureWriteAndFlush = channelHandlerContext.writeAndFlush(chunk);
                            if (!zIsEndOfInput) {
                                boolean z2 = !channel.isWritable();
                                if (channelFutureWriteAndFlush.isDone()) {
                                    handleFuture(channelFutureWriteAndFlush, chunkedWriteHandler$PendingWritePeek, z2);
                                } else {
                                    channelFutureWriteAndFlush.addListener(new ChunkedWriteHandler$3(this, chunkedWriteHandler$PendingWritePeek, z2));
                                }
                            } else if (channelFutureWriteAndFlush.isDone()) {
                                handleEndOfInputFuture(channelFutureWriteAndFlush, chunkedWriteHandler$PendingWritePeek);
                            } else {
                                channelFutureWriteAndFlush.addListener(new ChunkedWriteHandler$2(this, chunkedWriteHandler$PendingWritePeek));
                            }
                            z = false;
                        } catch (Throwable th) {
                            th = th;
                            obj = chunk;
                            this.queue.remove();
                            if (obj != null) {
                                ReferenceCountUtil.release(obj);
                            }
                            closeInput(chunkedInput);
                            chunkedWriteHandler$PendingWritePeek.fail(th);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    this.queue.remove();
                    channelHandlerContext.write(obj2, chunkedWriteHandler$PendingWritePeek.promise);
                    z = true;
                }
                if (!channel.isActive()) {
                    discard(new ClosedChannelException());
                    break;
                }
            }
        }
        if (z) {
            channelHandlerContext.flush();
        }
    }

    private static void handleEndOfInputFuture(ChannelFuture channelFuture, ChunkedWriteHandler$PendingWrite chunkedWriteHandler$PendingWrite) {
        ChunkedInput chunkedInput = (ChunkedInput) chunkedWriteHandler$PendingWrite.msg;
        if (!channelFuture.isSuccess()) {
            closeInput(chunkedInput);
            chunkedWriteHandler$PendingWrite.fail(channelFuture.cause());
            return;
        }
        long jProgress = chunkedInput.progress();
        long length = chunkedInput.length();
        closeInput(chunkedInput);
        chunkedWriteHandler$PendingWrite.progress(jProgress, length);
        chunkedWriteHandler$PendingWrite.success(length);
    }

    private void handleFuture(ChannelFuture channelFuture, ChunkedWriteHandler$PendingWrite chunkedWriteHandler$PendingWrite, boolean z) {
        ChunkedInput chunkedInput = (ChunkedInput) chunkedWriteHandler$PendingWrite.msg;
        if (!channelFuture.isSuccess()) {
            closeInput(chunkedInput);
            chunkedWriteHandler$PendingWrite.fail(channelFuture.cause());
            return;
        }
        chunkedWriteHandler$PendingWrite.progress(chunkedInput.progress(), chunkedInput.length());
        if (z && channelFuture.channel().isWritable()) {
            resumeTransfer();
        }
    }

    private void resumeTransfer0(ChannelHandlerContext channelHandlerContext) {
        try {
            doFlush(channelHandlerContext);
        } catch (Exception e) {
            logger.warn("Unexpected exception while sending chunks.", (Throwable) e);
        }
    }

    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        doFlush(channelHandlerContext);
        channelHandlerContext.fireChannelInactive();
    }

    public void channelWritabilityChanged(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (channelHandlerContext.channel().isWritable()) {
            doFlush(channelHandlerContext);
        }
        channelHandlerContext.fireChannelWritabilityChanged();
    }

    public void flush(ChannelHandlerContext channelHandlerContext) throws Exception {
        doFlush(channelHandlerContext);
    }

    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.ctx = channelHandlerContext;
    }

    public void resumeTransfer() {
        ChannelHandlerContext channelHandlerContext = this.ctx;
        if (channelHandlerContext == null) {
            return;
        }
        if (channelHandlerContext.executor().inEventLoop()) {
            resumeTransfer0(channelHandlerContext);
        } else {
            channelHandlerContext.executor().execute(new ChunkedWriteHandler$1(this, channelHandlerContext));
        }
    }

    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        this.queue.add(new ChunkedWriteHandler$PendingWrite(obj, channelPromise));
    }

    public ChunkedWriteHandler() {
    }
}
