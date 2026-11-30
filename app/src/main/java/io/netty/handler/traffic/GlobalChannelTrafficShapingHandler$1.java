package io.netty.handler.traffic;

import java.util.AbstractCollection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class GlobalChannelTrafficShapingHandler$1 extends AbstractCollection<TrafficCounter> {
    final /* synthetic */ GlobalChannelTrafficShapingHandler this$0;

    public GlobalChannelTrafficShapingHandler$1(GlobalChannelTrafficShapingHandler globalChannelTrafficShapingHandler) {
        this.this$0 = globalChannelTrafficShapingHandler;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<TrafficCounter> iterator() {
        return new GlobalChannelTrafficShapingHandler$1$1(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.this$0.channelQueues.size();
    }
}
