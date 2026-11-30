package com.tencent.trtc.hardwareearmonitor.honor;

import android.os.IBinder$DeathRecipient;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HonorEarReturnClient$2 implements IBinder$DeathRecipient {
    final /* synthetic */ HonorEarReturnClient a;

    public HonorEarReturnClient$2(HonorEarReturnClient honorEarReturnClient) {
        this.a = honorEarReturnClient;
    }

    @Override // android.os.IBinder$DeathRecipient
    public final void binderDied() {
        HonorLogUtils.error("HnAudioEngine.HnEarReturnClient", "binderDied");
        HonorEarReturnClient.access$700(this.a).unlinkToDeath(HonorEarReturnClient.access$600(this.a), 0);
        HonorEarReturnClient.access$500(this.a).onCallBack(1003);
        HonorEarReturnClient.access$702(this.a, null);
    }
}
