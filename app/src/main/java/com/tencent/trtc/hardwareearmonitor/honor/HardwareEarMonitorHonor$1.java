package com.tencent.trtc.hardwareearmonitor.honor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HardwareEarMonitorHonor$1 implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ HardwareEarMonitorHonor b;

    public HardwareEarMonitorHonor$1(HardwareEarMonitorHonor hardwareEarMonitorHonor, int i) {
        this.b = hardwareEarMonitorHonor;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (HardwareEarMonitorHonor.access$000(this.b)) {
            HardwareEarMonitorHonor.access$200(HardwareEarMonitorHonor.access$100(this.b), this.a);
        }
    }
}
