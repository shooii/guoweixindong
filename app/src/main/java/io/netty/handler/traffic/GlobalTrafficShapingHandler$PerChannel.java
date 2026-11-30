package io.netty.handler.traffic;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class GlobalTrafficShapingHandler$PerChannel {
    long lastReadTimestamp;
    long lastWriteTimestamp;
    ArrayDeque<GlobalTrafficShapingHandler$ToSend> messagesQueue;
    long queueSize;

    private GlobalTrafficShapingHandler$PerChannel() {
    }

    public /* synthetic */ GlobalTrafficShapingHandler$PerChannel(GlobalTrafficShapingHandler$1 globalTrafficShapingHandler$1) {
        this();
    }
}
