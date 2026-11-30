package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class UniformStreamByteDistributor$State {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    boolean enqueued;
    final Http2Stream stream;
    int streamableBytes;
    final /* synthetic */ UniformStreamByteDistributor this$0;
    boolean windowNegative;
    boolean writing;

    public UniformStreamByteDistributor$State(UniformStreamByteDistributor uniformStreamByteDistributor, Http2Stream http2Stream) {
        this.this$0 = uniformStreamByteDistributor;
        this.stream = http2Stream;
    }

    public void addToQueue() {
        if (this.enqueued) {
            return;
        }
        this.enqueued = true;
        UniformStreamByteDistributor.access$300(this.this$0).addLast(this);
    }

    public void close() {
        removeFromQueue();
        updateStreamableBytes(0, false, 0);
    }

    public void removeFromQueue() {
        if (this.enqueued) {
            this.enqueued = false;
            UniformStreamByteDistributor.access$300(this.this$0).remove(this);
        }
    }

    public void updateStreamableBytes(int i, boolean z, int i2) {
        int i3 = i - this.streamableBytes;
        if (i3 != 0) {
            this.streamableBytes = i;
            UniformStreamByteDistributor uniformStreamByteDistributor = this.this$0;
            UniformStreamByteDistributor.access$202(uniformStreamByteDistributor, UniformStreamByteDistributor.access$200(uniformStreamByteDistributor) + ((long) i3));
        }
        this.windowNegative = i2 < 0;
        if (z) {
            if (i2 > 0 || (i2 == 0 && !this.writing)) {
                addToQueue();
            }
        }
    }

    public void write(int i, StreamByteDistributor$Writer streamByteDistributor$Writer) throws Http2Exception {
        this.writing = true;
        try {
            streamByteDistributor$Writer.write(this.stream, i);
            this.writing = false;
        } catch (Throwable th) {
            try {
                throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, th, "byte distribution write error", new Object[0]);
            } catch (Throwable th2) {
                this.writing = false;
                throw th2;
            }
        }
    }
}
