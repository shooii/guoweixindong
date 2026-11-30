package io.netty.handler.codec.http2;

import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHttp2RemoteFlowController$FlowState implements StreamByteDistributor$StreamState {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private boolean cancelled;
    private boolean markedWritable;
    private long pendingBytes;
    private final Deque<Http2RemoteFlowController$FlowControlled> pendingWriteQueue = new ArrayDeque(2);
    private final Http2Stream stream;
    final /* synthetic */ DefaultHttp2RemoteFlowController this$0;
    private int window;
    private boolean writing;

    public DefaultHttp2RemoteFlowController$FlowState(DefaultHttp2RemoteFlowController defaultHttp2RemoteFlowController, Http2Stream http2Stream) {
        this.this$0 = defaultHttp2RemoteFlowController;
        this.stream = http2Stream;
    }

    public static /* synthetic */ Http2Stream access$1300(DefaultHttp2RemoteFlowController$FlowState defaultHttp2RemoteFlowController$FlowState) {
        return defaultHttp2RemoteFlowController$FlowState.stream;
    }

    private void decrementFlowControlWindow(int i) {
        int i2 = -i;
        try {
            DefaultHttp2RemoteFlowController.access$800(this.this$0).incrementStreamWindow(i2);
            incrementStreamWindow(i2);
        } catch (Http2Exception e) {
            throw new IllegalStateException("Invalid window state when writing frame: " + e.getMessage(), e);
        }
    }

    private void decrementPendingBytes(int i, boolean z) {
        incrementPendingBytes(-i, z);
    }

    private void enqueueFrameWithoutMerge(Http2RemoteFlowController$FlowControlled http2RemoteFlowController$FlowControlled) {
        this.pendingWriteQueue.offer(http2RemoteFlowController$FlowControlled);
        incrementPendingBytes(http2RemoteFlowController$FlowControlled.size(), true);
    }

    private void incrementPendingBytes(int i, boolean z) {
        this.pendingBytes += (long) i;
        DefaultHttp2RemoteFlowController.access$300(this.this$0).incrementPendingBytes(i);
        if (z) {
            DefaultHttp2RemoteFlowController.access$600(this.this$0).updateStreamableBytes(this);
        }
    }

    private Http2RemoteFlowController$FlowControlled peek() {
        return this.pendingWriteQueue.peek();
    }

    private int writableWindow() {
        return Math.min(this.window, DefaultHttp2RemoteFlowController.access$700(this.this$0));
    }

    private void writeError(Http2RemoteFlowController$FlowControlled http2RemoteFlowController$FlowControlled, Http2Exception http2Exception) {
        decrementPendingBytes(http2RemoteFlowController$FlowControlled.size(), true);
        http2RemoteFlowController$FlowControlled.error(DefaultHttp2RemoteFlowController.access$500(this.this$0), http2Exception);
    }

    public void cancel(Http2Error http2Error, Throwable th) {
        this.cancelled = true;
        if (this.writing) {
            return;
        }
        Http2RemoteFlowController$FlowControlled http2RemoteFlowController$FlowControlledPoll = this.pendingWriteQueue.poll();
        if (http2RemoteFlowController$FlowControlledPoll != null) {
            Http2Exception http2ExceptionStreamError = Http2Exception.streamError(this.stream.id(), http2Error, th, "Stream closed before write could take place", new Object[0]);
            do {
                writeError(http2RemoteFlowController$FlowControlledPoll, http2ExceptionStreamError);
                http2RemoteFlowController$FlowControlledPoll = this.pendingWriteQueue.poll();
            } while (http2RemoteFlowController$FlowControlledPoll != null);
        }
        DefaultHttp2RemoteFlowController.access$600(this.this$0).updateStreamableBytes(this);
        DefaultHttp2RemoteFlowController.access$300(this.this$0).stateCancelled(this);
    }

    public void enqueueFrame(Http2RemoteFlowController$FlowControlled http2RemoteFlowController$FlowControlled) {
        Http2RemoteFlowController$FlowControlled http2RemoteFlowController$FlowControlledPeekLast = this.pendingWriteQueue.peekLast();
        if (http2RemoteFlowController$FlowControlledPeekLast == null) {
            enqueueFrameWithoutMerge(http2RemoteFlowController$FlowControlled);
            return;
        }
        int size = http2RemoteFlowController$FlowControlledPeekLast.size();
        if (http2RemoteFlowController$FlowControlledPeekLast.merge(DefaultHttp2RemoteFlowController.access$500(this.this$0), http2RemoteFlowController$FlowControlled)) {
            incrementPendingBytes(http2RemoteFlowController$FlowControlledPeekLast.size() - size, true);
        } else {
            enqueueFrameWithoutMerge(http2RemoteFlowController$FlowControlled);
        }
    }

    @Override // io.netty.handler.codec.http2.StreamByteDistributor$StreamState
    public boolean hasFrame() {
        return !this.pendingWriteQueue.isEmpty();
    }

    public int incrementStreamWindow(int i) throws Http2Exception {
        if (i > 0 && Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE - i < this.window) {
            throw Http2Exception.streamError(this.stream.id(), Http2Error.FLOW_CONTROL_ERROR, "Window size overflow for stream: %d", Integer.valueOf(this.stream.id()));
        }
        this.window += i;
        DefaultHttp2RemoteFlowController.access$600(this.this$0).updateStreamableBytes(this);
        return this.window;
    }

    public boolean isWritable() {
        return ((long) windowSize()) > pendingBytes() && !this.cancelled;
    }

    public boolean markedWritability() {
        return this.markedWritable;
    }

    @Override // io.netty.handler.codec.http2.StreamByteDistributor$StreamState
    public long pendingBytes() {
        return this.pendingBytes;
    }

    @Override // io.netty.handler.codec.http2.StreamByteDistributor$StreamState
    public Http2Stream stream() {
        return this.stream;
    }

    @Override // io.netty.handler.codec.http2.StreamByteDistributor$StreamState
    public int windowSize() {
        return this.window;
    }

    public int writeAllocatedBytes(int i) {
        int size;
        Http2RemoteFlowController$FlowControlled http2RemoteFlowController$FlowControlledPeek;
        int iMin;
        try {
            this.writing = true;
            size = i;
            boolean z = false;
            while (!this.cancelled && (http2RemoteFlowController$FlowControlledPeek = peek()) != null && ((iMin = Math.min(size, writableWindow())) > 0 || http2RemoteFlowController$FlowControlledPeek.size() <= 0)) {
                try {
                    int size2 = http2RemoteFlowController$FlowControlledPeek.size();
                    try {
                        http2RemoteFlowController$FlowControlledPeek.write(DefaultHttp2RemoteFlowController.access$500(this.this$0), Math.max(0, iMin));
                        if (http2RemoteFlowController$FlowControlledPeek.size() == 0) {
                            this.pendingWriteQueue.remove();
                            http2RemoteFlowController$FlowControlledPeek.writeComplete();
                        }
                        size -= size2 - http2RemoteFlowController$FlowControlledPeek.size();
                        z = true;
                    } catch (Throwable th) {
                        size -= size2 - http2RemoteFlowController$FlowControlledPeek.size();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        this.cancelled = true;
                        this.writing = false;
                        int i2 = i - size;
                        decrementPendingBytes(i2, false);
                        decrementFlowControlWindow(i2);
                        if (this.cancelled) {
                            cancel(Http2Error.INTERNAL_ERROR, th);
                        }
                        return i2;
                    } catch (Throwable th3) {
                        this.writing = false;
                        int i3 = i - size;
                        decrementPendingBytes(i3, false);
                        decrementFlowControlWindow(i3);
                        if (this.cancelled) {
                            cancel(Http2Error.INTERNAL_ERROR, null);
                        }
                        throw th3;
                    }
                }
            }
            if (z) {
                this.writing = false;
                int i4 = i - size;
                decrementPendingBytes(i4, false);
                decrementFlowControlWindow(i4);
                if (this.cancelled) {
                    cancel(Http2Error.INTERNAL_ERROR, null);
                }
                return i4;
            }
            this.writing = false;
            int i5 = i - size;
            decrementPendingBytes(i5, false);
            decrementFlowControlWindow(i5);
            if (this.cancelled) {
                cancel(Http2Error.INTERNAL_ERROR, null);
            }
            return -1;
        } catch (Throwable th4) {
            th = th4;
            size = i;
        }
    }

    public void markedWritability(boolean z) {
        this.markedWritable = z;
    }

    public void windowSize(int i) {
        this.window = i;
    }
}
