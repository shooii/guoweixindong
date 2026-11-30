package io.netty.channel;

import io.netty.util.internal.ObjectPool;
import io.netty.util.internal.ObjectPool$Handle;
import io.netty.util.internal.SystemPropertyUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AbstractChannelHandlerContext$WriteTask implements Runnable {
    private AbstractChannelHandlerContext ctx;
    private final ObjectPool$Handle<AbstractChannelHandlerContext$WriteTask> handle;
    private Object msg;
    private ChannelPromise promise;
    private int size;
    private static final ObjectPool<AbstractChannelHandlerContext$WriteTask> RECYCLER = ObjectPool.newPool(new AbstractChannelHandlerContext$WriteTask$1());
    private static final boolean ESTIMATE_TASK_SIZE_ON_SUBMIT = SystemPropertyUtil.getBoolean("io.netty.transport.estimateSizeOnSubmit", true);
    private static final int WRITE_TASK_OVERHEAD = SystemPropertyUtil.getInt("io.netty.transport.writeTaskSizeOverhead", 32);

    /* JADX WARN: Multi-variable type inference failed */
    private AbstractChannelHandlerContext$WriteTask(ObjectPool$Handle<? extends AbstractChannelHandlerContext$WriteTask> objectPool$Handle) {
        this.handle = objectPool$Handle;
    }

    private void decrementPendingOutboundBytes() {
        if (ESTIMATE_TASK_SIZE_ON_SUBMIT) {
            AbstractChannelHandlerContext.access$1700(this.ctx).decrementPendingOutboundBytes(this.size & Integer.MAX_VALUE);
        }
    }

    public static void init(AbstractChannelHandlerContext$WriteTask abstractChannelHandlerContext$WriteTask, AbstractChannelHandlerContext abstractChannelHandlerContext, Object obj, ChannelPromise channelPromise, boolean z) {
        abstractChannelHandlerContext$WriteTask.ctx = abstractChannelHandlerContext;
        abstractChannelHandlerContext$WriteTask.msg = obj;
        abstractChannelHandlerContext$WriteTask.promise = channelPromise;
        if (ESTIMATE_TASK_SIZE_ON_SUBMIT) {
            abstractChannelHandlerContext$WriteTask.size = AbstractChannelHandlerContext.access$1700(abstractChannelHandlerContext).estimatorHandle().size(obj) + WRITE_TASK_OVERHEAD;
            AbstractChannelHandlerContext.access$1700(abstractChannelHandlerContext).incrementPendingOutboundBytes(abstractChannelHandlerContext$WriteTask.size);
        } else {
            abstractChannelHandlerContext$WriteTask.size = 0;
        }
        if (z) {
            abstractChannelHandlerContext$WriteTask.size |= Integer.MIN_VALUE;
        }
    }

    public static AbstractChannelHandlerContext$WriteTask newInstance(AbstractChannelHandlerContext abstractChannelHandlerContext, Object obj, ChannelPromise channelPromise, boolean z) {
        AbstractChannelHandlerContext$WriteTask abstractChannelHandlerContext$WriteTask = (AbstractChannelHandlerContext$WriteTask) RECYCLER.get();
        init(abstractChannelHandlerContext$WriteTask, abstractChannelHandlerContext, obj, channelPromise, z);
        return abstractChannelHandlerContext$WriteTask;
    }

    private void recycle() {
        this.ctx = null;
        this.msg = null;
        this.promise = null;
        this.handle.recycle(this);
    }

    public void cancel() {
        try {
            decrementPendingOutboundBytes();
        } finally {
            recycle();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            decrementPendingOutboundBytes();
            int i = this.size;
            AbstractChannelHandlerContext abstractChannelHandlerContext = this.ctx;
            if (i >= 0) {
                abstractChannelHandlerContext.invokeWrite(this.msg, this.promise);
            } else {
                abstractChannelHandlerContext.invokeWriteAndFlush(this.msg, this.promise);
            }
        } finally {
            recycle();
        }
    }

    public /* synthetic */ AbstractChannelHandlerContext$WriteTask(ObjectPool$Handle objectPool$Handle, AbstractChannelHandlerContext$1 abstractChannelHandlerContext$1) {
        this(objectPool$Handle);
    }
}
