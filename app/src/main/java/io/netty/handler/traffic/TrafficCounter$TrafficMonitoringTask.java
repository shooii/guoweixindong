package io.netty.handler.traffic;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class TrafficCounter$TrafficMonitoringTask implements Runnable {
    final /* synthetic */ TrafficCounter this$0;

    private TrafficCounter$TrafficMonitoringTask(TrafficCounter trafficCounter) {
        this.this$0 = trafficCounter;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$0.monitorActive) {
            this.this$0.resetAccounting(TrafficCounter.milliSecondFromNano());
            TrafficCounter trafficCounter = this.this$0;
            AbstractTrafficShapingHandler abstractTrafficShapingHandler = trafficCounter.trafficShapingHandler;
            if (abstractTrafficShapingHandler != null) {
                abstractTrafficShapingHandler.doAccounting(trafficCounter);
            }
        }
    }

    public /* synthetic */ TrafficCounter$TrafficMonitoringTask(TrafficCounter trafficCounter, TrafficCounter$1 trafficCounter$1) {
        this(trafficCounter);
    }
}
