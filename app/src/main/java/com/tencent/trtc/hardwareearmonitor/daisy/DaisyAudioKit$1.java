package com.tencent.trtc.hardwareearmonitor.daisy;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DaisyAudioKit$1 implements ServiceConnection {
    final /* synthetic */ DaisyAudioKit a;

    public DaisyAudioKit$1(DaisyAudioKit daisyAudioKit) {
        this.a = daisyAudioKit;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        DaisyAudioKit.access$002(this.a, IDaisyAudioEngine$Stub.asInterface(iBinder));
        if (DaisyAudioKit.access$000(this.a) != null) {
            DaisyAudioKit.access$102(this.a, true);
            DaisyAudioKit.access$200(this.a).onCallBack(0);
            DaisyAudioKit daisyAudioKit = this.a;
            DaisyAudioKit.access$400(daisyAudioKit, DaisyAudioKit.access$300(daisyAudioKit).getPackageName(), "1.0.1");
            DaisyAudioKit.access$500(this.a, iBinder);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        DaisyAudioKit.access$002(this.a, null);
        DaisyAudioKit.access$102(this.a, false);
        DaisyAudioKit.access$200(this.a).onCallBack(4);
    }
}
