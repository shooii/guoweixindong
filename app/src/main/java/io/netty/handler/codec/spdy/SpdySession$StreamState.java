package io.netty.handler.codec.spdy;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class SpdySession$StreamState {
    private boolean localSideClosed;
    private final Queue<SpdySession$PendingWrite> pendingWriteQueue = new ConcurrentLinkedQueue();
    private final byte priority;
    private final AtomicInteger receiveWindowSize;
    private int receiveWindowSizeLowerBound;
    private boolean receivedReply;
    private boolean remoteSideClosed;
    private final AtomicInteger sendWindowSize;

    public SpdySession$StreamState(byte b, boolean z, boolean z2, int i, int i2) {
        this.priority = b;
        this.remoteSideClosed = z;
        this.localSideClosed = z2;
        this.sendWindowSize = new AtomicInteger(i);
        this.receiveWindowSize = new AtomicInteger(i2);
    }

    public void clearPendingWrites(Throwable th) {
        while (true) {
            SpdySession$PendingWrite spdySession$PendingWritePoll = this.pendingWriteQueue.poll();
            if (spdySession$PendingWritePoll == null) {
                return;
            } else {
                spdySession$PendingWritePoll.fail(th);
            }
        }
    }

    public void closeLocalSide() {
        this.localSideClosed = true;
    }

    public void closeRemoteSide() {
        this.remoteSideClosed = true;
    }

    public SpdySession$PendingWrite getPendingWrite() {
        return this.pendingWriteQueue.peek();
    }

    public byte getPriority() {
        return this.priority;
    }

    public int getReceiveWindowSizeLowerBound() {
        return this.receiveWindowSizeLowerBound;
    }

    public int getSendWindowSize() {
        return this.sendWindowSize.get();
    }

    public boolean hasReceivedReply() {
        return this.receivedReply;
    }

    public boolean isLocalSideClosed() {
        return this.localSideClosed;
    }

    public boolean isRemoteSideClosed() {
        return this.remoteSideClosed;
    }

    public boolean putPendingWrite(SpdySession$PendingWrite spdySession$PendingWrite) {
        return this.pendingWriteQueue.offer(spdySession$PendingWrite);
    }

    public void receivedReply() {
        this.receivedReply = true;
    }

    public SpdySession$PendingWrite removePendingWrite() {
        return this.pendingWriteQueue.poll();
    }

    public void setReceiveWindowSizeLowerBound(int i) {
        this.receiveWindowSizeLowerBound = i;
    }

    public int updateReceiveWindowSize(int i) {
        return this.receiveWindowSize.addAndGet(i);
    }

    public int updateSendWindowSize(int i) {
        return this.sendWindowSize.addAndGet(i);
    }
}
