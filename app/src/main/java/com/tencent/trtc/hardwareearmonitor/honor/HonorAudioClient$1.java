package com.tencent.trtc.hardwareearmonitor.honor;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HonorAudioClient$1 implements ServiceConnection {
    final /* synthetic */ HonorAudioClient a;

    public HonorAudioClient$1(HonorAudioClient honorAudioClient) {
        this.a = honorAudioClient;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HonorAudioClient.access$002(this.a, IHonorAudioService$Stub.asInterface(iBinder));
        HonorLogUtils.info("HnAudioEngine.HnAudioClient", "onServiceConnected");
        if (HonorAudioClient.access$000(this.a) != null) {
            HonorAudioClient.access$102(this.a, true);
            HonorLogUtils.info("HnAudioEngine.HnAudioClient", "onServiceConnected, mIHnAudioService is not null");
            HonorAudioClient.access$200(this.a).onCallBack(0);
            HonorAudioClient honorAudioClient = this.a;
            HonorAudioClient.access$400(honorAudioClient, HonorAudioClient.access$300(honorAudioClient).getPackageName(), HonorVersion.SDK_VERSION_NAME);
            HonorAudioClient.access$500(this.a, iBinder);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        HonorLogUtils.info("HnAudioEngine.HnAudioClient", "onServiceDisconnected");
        HonorAudioClient.access$002(this.a, null);
        HonorAudioClient.access$102(this.a, false);
        HonorAudioClient.access$200(this.a).onCallBack(4);
    }
}
