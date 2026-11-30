package io.netty.handler.codec.http2;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class WeightedFairQueueByteDistributor$StateOnlyComparator implements Comparator<WeightedFairQueueByteDistributor$State>, Serializable {
    static final WeightedFairQueueByteDistributor$StateOnlyComparator INSTANCE = new WeightedFairQueueByteDistributor$StateOnlyComparator();
    private static final long serialVersionUID = -4806936913002105966L;

    private WeightedFairQueueByteDistributor$StateOnlyComparator() {
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State, WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State2) {
        boolean zWasStreamReservedOrActivated = weightedFairQueueByteDistributor$State.wasStreamReservedOrActivated();
        if (zWasStreamReservedOrActivated != weightedFairQueueByteDistributor$State2.wasStreamReservedOrActivated()) {
            return zWasStreamReservedOrActivated ? -1 : 1;
        }
        int i = weightedFairQueueByteDistributor$State2.dependencyTreeDepth - weightedFairQueueByteDistributor$State.dependencyTreeDepth;
        return i != 0 ? i : weightedFairQueueByteDistributor$State.streamId - weightedFairQueueByteDistributor$State2.streamId;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State, WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State2) {
        return compare2(weightedFairQueueByteDistributor$State, weightedFairQueueByteDistributor$State2);
    }
}
