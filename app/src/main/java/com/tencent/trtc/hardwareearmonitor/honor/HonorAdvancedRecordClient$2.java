package com.tencent.trtc.hardwareearmonitor.honor;

import android.os.IBinder$DeathRecipient;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HonorAdvancedRecordClient$2 implements IBinder$DeathRecipient {
    final /* synthetic */ HonorAdvancedRecordClient a;

    public HonorAdvancedRecordClient$2(HonorAdvancedRecordClient honorAdvancedRecordClient) {
        this.a = honorAdvancedRecordClient;
    }

    @Override // android.os.IBinder$DeathRecipient
    public final void binderDied() {
        HonorAdvancedRecordClient.access$700(this.a).unlinkToDeath(HonorAdvancedRecordClient.access$600(this.a), 0);
        HonorAdvancedRecordClient.access$200(this.a).onCallBack(6);
        HonorLogUtils.error("HnAudioService.HnAdvancedRecordClient", "service binder died");
        HonorAdvancedRecordClient.access$702(this.a, null);
    }
}
