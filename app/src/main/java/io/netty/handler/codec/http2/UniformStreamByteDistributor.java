package io.netty.handler.codec.http2;

import io.netty.util.internal.ObjectUtil;
import java.util.ArrayDeque;
import java.util.Deque;
import okio.Segment;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class UniformStreamByteDistributor implements StreamByteDistributor {
    private final Http2Connection$PropertyKey stateKey;
    private long totalStreamableBytes;
    private final Deque<UniformStreamByteDistributor$State> queue = new ArrayDeque(4);
    private int minAllocationChunk = Segment.SHARE_MINIMUM;

    public UniformStreamByteDistributor(Http2Connection http2Connection) {
        Http2Connection$PropertyKey http2Connection$PropertyKeyNewKey = http2Connection.newKey();
        this.stateKey = http2Connection$PropertyKeyNewKey;
        Http2Stream http2StreamConnectionStream = http2Connection.connectionStream();
        http2StreamConnectionStream.setProperty(http2Connection$PropertyKeyNewKey, new UniformStreamByteDistributor$State(this, http2StreamConnectionStream));
        http2Connection.addListener(new UniformStreamByteDistributor$1(this));
    }

    public static /* synthetic */ Http2Connection$PropertyKey access$000(UniformStreamByteDistributor uniformStreamByteDistributor) {
        return uniformStreamByteDistributor.stateKey;
    }

    public static /* synthetic */ UniformStreamByteDistributor$State access$100(UniformStreamByteDistributor uniformStreamByteDistributor, Http2Stream http2Stream) {
        return uniformStreamByteDistributor.state(http2Stream);
    }

    public static /* synthetic */ long access$200(UniformStreamByteDistributor uniformStreamByteDistributor) {
        return uniformStreamByteDistributor.totalStreamableBytes;
    }

    public static /* synthetic */ long access$202(UniformStreamByteDistributor uniformStreamByteDistributor, long j) {
        uniformStreamByteDistributor.totalStreamableBytes = j;
        return j;
    }

    public static /* synthetic */ Deque access$300(UniformStreamByteDistributor uniformStreamByteDistributor) {
        return uniformStreamByteDistributor.queue;
    }

    private UniformStreamByteDistributor$State state(Http2Stream http2Stream) {
        return (UniformStreamByteDistributor$State) ((Http2Stream) ObjectUtil.checkNotNull(http2Stream, "stream")).getProperty(this.stateKey);
    }

    @Override // io.netty.handler.codec.http2.StreamByteDistributor
    public boolean distribute(int i, StreamByteDistributor$Writer streamByteDistributor$Writer) throws Http2Exception {
        int size = this.queue.size();
        if (size == 0) {
            return this.totalStreamableBytes > 0;
        }
        int iMax = Math.max(this.minAllocationChunk, i / size);
        UniformStreamByteDistributor$State uniformStreamByteDistributor$StatePollFirst = this.queue.pollFirst();
        do {
            uniformStreamByteDistributor$StatePollFirst.enqueued = false;
            if (!uniformStreamByteDistributor$StatePollFirst.windowNegative) {
                if (i == 0 && uniformStreamByteDistributor$StatePollFirst.streamableBytes > 0) {
                    this.queue.addFirst(uniformStreamByteDistributor$StatePollFirst);
                    uniformStreamByteDistributor$StatePollFirst.enqueued = true;
                    break;
                }
                int iMin = Math.min(iMax, Math.min(i, uniformStreamByteDistributor$StatePollFirst.streamableBytes));
                i -= iMin;
                uniformStreamByteDistributor$StatePollFirst.write(iMin, streamByteDistributor$Writer);
                uniformStreamByteDistributor$StatePollFirst = this.queue.pollFirst();
            } else {
                uniformStreamByteDistributor$StatePollFirst = this.queue.pollFirst();
            }
        } while (uniformStreamByteDistributor$StatePollFirst != null);
        return this.totalStreamableBytes > 0;
    }

    public void minAllocationChunk(int i) {
        ObjectUtil.checkPositive(i, "minAllocationChunk");
        this.minAllocationChunk = i;
    }

    @Override // io.netty.handler.codec.http2.StreamByteDistributor
    public void updateStreamableBytes(StreamByteDistributor$StreamState streamByteDistributor$StreamState) {
        state(streamByteDistributor$StreamState.stream()).updateStreamableBytes(Http2CodecUtil.streamableBytes(streamByteDistributor$StreamState), streamByteDistributor$StreamState.hasFrame(), streamByteDistributor$StreamState.windowSize());
    }

    @Override // io.netty.handler.codec.http2.StreamByteDistributor
    public void updateDependencyTree(int i, int i2, short s, boolean z) {
    }
}
