package io.netty.channel;

import io.netty.util.internal.ObjectUtil;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ChannelFlushPromiseNotifier {
    private final Queue<ChannelFlushPromiseNotifier$FlushCheckpoint> flushCheckpoints;
    private final boolean tryNotify;
    private long writeCounter;

    public ChannelFlushPromiseNotifier(boolean z) {
        this.flushCheckpoints = new ArrayDeque();
        this.tryNotify = z;
    }

    private void notifyPromises0(Throwable th) {
        if (this.flushCheckpoints.isEmpty()) {
            this.writeCounter = 0L;
            return;
        }
        long j = this.writeCounter;
        while (true) {
            ChannelFlushPromiseNotifier$FlushCheckpoint channelFlushPromiseNotifier$FlushCheckpointPeek = this.flushCheckpoints.peek();
            if (channelFlushPromiseNotifier$FlushCheckpointPeek == null) {
                this.writeCounter = 0L;
                break;
            }
            if (channelFlushPromiseNotifier$FlushCheckpointPeek.flushCheckpoint() > j) {
                if (j > 0 && this.flushCheckpoints.size() == 1) {
                    this.writeCounter = 0L;
                    channelFlushPromiseNotifier$FlushCheckpointPeek.flushCheckpoint(channelFlushPromiseNotifier$FlushCheckpointPeek.flushCheckpoint() - j);
                    break;
                } else {
                    break;
                    break;
                }
            }
            this.flushCheckpoints.remove();
            ChannelPromise channelPromisePromise = channelFlushPromiseNotifier$FlushCheckpointPeek.promise();
            boolean z = this.tryNotify;
            if (th == null) {
                if (z) {
                    channelPromisePromise.trySuccess();
                } else {
                    channelPromisePromise.setSuccess();
                }
            } else if (z) {
                channelPromisePromise.tryFailure(th);
            } else {
                channelPromisePromise.setFailure(th);
            }
        }
        long j2 = this.writeCounter;
        if (j2 >= 549755813888L) {
            this.writeCounter = 0L;
            for (ChannelFlushPromiseNotifier$FlushCheckpoint channelFlushPromiseNotifier$FlushCheckpoint : this.flushCheckpoints) {
                channelFlushPromiseNotifier$FlushCheckpoint.flushCheckpoint(channelFlushPromiseNotifier$FlushCheckpoint.flushCheckpoint() - j2);
            }
        }
    }

    public ChannelFlushPromiseNotifier add(ChannelPromise channelPromise, long j) {
        ObjectUtil.checkNotNull(channelPromise, "promise");
        ObjectUtil.checkPositiveOrZero(j, "pendingDataSize");
        long j2 = this.writeCounter + j;
        if (!(channelPromise instanceof ChannelFlushPromiseNotifier$FlushCheckpoint)) {
            this.flushCheckpoints.add(new ChannelFlushPromiseNotifier$DefaultFlushCheckpoint(j2, channelPromise));
            return this;
        }
        ChannelFlushPromiseNotifier$FlushCheckpoint channelFlushPromiseNotifier$FlushCheckpoint = (ChannelFlushPromiseNotifier$FlushCheckpoint) channelPromise;
        channelFlushPromiseNotifier$FlushCheckpoint.flushCheckpoint(j2);
        this.flushCheckpoints.add(channelFlushPromiseNotifier$FlushCheckpoint);
        return this;
    }

    public ChannelFlushPromiseNotifier increaseWriteCounter(long j) {
        ObjectUtil.checkPositiveOrZero(j, "delta");
        this.writeCounter += j;
        return this;
    }

    @Deprecated
    public ChannelFlushPromiseNotifier notifyFlushFutures() {
        return notifyPromises();
    }

    public ChannelFlushPromiseNotifier notifyPromises(Throwable th) {
        notifyPromises();
        while (true) {
            ChannelFlushPromiseNotifier$FlushCheckpoint channelFlushPromiseNotifier$FlushCheckpointPoll = this.flushCheckpoints.poll();
            if (channelFlushPromiseNotifier$FlushCheckpointPoll == null) {
                return this;
            }
            if (this.tryNotify) {
                channelFlushPromiseNotifier$FlushCheckpointPoll.promise().tryFailure(th);
            } else {
                channelFlushPromiseNotifier$FlushCheckpointPoll.promise().setFailure(th);
            }
        }
    }

    public long writeCounter() {
        return this.writeCounter;
    }

    @Deprecated
    public ChannelFlushPromiseNotifier notifyFlushFutures(Throwable th) {
        return notifyPromises(th);
    }

    @Deprecated
    public ChannelFlushPromiseNotifier notifyFlushFutures(Throwable th, Throwable th2) {
        return notifyPromises(th, th2);
    }

    public ChannelFlushPromiseNotifier() {
        this(false);
    }

    public ChannelFlushPromiseNotifier notifyPromises() {
        notifyPromises0(null);
        return this;
    }

    public ChannelFlushPromiseNotifier notifyPromises(Throwable th, Throwable th2) {
        notifyPromises0(th);
        while (true) {
            ChannelFlushPromiseNotifier$FlushCheckpoint channelFlushPromiseNotifier$FlushCheckpointPoll = this.flushCheckpoints.poll();
            if (channelFlushPromiseNotifier$FlushCheckpointPoll == null) {
                return this;
            }
            if (this.tryNotify) {
                channelFlushPromiseNotifier$FlushCheckpointPoll.promise().tryFailure(th2);
            } else {
                channelFlushPromiseNotifier$FlushCheckpointPoll.promise().setFailure(th2);
            }
        }
    }

    @Deprecated
    public ChannelFlushPromiseNotifier add(ChannelPromise channelPromise, int i) {
        return add(channelPromise, i);
    }
}
