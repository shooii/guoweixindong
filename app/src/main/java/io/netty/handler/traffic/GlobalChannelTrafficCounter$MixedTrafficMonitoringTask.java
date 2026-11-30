package io.netty.handler.traffic;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class GlobalChannelTrafficCounter$MixedTrafficMonitoringTask implements Runnable {
    private final TrafficCounter counter;
    private final GlobalChannelTrafficShapingHandler trafficShapingHandler1;

    public GlobalChannelTrafficCounter$MixedTrafficMonitoringTask(GlobalChannelTrafficShapingHandler globalChannelTrafficShapingHandler, TrafficCounter trafficCounter) {
        this.trafficShapingHandler1 = globalChannelTrafficShapingHandler;
        this.counter = trafficCounter;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.counter.monitorActive) {
            long jMilliSecondFromNano = TrafficCounter.milliSecondFromNano();
            this.counter.resetAccounting(jMilliSecondFromNano);
            Iterator<GlobalChannelTrafficShapingHandler$PerChannel> it = this.trafficShapingHandler1.channelQueues.values().iterator();
            while (it.hasNext()) {
                it.next().channelTrafficCounter.resetAccounting(jMilliSecondFromNano);
            }
            this.trafficShapingHandler1.doAccounting(this.counter);
        }
    }
}
