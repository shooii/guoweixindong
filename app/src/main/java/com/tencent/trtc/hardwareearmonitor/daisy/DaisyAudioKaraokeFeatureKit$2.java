package com.tencent.trtc.hardwareearmonitor.daisy;

import android.os.IBinder$DeathRecipient;
import com.tencent.liteav.base.util.LiteavLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DaisyAudioKaraokeFeatureKit$2 implements IBinder$DeathRecipient {
    final /* synthetic */ DaisyAudioKaraokeFeatureKit a;

    public DaisyAudioKaraokeFeatureKit$2(DaisyAudioKaraokeFeatureKit daisyAudioKaraokeFeatureKit) {
        this.a = daisyAudioKaraokeFeatureKit;
    }

    @Override // android.os.IBinder$DeathRecipient
    public final void binderDied() {
        LiteavLog.e("DaisyAudioKit.DaisyAudioKaraokeFeatureKit", "binderDied");
        DaisyAudioKaraokeFeatureKit.access$700(this.a).unlinkToDeath(DaisyAudioKaraokeFeatureKit.access$600(this.a), 0);
        DaisyAudioKaraokeFeatureKit.access$400(this.a).onCallBack(1003);
        DaisyAudioKaraokeFeatureKit.access$702(this.a, null);
    }
}
