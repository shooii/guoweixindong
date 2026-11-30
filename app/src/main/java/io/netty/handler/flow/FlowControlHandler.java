package io.netty.handler.flow;

import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class FlowControlHandler extends ChannelDuplexHandler {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) FlowControlHandler.class);
    private ChannelConfig config;
    private FlowControlHandler$RecyclableArrayDeque queue;
    private final boolean releaseMessages;
    private boolean shouldConsume;

    public FlowControlHandler(boolean z) {
        this.releaseMessages = z;
    }

    private int dequeue(ChannelHandlerContext channelHandlerContext, int i) {
        Object objPoll;
        int i2 = 0;
        while (this.queue != null && ((i2 < i || this.config.isAutoRead()) && (objPoll = this.queue.poll()) != null)) {
            i2++;
            channelHandlerContext.fireChannelRead(objPoll);
        }
        FlowControlHandler$RecyclableArrayDeque flowControlHandler$RecyclableArrayDeque = this.queue;
        if (flowControlHandler$RecyclableArrayDeque != null && flowControlHandler$RecyclableArrayDeque.isEmpty()) {
            this.queue.recycle();
            this.queue = null;
            if (i2 > 0) {
                channelHandlerContext.fireChannelReadComplete();
            }
        }
        return i2;
    }

    private void destroy() {
        FlowControlHandler$RecyclableArrayDeque flowControlHandler$RecyclableArrayDeque = this.queue;
        if (flowControlHandler$RecyclableArrayDeque != null) {
            if (!flowControlHandler$RecyclableArrayDeque.isEmpty()) {
                logger.trace("Non-empty queue: {}", this.queue);
                if (this.releaseMessages) {
                    while (true) {
                        Object objPoll = this.queue.poll();
                        if (objPoll == null) {
                            break;
                        } else {
                            ReferenceCountUtil.safeRelease(objPoll);
                        }
                    }
                }
            }
            this.queue.recycle();
            this.queue = null;
        }
    }

    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        destroy();
        channelHandlerContext.fireChannelInactive();
    }

    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        FlowControlHandler$RecyclableArrayDeque flowControlHandler$RecyclableArrayDequeNewInstance = this.queue;
        if (flowControlHandler$RecyclableArrayDequeNewInstance == null) {
            flowControlHandler$RecyclableArrayDequeNewInstance = FlowControlHandler$RecyclableArrayDeque.newInstance();
            this.queue = flowControlHandler$RecyclableArrayDequeNewInstance;
        }
        flowControlHandler$RecyclableArrayDequeNewInstance.offer(obj);
        boolean z = this.shouldConsume;
        this.shouldConsume = false;
        dequeue(channelHandlerContext, z ? 1 : 0);
    }

    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (isQueueEmpty()) {
            channelHandlerContext.fireChannelReadComplete();
        }
    }

    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.config = channelHandlerContext.channel().config();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        super/*io.netty.channel.ChannelHandlerAdapter*/.handlerRemoved(channelHandlerContext);
        if (!isQueueEmpty()) {
            dequeue(channelHandlerContext, this.queue.size());
        }
        destroy();
    }

    public boolean isQueueEmpty() {
        FlowControlHandler$RecyclableArrayDeque flowControlHandler$RecyclableArrayDeque = this.queue;
        return flowControlHandler$RecyclableArrayDeque == null || flowControlHandler$RecyclableArrayDeque.isEmpty();
    }

    public void read(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (dequeue(channelHandlerContext, 1) == 0) {
            this.shouldConsume = true;
            channelHandlerContext.read();
        } else if (this.config.isAutoRead()) {
            channelHandlerContext.read();
        }
    }

    public FlowControlHandler() {
        this(true);
    }
}
