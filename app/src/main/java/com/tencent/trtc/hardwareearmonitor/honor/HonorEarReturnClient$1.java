package com.tencent.trtc.hardwareearmonitor.honor;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HonorEarReturnClient$1 implements ServiceConnection {
    final /* synthetic */ HonorEarReturnClient a;

    public HonorEarReturnClient$1(HonorEarReturnClient honorEarReturnClient) {
        this.a = honorEarReturnClient;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HonorLogUtils.info("HnAudioEngine.HnEarReturnClient", "onServiceConnected");
        HonorEarReturnClient.access$002(this.a, IHonorEarReturnService$Stub.asInterface(iBinder));
        if (HonorEarReturnClient.access$000(this.a) != null) {
            HonorEarReturnClient.access$102(this.a, true);
            HonorEarReturnClient honorEarReturnClient = this.a;
            boolean zAccess$300 = HonorEarReturnClient.access$300(honorEarReturnClient, HonorEarReturnClient.access$200(honorEarReturnClient).getPackageName());
            HonorEarReturnClient honorEarReturnClient2 = this.a;
            if (!zAccess$300) {
                HonorEarReturnClient.access$500(honorEarReturnClient2).onCallBack(1002);
            } else {
                HonorEarReturnClient.access$400(honorEarReturnClient2, iBinder);
                HonorEarReturnClient.access$500(this.a).onCallBack(1000);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        HonorLogUtils.info("HnAudioEngine.HnEarReturnClient", "onServiceDisconnected");
        HonorEarReturnClient.access$102(this.a, false);
        if (HonorEarReturnClient.access$500(this.a) != null) {
            HonorEarReturnClient.access$500(this.a).onCallBack(1001);
        }
    }
}
