package io.netty.handler.traffic;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class GlobalChannelTrafficShapingHandler$1$1 implements Iterator<TrafficCounter> {
    final Iterator<GlobalChannelTrafficShapingHandler$PerChannel> iter;
    final /* synthetic */ GlobalChannelTrafficShapingHandler$1 this$1;

    public GlobalChannelTrafficShapingHandler$1$1(GlobalChannelTrafficShapingHandler$1 globalChannelTrafficShapingHandler$1) {
        this.this$1 = globalChannelTrafficShapingHandler$1;
        this.iter = globalChannelTrafficShapingHandler$1.this$0.channelQueues.values().iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iter.hasNext();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public TrafficCounter next() {
        return this.iter.next().channelTrafficCounter;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ TrafficCounter next() {
        return next();
    }
}
