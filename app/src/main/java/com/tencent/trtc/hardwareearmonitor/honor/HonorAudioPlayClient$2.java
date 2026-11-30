package com.tencent.trtc.hardwareearmonitor.honor;

import android.os.IBinder$DeathRecipient;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HonorAudioPlayClient$2 implements IBinder$DeathRecipient {
    final /* synthetic */ HonorAudioPlayClient a;

    public HonorAudioPlayClient$2(HonorAudioPlayClient honorAudioPlayClient) {
        this.a = honorAudioPlayClient;
    }

    @Override // android.os.IBinder$DeathRecipient
    public final void binderDied() {
        HonorAudioPlayClient.access$700(this.a).unlinkToDeath(HonorAudioPlayClient.access$600(this.a), 0);
        HonorAudioPlayClient.access$500(this.a).onCallBack(3004);
        HonorLogUtils.error("HnAudioEngine.HnAudioPlayClient", "service binder died");
        HonorAudioPlayClient.access$702(this.a, null);
    }
}
