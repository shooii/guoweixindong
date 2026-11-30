package io.netty.handler.codec.http2;

import io.netty.util.collection.IntCollections;
import io.netty.util.collection.IntObjectHashMap;
import io.netty.util.collection.IntObjectMap;
import io.netty.util.internal.DefaultPriorityQueue;
import io.netty.util.internal.EmptyPriorityQueue;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PriorityQueue;
import io.netty.util.internal.SystemPropertyUtil;
import java.util.ArrayList;
import java.util.List;
import okio.Segment;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class WeightedFairQueueByteDistributor implements StreamByteDistributor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int DEFAULT_MAX_STATE_ONLY_SIZE = 5;
    static final int INITIAL_CHILDREN_MAP_SIZE = Math.max(1, SystemPropertyUtil.getInt("io.netty.http2.childrenMapSize", 2));
    private int allocationQuantum;
    private final Http2Connection connection;
    private final WeightedFairQueueByteDistributor$State connectionState;
    private final int maxStateOnlySize;
    private final Http2Connection$PropertyKey stateKey;
    private final IntObjectMap<WeightedFairQueueByteDistributor$State> stateOnlyMap;
    private final PriorityQueue<WeightedFairQueueByteDistributor$State> stateOnlyRemovalQueue;

    public WeightedFairQueueByteDistributor(Http2Connection http2Connection, int i) {
        this.allocationQuantum = Segment.SHARE_MINIMUM;
        ObjectUtil.checkPositiveOrZero(i, "maxStateOnlySize");
        if (i == 0) {
            this.stateOnlyMap = IntCollections.emptyMap();
            this.stateOnlyRemovalQueue = EmptyPriorityQueue.instance();
        } else {
            this.stateOnlyMap = new IntObjectHashMap(i);
            this.stateOnlyRemovalQueue = new DefaultPriorityQueue(WeightedFairQueueByteDistributor$StateOnlyComparator.INSTANCE, i + 2);
        }
        this.maxStateOnlySize = i;
        this.connection = http2Connection;
        Http2Connection$PropertyKey http2Connection$PropertyKeyNewKey = http2Connection.newKey();
        this.stateKey = http2Connection$PropertyKeyNewKey;
        Http2Stream http2StreamConnectionStream = http2Connection.connectionStream();
        WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State = new WeightedFairQueueByteDistributor$State(this, http2StreamConnectionStream, 16);
        this.connectionState = weightedFairQueueByteDistributor$State;
        http2StreamConnectionStream.setProperty(http2Connection$PropertyKeyNewKey, weightedFairQueueByteDistributor$State);
        http2Connection.addListener(new WeightedFairQueueByteDistributor$1(this));
    }

    public static /* synthetic */ IntObjectMap access$000(WeightedFairQueueByteDistributor weightedFairQueueByteDistributor) {
        return weightedFairQueueByteDistributor.stateOnlyMap;
    }

    public static /* synthetic */ WeightedFairQueueByteDistributor$State access$100(WeightedFairQueueByteDistributor weightedFairQueueByteDistributor) {
        return weightedFairQueueByteDistributor.connectionState;
    }

    public static /* synthetic */ PriorityQueue access$200(WeightedFairQueueByteDistributor weightedFairQueueByteDistributor) {
        return weightedFairQueueByteDistributor.stateOnlyRemovalQueue;
    }

    public static /* synthetic */ Http2Connection$PropertyKey access$300(WeightedFairQueueByteDistributor weightedFairQueueByteDistributor) {
        return weightedFairQueueByteDistributor.stateKey;
    }

    public static /* synthetic */ WeightedFairQueueByteDistributor$State access$400(WeightedFairQueueByteDistributor weightedFairQueueByteDistributor, Http2Stream http2Stream) {
        return weightedFairQueueByteDistributor.state(http2Stream);
    }

    public static /* synthetic */ int access$500(WeightedFairQueueByteDistributor weightedFairQueueByteDistributor) {
        return weightedFairQueueByteDistributor.maxStateOnlySize;
    }

    private int distributeToChildren(int i, StreamByteDistributor$Writer streamByteDistributor$Writer, WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State) throws Http2Exception {
        long j = weightedFairQueueByteDistributor$State.totalQueuedWeights;
        WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$StatePollPseudoTimeQueue = weightedFairQueueByteDistributor$State.pollPseudoTimeQueue();
        WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$StatePeekPseudoTimeQueue = weightedFairQueueByteDistributor$State.peekPseudoTimeQueue();
        weightedFairQueueByteDistributor$StatePollPseudoTimeQueue.setDistributing();
        if (weightedFairQueueByteDistributor$StatePeekPseudoTimeQueue != null) {
            try {
                i = Math.min(i, (int) Math.min((((weightedFairQueueByteDistributor$StatePeekPseudoTimeQueue.pseudoTimeToWrite - weightedFairQueueByteDistributor$StatePollPseudoTimeQueue.pseudoTimeToWrite) * ((long) weightedFairQueueByteDistributor$StatePollPseudoTimeQueue.weight)) / j) + ((long) this.allocationQuantum), 2147483647L));
            } finally {
                weightedFairQueueByteDistributor$StatePollPseudoTimeQueue.unsetDistributing();
                if (weightedFairQueueByteDistributor$StatePollPseudoTimeQueue.activeCountForTree != 0) {
                    weightedFairQueueByteDistributor$State.offerPseudoTimeQueue(weightedFairQueueByteDistributor$StatePollPseudoTimeQueue);
                }
            }
        }
        int iDistribute = distribute(i, streamByteDistributor$Writer, weightedFairQueueByteDistributor$StatePollPseudoTimeQueue);
        weightedFairQueueByteDistributor$State.pseudoTime += (long) iDistribute;
        weightedFairQueueByteDistributor$StatePollPseudoTimeQueue.updatePseudoTime(weightedFairQueueByteDistributor$State, iDistribute, j);
        return iDistribute;
    }

    private WeightedFairQueueByteDistributor$State state(int i) {
        Http2Stream http2StreamStream = this.connection.stream(i);
        return http2StreamStream != null ? state(http2StreamStream) : this.stateOnlyMap.get(i);
    }

    public void allocationQuantum(int i) {
        ObjectUtil.checkPositive(i, "allocationQuantum");
        this.allocationQuantum = i;
    }

    @Override // io.netty.handler.codec.http2.StreamByteDistributor
    public boolean distribute(int i, StreamByteDistributor$Writer streamByteDistributor$Writer) throws Http2Exception {
        int i2;
        if (this.connectionState.activeCountForTree == 0) {
            return false;
        }
        while (true) {
            WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State = this.connectionState;
            int i3 = weightedFairQueueByteDistributor$State.activeCountForTree;
            i -= distributeToChildren(i, streamByteDistributor$Writer, weightedFairQueueByteDistributor$State);
            i2 = this.connectionState.activeCountForTree;
            if (i2 == 0 || (i <= 0 && i3 == i2)) {
                break;
            }
        }
        return i2 != 0;
    }

    public boolean isChild(int i, int i2, short s) {
        WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$StateState = state(i2);
        if (!weightedFairQueueByteDistributor$StateState.children.containsKey(i)) {
            return false;
        }
        WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$StateState2 = state(i);
        return weightedFairQueueByteDistributor$StateState2.parent == weightedFairQueueByteDistributor$StateState && weightedFairQueueByteDistributor$StateState2.weight == s;
    }

    public void notifyParentChanged(List<WeightedFairQueueByteDistributor$ParentChangedEvent> list) {
        for (int i = 0; i < list.size(); i++) {
            WeightedFairQueueByteDistributor$ParentChangedEvent weightedFairQueueByteDistributor$ParentChangedEvent = list.get(i);
            this.stateOnlyRemovalQueue.priorityChanged(weightedFairQueueByteDistributor$ParentChangedEvent.state);
            WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State = weightedFairQueueByteDistributor$ParentChangedEvent.state;
            WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State2 = weightedFairQueueByteDistributor$State.parent;
            if (weightedFairQueueByteDistributor$State2 != null && weightedFairQueueByteDistributor$State.activeCountForTree != 0) {
                weightedFairQueueByteDistributor$State2.offerAndInitializePseudoTime(weightedFairQueueByteDistributor$State);
                WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State3 = weightedFairQueueByteDistributor$ParentChangedEvent.state;
                weightedFairQueueByteDistributor$State3.parent.activeCountChangeForTree(weightedFairQueueByteDistributor$State3.activeCountForTree);
            }
        }
    }

    public int numChildren(int i) {
        WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$StateState = state(i);
        if (weightedFairQueueByteDistributor$StateState == null) {
            return 0;
        }
        return weightedFairQueueByteDistributor$StateState.children.size();
    }

    @Override // io.netty.handler.codec.http2.StreamByteDistributor
    public void updateDependencyTree(int i, int i2, short s, boolean z) {
        ArrayList arrayList;
        WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State;
        WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$StateState = state(i);
        if (weightedFairQueueByteDistributor$StateState == null) {
            if (this.maxStateOnlySize == 0) {
                return;
            }
            weightedFairQueueByteDistributor$StateState = new WeightedFairQueueByteDistributor$State(this, i);
            this.stateOnlyRemovalQueue.add(weightedFairQueueByteDistributor$StateState);
            this.stateOnlyMap.put(i, weightedFairQueueByteDistributor$StateState);
        }
        WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$StateState2 = state(i2);
        if (weightedFairQueueByteDistributor$StateState2 == null) {
            if (this.maxStateOnlySize == 0) {
                return;
            }
            weightedFairQueueByteDistributor$StateState2 = new WeightedFairQueueByteDistributor$State(this, i2);
            this.stateOnlyRemovalQueue.add(weightedFairQueueByteDistributor$StateState2);
            this.stateOnlyMap.put(i2, weightedFairQueueByteDistributor$StateState2);
            ArrayList arrayList2 = new ArrayList(1);
            this.connectionState.takeChild(weightedFairQueueByteDistributor$StateState2, false, arrayList2);
            notifyParentChanged(arrayList2);
        }
        if (weightedFairQueueByteDistributor$StateState.activeCountForTree != 0 && (weightedFairQueueByteDistributor$State = weightedFairQueueByteDistributor$StateState.parent) != null) {
            weightedFairQueueByteDistributor$State.totalQueuedWeights += (long) (s - weightedFairQueueByteDistributor$StateState.weight);
        }
        weightedFairQueueByteDistributor$StateState.weight = s;
        if (weightedFairQueueByteDistributor$StateState2 != weightedFairQueueByteDistributor$StateState.parent || (z && weightedFairQueueByteDistributor$StateState2.children.size() != 1)) {
            if (weightedFairQueueByteDistributor$StateState2.isDescendantOf(weightedFairQueueByteDistributor$StateState)) {
                arrayList = new ArrayList((z ? weightedFairQueueByteDistributor$StateState2.children.size() : 0) + 2);
                weightedFairQueueByteDistributor$StateState.parent.takeChild(weightedFairQueueByteDistributor$StateState2, false, arrayList);
            } else {
                arrayList = new ArrayList((z ? weightedFairQueueByteDistributor$StateState2.children.size() : 0) + 1);
            }
            weightedFairQueueByteDistributor$StateState2.takeChild(weightedFairQueueByteDistributor$StateState, z, arrayList);
            notifyParentChanged(arrayList);
        }
        while (this.stateOnlyRemovalQueue.size() > this.maxStateOnlySize) {
            WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$StatePoll = this.stateOnlyRemovalQueue.poll();
            weightedFairQueueByteDistributor$StatePoll.parent.removeChild(weightedFairQueueByteDistributor$StatePoll);
            this.stateOnlyMap.remove(weightedFairQueueByteDistributor$StatePoll.streamId);
        }
    }

    @Override // io.netty.handler.codec.http2.StreamByteDistributor
    public void updateStreamableBytes(StreamByteDistributor$StreamState streamByteDistributor$StreamState) {
        state(streamByteDistributor$StreamState.stream()).updateStreamableBytes(Http2CodecUtil.streamableBytes(streamByteDistributor$StreamState), streamByteDistributor$StreamState.hasFrame() && streamByteDistributor$StreamState.windowSize() >= 0);
    }

    private WeightedFairQueueByteDistributor$State state(Http2Stream http2Stream) {
        return (WeightedFairQueueByteDistributor$State) http2Stream.getProperty(this.stateKey);
    }

    private int distribute(int i, StreamByteDistributor$Writer streamByteDistributor$Writer, WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State) throws Http2Exception {
        if (weightedFairQueueByteDistributor$State.isActive()) {
            int iMin = Math.min(i, weightedFairQueueByteDistributor$State.streamableBytes);
            weightedFairQueueByteDistributor$State.write(iMin, streamByteDistributor$Writer);
            if (iMin == 0 && i != 0) {
                weightedFairQueueByteDistributor$State.updateStreamableBytes(weightedFairQueueByteDistributor$State.streamableBytes, false);
            }
            return iMin;
        }
        return distributeToChildren(i, streamByteDistributor$Writer, weightedFairQueueByteDistributor$State);
    }

    public WeightedFairQueueByteDistributor(Http2Connection http2Connection) {
        this(http2Connection, 5);
    }
}
