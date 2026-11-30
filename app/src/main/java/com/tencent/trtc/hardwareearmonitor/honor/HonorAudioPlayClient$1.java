package com.tencent.trtc.hardwareearmonitor.honor;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HonorAudioPlayClient$1 implements ServiceConnection {
    final /* synthetic */ HonorAudioPlayClient a;

    public HonorAudioPlayClient$1(HonorAudioPlayClient honorAudioPlayClient) {
        this.a = honorAudioPlayClient;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HonorLogUtils.info("HnAudioEngine.HnAudioPlayClient", "onServiceConnected");
        HonorAudioPlayClient.access$002(this.a, IHonorAudioPlayService$Stub.asInterface(iBinder));
        if (HonorAudioPlayClient.access$000(this.a) != null) {
            HonorAudioPlayClient.access$102(this.a, true);
            HonorAudioPlayClient honorAudioPlayClient = this.a;
            HonorAudioPlayClient.access$300(honorAudioPlayClient, HonorAudioPlayClient.access$200(honorAudioPlayClient).getPackageName());
            HonorAudioPlayClient.access$400(this.a, iBinder);
            HonorAudioPlayClient.access$500(this.a).onCallBack(HonorResultCode.AUDIO_PLAY_SERVICE_SUCCESS);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        HonorLogUtils.info("HnAudioEngine.HnAudioPlayClient", "onServiceDisconnected");
        HonorAudioPlayClient.access$102(this.a, false);
        if (HonorAudioPlayClient.access$500(this.a) != null) {
            HonorAudioPlayClient.access$500(this.a).onCallBack(3001);
        }
    }
}
