package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class WeightedFairQueueByteDistributor$ParentChangedEvent {
    final WeightedFairQueueByteDistributor$State oldParent;
    final WeightedFairQueueByteDistributor$State state;

    public WeightedFairQueueByteDistributor$ParentChangedEvent(WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State, WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State2) {
        this.state = weightedFairQueueByteDistributor$State;
        this.oldParent = weightedFairQueueByteDistributor$State2;
    }
}
