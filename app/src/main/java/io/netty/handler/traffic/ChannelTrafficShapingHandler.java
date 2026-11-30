package io.netty.handler.traffic;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ChannelTrafficShapingHandler extends AbstractTrafficShapingHandler {
    private final ArrayDeque<ChannelTrafficShapingHandler$ToSend> messagesQueue;
    private long queueSize;

    public ChannelTrafficShapingHandler(long j, long j2, long j3, long j4) {
        super(j, j2, j3, j4);
        this.messagesQueue = new ArrayDeque<>();
    }

    public static /* synthetic */ void access$100(ChannelTrafficShapingHandler channelTrafficShapingHandler, ChannelHandlerContext channelHandlerContext, long j) {
        channelTrafficShapingHandler.sendAllValid(channelHandlerContext, j);
    }

    private void sendAllValid(ChannelHandlerContext channelHandlerContext, long j) {
        synchronized (this) {
            try {
                ChannelTrafficShapingHandler$ToSend channelTrafficShapingHandler$ToSendPollFirst = this.messagesQueue.pollFirst();
                while (channelTrafficShapingHandler$ToSendPollFirst != null) {
                    if (channelTrafficShapingHandler$ToSendPollFirst.relativeTimeAction > j) {
                        this.messagesQueue.addFirst(channelTrafficShapingHandler$ToSendPollFirst);
                        break;
                    }
                    long jCalculateSize = calculateSize(channelTrafficShapingHandler$ToSendPollFirst.toSend);
                    this.trafficCounter.bytesRealWriteFlowControl(jCalculateSize);
                    this.queueSize -= jCalculateSize;
                    channelHandlerContext.write(channelTrafficShapingHandler$ToSendPollFirst.toSend, channelTrafficShapingHandler$ToSendPollFirst.promise);
                    channelTrafficShapingHandler$ToSendPollFirst = this.messagesQueue.pollFirst();
                }
                if (this.messagesQueue.isEmpty()) {
                    releaseWriteSuspended(channelHandlerContext);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        channelHandlerContext.flush();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        TrafficCounter trafficCounter = new TrafficCounter(this, channelHandlerContext.executor(), "ChannelTC" + channelHandlerContext.channel().hashCode(), this.checkInterval);
        setTrafficCounter(trafficCounter);
        trafficCounter.start();
        super/*io.netty.channel.ChannelHandlerAdapter*/.handlerAdded(channelHandlerContext);
    }

    @Override // io.netty.handler.traffic.AbstractTrafficShapingHandler
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.trafficCounter.stop();
        synchronized (this) {
            try {
                boolean zIsActive = channelHandlerContext.channel().isActive();
                ArrayDeque<ChannelTrafficShapingHandler$ToSend> arrayDeque = this.messagesQueue;
                if (zIsActive) {
                    for (ChannelTrafficShapingHandler$ToSend channelTrafficShapingHandler$ToSend : arrayDeque) {
                        long jCalculateSize = calculateSize(channelTrafficShapingHandler$ToSend.toSend);
                        this.trafficCounter.bytesRealWriteFlowControl(jCalculateSize);
                        this.queueSize -= jCalculateSize;
                        channelHandlerContext.write(channelTrafficShapingHandler$ToSend.toSend, channelTrafficShapingHandler$ToSend.promise);
                    }
                } else {
                    Iterator<ChannelTrafficShapingHandler$ToSend> it = arrayDeque.iterator();
                    while (it.hasNext()) {
                        Object obj = it.next().toSend;
                        if (obj instanceof ByteBuf) {
                            ((ByteBuf) obj).release();
                        }
                    }
                }
                this.messagesQueue.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        releaseWriteSuspended(channelHandlerContext);
        releaseReadSuspended(channelHandlerContext);
        super.handlerRemoved(channelHandlerContext);
    }

    public long queueSize() {
        return this.queueSize;
    }

    @Override // io.netty.handler.traffic.AbstractTrafficShapingHandler
    public void submitWrite(ChannelHandlerContext channelHandlerContext, Object obj, long j, long j2, long j3, ChannelPromise channelPromise) {
        synchronized (this) {
            if (j2 == 0) {
                try {
                    if (this.messagesQueue.isEmpty()) {
                        this.trafficCounter.bytesRealWriteFlowControl(j);
                        channelHandlerContext.write(obj, channelPromise);
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ChannelTrafficShapingHandler$ToSend channelTrafficShapingHandler$ToSend = new ChannelTrafficShapingHandler$ToSend(j2 + j3, obj, channelPromise, null);
            this.messagesQueue.addLast(channelTrafficShapingHandler$ToSend);
            long j4 = this.queueSize + j;
            this.queueSize = j4;
            checkWriteSuspend(channelHandlerContext, j2, j4);
            channelHandlerContext.executor().schedule((Runnable) new ChannelTrafficShapingHandler$1(this, channelHandlerContext, channelTrafficShapingHandler$ToSend.relativeTimeAction), j2, TimeUnit.MILLISECONDS);
        }
    }

    public ChannelTrafficShapingHandler(long j, long j2, long j3) {
        super(j, j2, j3);
        this.messagesQueue = new ArrayDeque<>();
    }

    public ChannelTrafficShapingHandler(long j, long j2) {
        super(j, j2);
        this.messagesQueue = new ArrayDeque<>();
    }

    public ChannelTrafficShapingHandler(long j) {
        super(j);
        this.messagesQueue = new ArrayDeque<>();
    }
}
