package io.netty.util;

import io.netty.util.concurrent.FastThreadLocalThread;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue;
import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Recycler$LocalPool<T> implements MessagePassingQueue$Consumer<Recycler$DefaultHandle<T>> {
    private final ArrayDeque<Recycler$DefaultHandle<T>> batch;
    private final int chunkSize;
    private volatile Thread owner;
    private volatile MessagePassingQueue<Recycler$DefaultHandle<T>> pooledHandles;
    private int ratioCounter;
    private final int ratioInterval;

    public Recycler$LocalPool(int i, int i2, int i3) {
        this.ratioInterval = i2;
        this.chunkSize = i3;
        this.batch = new ArrayDeque<>(i3);
        Thread threadCurrentThread = Thread.currentThread();
        if (Recycler.access$600() && !(threadCurrentThread instanceof FastThreadLocalThread)) {
            threadCurrentThread = null;
        }
        this.owner = threadCurrentThread;
        if (Recycler.access$700()) {
            this.pooledHandles = new Recycler$BlockingMessageQueue(i);
        } else {
            this.pooledHandles = (MessagePassingQueue) PlatformDependent.newMpscQueue(i3, i);
        }
        this.ratioCounter = i2;
    }

    public static /* synthetic */ MessagePassingQueue access$300(Recycler$LocalPool recycler$LocalPool) {
        return recycler$LocalPool.pooledHandles;
    }

    public static /* synthetic */ MessagePassingQueue access$302(Recycler$LocalPool recycler$LocalPool, MessagePassingQueue messagePassingQueue) {
        recycler$LocalPool.pooledHandles = messagePassingQueue;
        return messagePassingQueue;
    }

    public static /* synthetic */ Thread access$402(Recycler$LocalPool recycler$LocalPool, Thread thread) {
        recycler$LocalPool.owner = thread;
        return thread;
    }

    public static /* synthetic */ ArrayDeque access$500(Recycler$LocalPool recycler$LocalPool) {
        return recycler$LocalPool.batch;
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer
    public /* bridge */ /* synthetic */ void accept(Object obj) {
        accept((Recycler$DefaultHandle) obj);
    }

    public Recycler$DefaultHandle<T> claim() {
        MessagePassingQueue<Recycler$DefaultHandle<T>> messagePassingQueue = this.pooledHandles;
        if (messagePassingQueue == null) {
            return null;
        }
        if (this.batch.isEmpty()) {
            messagePassingQueue.drain(this, this.chunkSize);
        }
        Recycler$DefaultHandle<T> recycler$DefaultHandlePollFirst = this.batch.pollFirst();
        if (recycler$DefaultHandlePollFirst != null) {
            recycler$DefaultHandlePollFirst.toClaimed();
        }
        return recycler$DefaultHandlePollFirst;
    }

    public Recycler$DefaultHandle<T> newHandle() {
        int i = this.ratioCounter + 1;
        this.ratioCounter = i;
        if (i < this.ratioInterval) {
            return null;
        }
        this.ratioCounter = 0;
        return new Recycler$DefaultHandle<>(this);
    }

    public void release(Recycler$DefaultHandle<T> recycler$DefaultHandle) {
        recycler$DefaultHandle.toAvailable();
        Thread thread = this.owner;
        if (thread != null && Thread.currentThread() == thread && this.batch.size() < this.chunkSize) {
            accept((Recycler$DefaultHandle) recycler$DefaultHandle);
            return;
        }
        if (thread != null && thread.getState() == Thread$State.TERMINATED) {
            this.owner = null;
            this.pooledHandles = null;
        } else {
            MessagePassingQueue<Recycler$DefaultHandle<T>> messagePassingQueue = this.pooledHandles;
            if (messagePassingQueue != null) {
                messagePassingQueue.relaxedOffer(recycler$DefaultHandle);
            }
        }
    }

    public void accept(Recycler$DefaultHandle<T> recycler$DefaultHandle) {
        this.batch.addLast(recycler$DefaultHandle);
    }
}
