package io.netty.handler.codec.http2;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WeightedFairQueueByteDistributor$1 extends Http2ConnectionAdapter {
    final /* synthetic */ WeightedFairQueueByteDistributor this$0;

    public WeightedFairQueueByteDistributor$1(WeightedFairQueueByteDistributor weightedFairQueueByteDistributor) {
        this.this$0 = weightedFairQueueByteDistributor;
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamActive(Http2Stream http2Stream) {
        WeightedFairQueueByteDistributor.access$400(this.this$0, http2Stream).setStreamReservedOrActivated();
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamAdded(Http2Stream http2Stream) {
        WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State = (WeightedFairQueueByteDistributor$State) WeightedFairQueueByteDistributor.access$000(this.this$0).remove(http2Stream.id());
        if (weightedFairQueueByteDistributor$State == null) {
            weightedFairQueueByteDistributor$State = new WeightedFairQueueByteDistributor$State(this.this$0, http2Stream);
            ArrayList arrayList = new ArrayList(1);
            WeightedFairQueueByteDistributor.access$100(this.this$0).takeChild(weightedFairQueueByteDistributor$State, false, arrayList);
            this.this$0.notifyParentChanged(arrayList);
        } else {
            WeightedFairQueueByteDistributor.access$200(this.this$0).removeTyped(weightedFairQueueByteDistributor$State);
            weightedFairQueueByteDistributor$State.stream = http2Stream;
        }
        int i = WeightedFairQueueByteDistributor$2.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[http2Stream.state().ordinal()];
        if (i == 1 || i == 2) {
            weightedFairQueueByteDistributor$State.setStreamReservedOrActivated();
        }
        http2Stream.setProperty(WeightedFairQueueByteDistributor.access$300(this.this$0), weightedFairQueueByteDistributor$State);
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamClosed(Http2Stream http2Stream) {
        WeightedFairQueueByteDistributor.access$400(this.this$0, http2Stream).close();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamRemoved(Http2Stream http2Stream) {
        WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$StateAccess$400 = WeightedFairQueueByteDistributor.access$400(this.this$0, http2Stream);
        weightedFairQueueByteDistributor$StateAccess$400.stream = null;
        if (WeightedFairQueueByteDistributor.access$500(this.this$0) == 0) {
            weightedFairQueueByteDistributor$StateAccess$400.parent.removeChild(weightedFairQueueByteDistributor$StateAccess$400);
            return;
        }
        if (WeightedFairQueueByteDistributor.access$200(this.this$0).size() == WeightedFairQueueByteDistributor.access$500(this.this$0)) {
            WeightedFairQueueByteDistributor$State weightedFairQueueByteDistributor$State = (WeightedFairQueueByteDistributor$State) WeightedFairQueueByteDistributor.access$200(this.this$0).peek();
            if (WeightedFairQueueByteDistributor$StateOnlyComparator.INSTANCE.compare2(weightedFairQueueByteDistributor$State, weightedFairQueueByteDistributor$StateAccess$400) >= 0) {
                weightedFairQueueByteDistributor$StateAccess$400.parent.removeChild(weightedFairQueueByteDistributor$StateAccess$400);
                return;
            } else {
                WeightedFairQueueByteDistributor.access$200(this.this$0).poll();
                weightedFairQueueByteDistributor$State.parent.removeChild(weightedFairQueueByteDistributor$State);
                WeightedFairQueueByteDistributor.access$000(this.this$0).remove(weightedFairQueueByteDistributor$State.streamId);
            }
        }
        WeightedFairQueueByteDistributor.access$200(this.this$0).add(weightedFairQueueByteDistributor$StateAccess$400);
        WeightedFairQueueByteDistributor.access$000(this.this$0).put(weightedFairQueueByteDistributor$StateAccess$400.streamId, weightedFairQueueByteDistributor$StateAccess$400);
    }
}
