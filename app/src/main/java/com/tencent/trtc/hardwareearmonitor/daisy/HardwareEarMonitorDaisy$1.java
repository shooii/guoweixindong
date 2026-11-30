package com.tencent.trtc.hardwareearmonitor.daisy;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HardwareEarMonitorDaisy$1 implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ HardwareEarMonitorDaisy b;

    public HardwareEarMonitorDaisy$1(HardwareEarMonitorDaisy hardwareEarMonitorDaisy, int i) {
        this.b = hardwareEarMonitorDaisy;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (HardwareEarMonitorDaisy.access$000(this.b)) {
            HardwareEarMonitorDaisy.access$200(HardwareEarMonitorDaisy.access$100(this.b), this.a);
        }
    }
}
