package com.tencent.trtc.hardwareearmonitor.honor;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HonorAdvancedRecordClient$1 implements ServiceConnection {
    final /* synthetic */ HonorAdvancedRecordClient a;

    public HonorAdvancedRecordClient$1(HonorAdvancedRecordClient honorAdvancedRecordClient) {
        this.a = honorAdvancedRecordClient;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HonorAdvancedRecordClient.access$002(this.a, IHonorAdvancedRecordService$Stub.asInterface(iBinder));
        HonorLogUtils.info("HnAudioService.HnAdvancedRecordClient", "HnAdvancedRecordClient onServiceConnected");
        if (HonorAdvancedRecordClient.access$000(this.a) != null) {
            HonorAdvancedRecordClient.access$102(this.a, true);
            HonorLogUtils.info("HnAudioService.HnAdvancedRecordClient", "HnAdvancedRecordClient onServiceConnected, mIHnAdvancedRecordService is not null");
            HonorAdvancedRecordClient.access$200(this.a).onCallBack(HonorResultCode.ADVANCED_RECORD_SUCCESS);
            HonorAdvancedRecordClient honorAdvancedRecordClient = this.a;
            HonorAdvancedRecordClient.access$400(honorAdvancedRecordClient, HonorAdvancedRecordClient.access$300(honorAdvancedRecordClient).getPackageName());
            HonorAdvancedRecordClient.access$500(this.a, iBinder);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        HonorLogUtils.info("HnAudioService.HnAdvancedRecordClient", "HnAdvancedRecordClient onServiceDisconnected");
        HonorAdvancedRecordClient.access$002(this.a, null);
        HonorAdvancedRecordClient.access$102(this.a, false);
        HonorAdvancedRecordClient.access$200(this.a).onCallBack(2001);
    }
}
