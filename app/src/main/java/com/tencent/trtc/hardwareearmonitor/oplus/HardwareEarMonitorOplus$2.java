package com.tencent.trtc.hardwareearmonitor.oplus;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.liteav.base.util.LiteavLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HardwareEarMonitorOplus$2 extends Handler {
    final /* synthetic */ HardwareEarMonitorOplus a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HardwareEarMonitorOplus$2(HardwareEarMonitorOplus hardwareEarMonitorOplus, Looper looper) {
        super(looper);
        this.a = hardwareEarMonitorOplus;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            super.handleMessage(message);
            this.a.notifyResult(message.getData().getInt("result_code"));
        } catch (Throwable th) {
            LiteavLog.i("HardwareEarMonitorOplus", "authCheck ex:" + th.getMessage());
            this.a.notifyResult(1002);
        }
    }
}
