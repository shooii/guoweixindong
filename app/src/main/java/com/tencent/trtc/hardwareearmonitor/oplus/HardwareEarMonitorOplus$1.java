package com.tencent.trtc.hardwareearmonitor.oplus;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HardwareEarMonitorOplus$1 implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ HardwareEarMonitorOplus b;

    public HardwareEarMonitorOplus$1(HardwareEarMonitorOplus hardwareEarMonitorOplus, int i) {
        this.b = hardwareEarMonitorOplus;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (HardwareEarMonitorOplus.access$000(this.b)) {
            HardwareEarMonitorOplus.access$200(HardwareEarMonitorOplus.access$100(this.b), this.a);
        }
    }
}
