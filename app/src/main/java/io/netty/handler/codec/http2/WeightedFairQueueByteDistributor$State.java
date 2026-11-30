package io.netty.handler.codec.http2;

import io.netty.util.collection.IntCollections;
import io.netty.util.collection.IntObjectHashMap;
import io.netty.util.collection.IntObjectMap;
import io.netty.util.collection.IntObjectMap$PrimitiveEntry;
import io.netty.util.internal.DefaultPriorityQueue;
import io.netty.util.internal.PriorityQueue;
import io.netty.util.internal.PriorityQueueNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class WeightedFairQueueByteDistributor$State implements PriorityQueueNode {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final byte STATE_IS_ACTIVE = 1;
    private static final byte STATE_IS_DISTRIBUTING = 2;
    private static final byte STATE_STREAM_ACTIVATED = 4;
    int activeCountForTree;
    IntObjectMap<WeightedFairQueueByteDistributor$State> children;
    int dependencyTreeDepth;
    private byte flags;
    WeightedFairQueueByteDistributor$State parent;
    long pseudoTime;
    private final PriorityQueue<WeightedFairQueueByteDistributor$State> pseudoTimeQueue;
    private int pseudoTimeQueueIndex;
    long pseudoTimeToWrite;
    private int stateOnlyQueueIndex;
    Http2Stream stream;
    final int streamId;
    int streamableBytes;
    final /* synthetic */ WeightedFairQueueByteDistributor this$0;
    long totalQueuedWeights;
    short weight;

    public WeightedFairQueueByteDistributor$State(WeightedFairQueueByteDistributor weightedFairQueueByteDistributor, int i, Http2Stream http2Stream, int i2) {
        this.this$0 = weightedFairQueueByteDistributor;
        this.children = IntCollections.emptyMap();
        this.pseudoTimeQueueIndex = -1;
        this.stateOnlyQueueIndex = -1;
        this.weight = (short) 16;
        this.stream = http2Stream;
        this.streamId = i;
        this.pseudoTimeQueue = new DefaultPriorityQueue(WeightedFairQueueByteDistributor$StatePseudoTimeComparator.INSTANCE, i2);
    }

    private long getTotalWeight() {
        Iterator<WeightedFairQueueByteDistributor$State> it = this.children.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            j += (long) it.next().weight;
        }
        return j;
    }

    private void initChildren() {
        this.children = new IntObjectHashMap(WeightedFairQueueByteDistributor.INITIAL_CHILDREN_MAP_SIZE);
    }

    private void initChildrenIfEmpty() {
        if (this.children == IntCollections.emptyMap()) {
            initChildren();
        }
    }

    private IntObjectMap<WeightedFairQueueByteDistributor$State> removeAllChildrenExcept(WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State) {
        WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$StateRemove = this.children.remove(weightedFairQueueByteDistributor$State.streamId);
        IntObjectMap<WeightedFairQueueByteDistributor$State> intObjectMap = this.children;
        initChildren();
        if (weightedFairQueueByteDistributor$StateRemove != null) {
            this.children.put(weightedFairQueueByteDistributor$StateRemove.streamId, weightedFairQueueByteDistributor$StateRemove);
        }
        return intObjectMap;
    }

    private void setActive() {
        this.flags = (byte) (this.flags | 1);
    }

    private void setParent(WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State) {
        WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State2;
        if (this.activeCountForTree != 0 && (weightedFairQueueByteDistributor$State2 = this.parent) != null) {
            weightedFairQueueByteDistributor$State2.removePseudoTimeQueue(this);
            this.parent.activeCountChangeForTree(-this.activeCountForTree);
        }
        this.parent = weightedFairQueueByteDistributor$State;
        this.dependencyTreeDepth = weightedFairQueueByteDistributor$State == null ? Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE : weightedFairQueueByteDistributor$State.dependencyTreeDepth + 1;
    }

    private void toString(StringBuilder sb) {
        sb.append("{streamId ");
        sb.append(this.streamId);
        sb.append(" streamableBytes ");
        sb.append(this.streamableBytes);
        sb.append(" activeCountForTree ");
        sb.append(this.activeCountForTree);
        sb.append(" pseudoTimeQueueIndex ");
        sb.append(this.pseudoTimeQueueIndex);
        sb.append(" pseudoTimeToWrite ");
        sb.append(this.pseudoTimeToWrite);
        sb.append(" pseudoTime ");
        sb.append(this.pseudoTime);
        sb.append(" flags ");
        sb.append((int) this.flags);
        sb.append(" pseudoTimeQueue.size() ");
        sb.append(this.pseudoTimeQueue.size());
        sb.append(" stateOnlyQueueIndex ");
        sb.append(this.stateOnlyQueueIndex);
        sb.append(" parent.streamId ");
        WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State = this.parent;
        sb.append(weightedFairQueueByteDistributor$State == null ? -1 : weightedFairQueueByteDistributor$State.streamId);
        sb.append("} [");
        if (!this.pseudoTimeQueue.isEmpty()) {
            Iterator<WeightedFairQueueByteDistributor$State> it = this.pseudoTimeQueue.iterator();
            while (it.hasNext()) {
                it.next().toString(sb);
                sb.append(", ");
            }
            sb.setLength(sb.length() - 2);
        }
        sb.append(']');
    }

    private void unsetActive() {
        this.flags = (byte) (this.flags & (-2));
    }

    public void activeCountChangeForTree(int i) {
        int i2 = this.activeCountForTree + i;
        this.activeCountForTree = i2;
        WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State = this.parent;
        if (weightedFairQueueByteDistributor$State != null) {
            if (i2 == 0) {
                weightedFairQueueByteDistributor$State.removePseudoTimeQueue(this);
            } else if (i2 == i && !isDistributing()) {
                this.parent.offerAndInitializePseudoTime(this);
            }
            this.parent.activeCountChangeForTree(i);
        }
    }

    public void close() {
        updateStreamableBytes(0, false);
        this.stream = null;
    }

    public boolean isActive() {
        return (this.flags & 1) != 0;
    }

    public boolean isDescendantOf(WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State) {
        for (WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State2 = this.parent; weightedFairQueueByteDistributor$State2 != null; weightedFairQueueByteDistributor$State2 = weightedFairQueueByteDistributor$State2.parent) {
            if (weightedFairQueueByteDistributor$State2 == weightedFairQueueByteDistributor$State) {
                return true;
            }
        }
        return false;
    }

    public boolean isDistributing() {
        return (this.flags & 2) != 0;
    }

    public void offerAndInitializePseudoTime(WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State) {
        weightedFairQueueByteDistributor$State.pseudoTimeToWrite = this.pseudoTime;
        offerPseudoTimeQueue(weightedFairQueueByteDistributor$State);
    }

    public void offerPseudoTimeQueue(WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State) {
        this.pseudoTimeQueue.offer(weightedFairQueueByteDistributor$State);
        this.totalQueuedWeights += (long) weightedFairQueueByteDistributor$State.weight;
    }

    public WeightedFairQueueByteDistributor$State peekPseudoTimeQueue() {
        return this.pseudoTimeQueue.peek();
    }

    public WeightedFairQueueByteDistributor$State pollPseudoTimeQueue() {
        WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$StatePoll = this.pseudoTimeQueue.poll();
        this.totalQueuedWeights -= (long) weightedFairQueueByteDistributor$StatePoll.weight;
        return weightedFairQueueByteDistributor$StatePoll;
    }

    @Override // io.netty.util.internal.PriorityQueueNode
    public int priorityQueueIndex(DefaultPriorityQueue<?> defaultPriorityQueue) {
        return defaultPriorityQueue == WeightedFairQueueByteDistributor.access$200(this.this$0) ? this.stateOnlyQueueIndex : this.pseudoTimeQueueIndex;
    }

    public void removeChild(WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State) {
        if (this.children.remove(weightedFairQueueByteDistributor$State.streamId) != null) {
            ArrayList arrayList = new ArrayList(weightedFairQueueByteDistributor$State.children.size() + 1);
            arrayList.add(new WeightedFairQueueByteDistributor$ParentChangedEvent(weightedFairQueueByteDistributor$State, weightedFairQueueByteDistributor$State.parent));
            weightedFairQueueByteDistributor$State.setParent(null);
            if (!weightedFairQueueByteDistributor$State.children.isEmpty()) {
                Iterator<IntObjectMap$PrimitiveEntry<WeightedFairQueueByteDistributor$State>> it = weightedFairQueueByteDistributor$State.children.entries().iterator();
                long totalWeight = weightedFairQueueByteDistributor$State.getTotalWeight();
                do {
                    WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$StateValue = it.next().value();
                    weightedFairQueueByteDistributor$StateValue.weight = (short) Math.max(1L, ((long) (weightedFairQueueByteDistributor$StateValue.weight * weightedFairQueueByteDistributor$State.weight)) / totalWeight);
                    takeChild(it, weightedFairQueueByteDistributor$StateValue, false, arrayList);
                } while (it.hasNext());
            }
            this.this$0.notifyParentChanged(arrayList);
        }
    }

    public void removePseudoTimeQueue(WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State) {
        if (this.pseudoTimeQueue.removeTyped(weightedFairQueueByteDistributor$State)) {
            this.totalQueuedWeights -= (long) weightedFairQueueByteDistributor$State.weight;
        }
    }

    public void setDistributing() {
        this.flags = (byte) (this.flags | 2);
    }

    public void setStreamReservedOrActivated() {
        this.flags = (byte) (this.flags | 4);
    }

    public void takeChild(Iterator<IntObjectMap$PrimitiveEntry<WeightedFairQueueByteDistributor$State>> it, WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State, boolean z, List<WeightedFairQueueByteDistributor$ParentChangedEvent> list) {
        WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State2 = weightedFairQueueByteDistributor$State.parent;
        if (weightedFairQueueByteDistributor$State2 != this) {
            list.add(new WeightedFairQueueByteDistributor$ParentChangedEvent(weightedFairQueueByteDistributor$State, weightedFairQueueByteDistributor$State2));
            weightedFairQueueByteDistributor$State.setParent(this);
            if (it != null) {
                it.remove();
            } else if (weightedFairQueueByteDistributor$State2 != null) {
                weightedFairQueueByteDistributor$State2.children.remove(weightedFairQueueByteDistributor$State.streamId);
            }
            initChildrenIfEmpty();
            this.children.put(weightedFairQueueByteDistributor$State.streamId, weightedFairQueueByteDistributor$State);
        }
        if (!z || this.children.isEmpty()) {
            return;
        }
        Iterator<IntObjectMap$PrimitiveEntry<WeightedFairQueueByteDistributor$State>> it2 = removeAllChildrenExcept(weightedFairQueueByteDistributor$State).entries().iterator();
        while (it2.hasNext()) {
            weightedFairQueueByteDistributor$State.takeChild(it2, it2.next().value(), false, list);
        }
    }

    public void unsetDistributing() {
        this.flags = (byte) (this.flags & (-3));
    }

    public void updatePseudoTime(WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State, int i, long j) {
        this.pseudoTimeToWrite = Math.min(this.pseudoTimeToWrite, weightedFairQueueByteDistributor$State.pseudoTime) + ((((long) i) * j) / ((long) this.weight));
    }

    public void updateStreamableBytes(int i, boolean z) {
        if (isActive() != z) {
            if (z) {
                activeCountChangeForTree(1);
                setActive();
            } else {
                activeCountChangeForTree(-1);
                unsetActive();
            }
        }
        this.streamableBytes = i;
    }

    public boolean wasStreamReservedOrActivated() {
        return (this.flags & 4) != 0;
    }

    public void write(int i, StreamByteDistributor$Writer streamByteDistributor$Writer) throws Http2Exception {
        try {
            streamByteDistributor$Writer.write(this.stream, i);
        } catch (Throwable th) {
            throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, th, "byte distribution write error", new Object[0]);
        }
    }

    @Override // io.netty.util.internal.PriorityQueueNode
    public void priorityQueueIndex(DefaultPriorityQueue<?> defaultPriorityQueue, int i) {
        if (defaultPriorityQueue == WeightedFairQueueByteDistributor.access$200(this.this$0)) {
            this.stateOnlyQueueIndex = i;
        } else {
            this.pseudoTimeQueueIndex = i;
        }
    }

    public WeightedFairQueueByteDistributor$State(WeightedFairQueueByteDistributor weightedFairQueueByteDistributor, Http2Stream http2Stream) {
        this(weightedFairQueueByteDistributor, http2Stream, 0);
    }

    public WeightedFairQueueByteDistributor$State(WeightedFairQueueByteDistributor weightedFairQueueByteDistributor, Http2Stream http2Stream, int i) {
        this(weightedFairQueueByteDistributor, http2Stream.id(), http2Stream, i);
    }

    public WeightedFairQueueByteDistributor$State(WeightedFairQueueByteDistributor weightedFairQueueByteDistributor, int i) {
        this(weightedFairQueueByteDistributor, i, null, 0);
    }

    public void takeChild(WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State, boolean z, List<WeightedFairQueueByteDistributor$ParentChangedEvent> list) {
        takeChild(null, weightedFairQueueByteDistributor$State, z, list);
    }

    public String toString() {
        int i = this.activeCountForTree;
        if (i <= 0) {
            i = 1;
        }
        StringBuilder sb = new StringBuilder(i * 256);
        toString(sb);
        return sb.toString();
    }
}
