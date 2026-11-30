package com.tencent.trtc.hardwareearmonitor.daisy;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DaisyAudioKaraokeFeatureKit$1 implements ServiceConnection {
    final /* synthetic */ DaisyAudioKaraokeFeatureKit a;

    public DaisyAudioKaraokeFeatureKit$1(DaisyAudioKaraokeFeatureKit daisyAudioKaraokeFeatureKit) {
        this.a = daisyAudioKaraokeFeatureKit;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        DaisyAudioKaraokeFeatureKit.access$002(this.a, IDaisyAudioKaraokeFeature$Stub.asInterface(iBinder));
        if (DaisyAudioKaraokeFeatureKit.access$000(this.a) != null) {
            DaisyAudioKaraokeFeatureKit.access$102(this.a, true);
            DaisyAudioKaraokeFeatureKit daisyAudioKaraokeFeatureKit = this.a;
            boolean zAccess$300 = DaisyAudioKaraokeFeatureKit.access$300(daisyAudioKaraokeFeatureKit, DaisyAudioKaraokeFeatureKit.access$200(daisyAudioKaraokeFeatureKit).getPackageName());
            DaisyAudioKaraokeFeatureKit daisyAudioKaraokeFeatureKit2 = this.a;
            if (!zAccess$300) {
                DaisyAudioKaraokeFeatureKit.access$400(daisyAudioKaraokeFeatureKit2).onCallBack(1002);
            } else {
                DaisyAudioKaraokeFeatureKit.access$400(daisyAudioKaraokeFeatureKit2).onCallBack(1000);
                DaisyAudioKaraokeFeatureKit.access$500(this.a, iBinder);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        DaisyAudioKaraokeFeatureKit.access$102(this.a, false);
        if (DaisyAudioKaraokeFeatureKit.access$400(this.a) != null) {
            DaisyAudioKaraokeFeatureKit.access$400(this.a).onCallBack(1001);
        }
    }
}
