package com.tencent.trtc.hardwareearmonitor.daisy;

import android.os.IBinder$DeathRecipient;
import com.tencent.liteav.base.util.LiteavLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DaisyAudioKit$2 implements IBinder$DeathRecipient {
    final /* synthetic */ DaisyAudioKit a;

    public DaisyAudioKit$2(DaisyAudioKit daisyAudioKit) {
        this.a = daisyAudioKit;
    }

    @Override // android.os.IBinder$DeathRecipient
    public final void binderDied() {
        DaisyAudioKit.access$700(this.a).unlinkToDeath(DaisyAudioKit.access$600(this.a), 0);
        DaisyAudioKit.access$200(this.a).onCallBack(6);
        LiteavLog.e("DaisyAudioKit.DaisyAudioKit", "service binder died");
        DaisyAudioKit.access$702(this.a, null);
    }
}
