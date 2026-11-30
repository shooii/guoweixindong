package com.tencent.trtc.hardwareearmonitor.honor;

import android.os.IBinder$DeathRecipient;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HonorAudioClient$2 implements IBinder$DeathRecipient {
    final /* synthetic */ HonorAudioClient a;

    public HonorAudioClient$2(HonorAudioClient honorAudioClient) {
        this.a = honorAudioClient;
    }

    @Override // android.os.IBinder$DeathRecipient
    public final void binderDied() {
        HonorAudioClient.access$700(this.a).unlinkToDeath(HonorAudioClient.access$600(this.a), 0);
        HonorAudioClient.access$200(this.a).onCallBack(6);
        HonorLogUtils.error("HnAudioEngine.HnAudioClient", "service binder died");
        HonorAudioClient.access$702(this.a, null);
    }
}
