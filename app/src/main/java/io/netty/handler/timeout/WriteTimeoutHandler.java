package io.netty.handler.timeout;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.ScheduledFuture;
import io.netty.util.internal.ObjectUtil;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WriteTimeoutHandler extends ChannelOutboundHandlerAdapter {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long MIN_TIMEOUT_NANOS = 1000000;
    private boolean closed;
    private WriteTimeoutHandler$WriteTimeoutTask lastTask;
    private final long timeoutNanos;

    public WriteTimeoutHandler(long j, TimeUnit timeUnit) {
        ObjectUtil.checkNotNull(timeUnit, "unit");
        if (j <= 0) {
            this.timeoutNanos = 0L;
        } else {
            this.timeoutNanos = Math.max(timeUnit.toNanos(j), MIN_TIMEOUT_NANOS);
        }
    }

    public static /* synthetic */ void access$100(WriteTimeoutHandler writeTimeoutHandler, WriteTimeoutHandler$WriteTimeoutTask writeTimeoutHandler$WriteTimeoutTask) {
        writeTimeoutHandler.removeWriteTimeoutTask(writeTimeoutHandler$WriteTimeoutTask);
    }

    private void addWriteTimeoutTask(WriteTimeoutHandler$WriteTimeoutTask writeTimeoutHandler$WriteTimeoutTask) {
        WriteTimeoutHandler$WriteTimeoutTask writeTimeoutHandler$WriteTimeoutTask2 = this.lastTask;
        if (writeTimeoutHandler$WriteTimeoutTask2 != null) {
            writeTimeoutHandler$WriteTimeoutTask2.next = writeTimeoutHandler$WriteTimeoutTask;
            writeTimeoutHandler$WriteTimeoutTask.prev = writeTimeoutHandler$WriteTimeoutTask2;
        }
        this.lastTask = writeTimeoutHandler$WriteTimeoutTask;
    }

    private void removeWriteTimeoutTask(WriteTimeoutHandler$WriteTimeoutTask writeTimeoutHandler$WriteTimeoutTask) {
        WriteTimeoutHandler$WriteTimeoutTask writeTimeoutHandler$WriteTimeoutTask2 = this.lastTask;
        if (writeTimeoutHandler$WriteTimeoutTask == writeTimeoutHandler$WriteTimeoutTask2) {
            WriteTimeoutHandler$WriteTimeoutTask writeTimeoutHandler$WriteTimeoutTask3 = writeTimeoutHandler$WriteTimeoutTask2.prev;
            this.lastTask = writeTimeoutHandler$WriteTimeoutTask3;
            if (writeTimeoutHandler$WriteTimeoutTask3 != null) {
                writeTimeoutHandler$WriteTimeoutTask3.next = null;
            }
        } else {
            WriteTimeoutHandler$WriteTimeoutTask writeTimeoutHandler$WriteTimeoutTask4 = writeTimeoutHandler$WriteTimeoutTask.prev;
            if (writeTimeoutHandler$WriteTimeoutTask4 == null && writeTimeoutHandler$WriteTimeoutTask.next == null) {
                return;
            }
            WriteTimeoutHandler$WriteTimeoutTask writeTimeoutHandler$WriteTimeoutTask5 = writeTimeoutHandler$WriteTimeoutTask.next;
            if (writeTimeoutHandler$WriteTimeoutTask4 == null) {
                writeTimeoutHandler$WriteTimeoutTask5.prev = null;
            } else {
                writeTimeoutHandler$WriteTimeoutTask4.next = writeTimeoutHandler$WriteTimeoutTask5;
                writeTimeoutHandler$WriteTimeoutTask.next.prev = writeTimeoutHandler$WriteTimeoutTask4;
            }
        }
        writeTimeoutHandler$WriteTimeoutTask.prev = null;
        writeTimeoutHandler$WriteTimeoutTask.next = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask, io.netty.util.concurrent.GenericFutureListener, java.lang.Runnable] */
    private void scheduleTimeout(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        ?? writeTimeoutHandler$WriteTimeoutTask = new WriteTimeoutHandler$WriteTimeoutTask(this, channelHandlerContext, channelPromise);
        ScheduledFuture<?> scheduledFutureSchedule = channelHandlerContext.executor().schedule((Runnable) writeTimeoutHandler$WriteTimeoutTask, this.timeoutNanos, TimeUnit.NANOSECONDS);
        writeTimeoutHandler$WriteTimeoutTask.scheduledFuture = scheduledFutureSchedule;
        if (scheduledFutureSchedule.isDone()) {
            return;
        }
        addWriteTimeoutTask(writeTimeoutHandler$WriteTimeoutTask);
        channelPromise.addListener((GenericFutureListener) writeTimeoutHandler$WriteTimeoutTask);
    }

    @Override // io.netty.channel.ChannelHandlerAdapter
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        WriteTimeoutHandler$WriteTimeoutTask writeTimeoutHandler$WriteTimeoutTask = this.lastTask;
        this.lastTask = null;
        while (writeTimeoutHandler$WriteTimeoutTask != null) {
            writeTimeoutHandler$WriteTimeoutTask.scheduledFuture.cancel(false);
            WriteTimeoutHandler$WriteTimeoutTask writeTimeoutHandler$WriteTimeoutTask2 = writeTimeoutHandler$WriteTimeoutTask.prev;
            writeTimeoutHandler$WriteTimeoutTask.prev = null;
            writeTimeoutHandler$WriteTimeoutTask.next = null;
            writeTimeoutHandler$WriteTimeoutTask = writeTimeoutHandler$WriteTimeoutTask2;
        }
    }

    @Override // io.netty.channel.ChannelOutboundHandlerAdapter
    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        if (this.timeoutNanos > 0) {
            channelPromise = channelPromise.unvoid();
            scheduleTimeout(channelHandlerContext, channelPromise);
        }
        channelHandlerContext.write(obj, channelPromise);
    }

    public void writeTimedOut(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.closed) {
            return;
        }
        channelHandlerContext.fireExceptionCaught(WriteTimeoutException.INSTANCE);
        channelHandlerContext.close();
        this.closed = true;
    }

    public WriteTimeoutHandler(int i) {
        this(i, TimeUnit.SECONDS);
    }
}
