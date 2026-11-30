package com.tencent.trtc.hardwareearmonitor.oplus;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.tencent.liteav.base.util.LiteavLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HardwareEarMonitorOplus$KaraokeServiceConnection implements ServiceConnection {
    private String mDescName;
    final /* synthetic */ HardwareEarMonitorOplus this$0;

    public HardwareEarMonitorOplus$KaraokeServiceConnection(HardwareEarMonitorOplus hardwareEarMonitorOplus) {
        this.this$0 = hardwareEarMonitorOplus;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        OplusKaraokeServiceAidlInterface$Stub.setDESCRIPTOR(this.mDescName);
        HardwareEarMonitorOplus.access$302(this.this$0, OplusKaraokeServiceAidlInterface$Stub.asInterface(iBinder));
        if (HardwareEarMonitorOplus.access$300(this.this$0) != null) {
            LiteavLog.i("HardwareEarMonitorOplus", "mKaraokeServiceInterface Create Success");
            this.this$0.notifyResult(1000);
        } else {
            LiteavLog.i("HardwareEarMonitorOplus", "mKaraokeServiceInterface Create Failed");
            this.this$0.notifyResult(1012);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        HardwareEarMonitorOplus.access$302(this.this$0, null);
        LiteavLog.i("HardwareEarMonitorOplus", "onServiceDisconnected");
        this.this$0.notifyResult(1012);
    }

    public void setDescName(String str) {
        this.mDescName = str;
    }
}
