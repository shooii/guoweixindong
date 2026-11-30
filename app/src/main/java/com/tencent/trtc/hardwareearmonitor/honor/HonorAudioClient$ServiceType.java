package com.tencent.trtc.hardwareearmonitor.honor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum HonorAudioClient$ServiceType {
    HNAUDIO_SERVICE_EARRETURN(1),
    HNAUDIO_SERVICE_ADVANCEDRECORD(2),
    HNAUDIO_SERVICE_HIGHSAMPLERATEPLAY(3),
    HNAUDIO_SERVICE_RECORDDENOISE(4);

    private int mServiceType;

    HonorAudioClient$ServiceType(int i) {
        this.mServiceType = i;
    }

    public final int getServiceType() {
        return this.mServiceType;
    }
}
