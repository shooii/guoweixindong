package io.netty.handler.codec.http2;

import io.netty.util.internal.MathUtil;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class WeightedFairQueueByteDistributor$StatePseudoTimeComparator implements Comparator<WeightedFairQueueByteDistributor$State>, Serializable {
    static final WeightedFairQueueByteDistributor$StatePseudoTimeComparator INSTANCE = new WeightedFairQueueByteDistributor$StatePseudoTimeComparator();
    private static final long serialVersionUID = -1437548640227161828L;

    private WeightedFairQueueByteDistributor$StatePseudoTimeComparator() {
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State, WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State2) {
        return compare2(weightedFairQueueByteDistributor$State, weightedFairQueueByteDistributor$State2);
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State, WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State2) {
        return MathUtil.compare(weightedFairQueueByteDistributor$State.pseudoTimeToWrite, weightedFairQueueByteDistributor$State2.pseudoTimeToWrite);
    }
}
