package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCCloudDef$TRTCPayloadPrivateEncryptionConfig;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$PayloadPrivateEncryptionConfig {
    private TRTCCloudDef$TRTCPayloadPrivateEncryptionConfig a;

    public TrtcCloudJni$PayloadPrivateEncryptionConfig(TRTCCloudDef$TRTCPayloadPrivateEncryptionConfig tRTCCloudDef$TRTCPayloadPrivateEncryptionConfig) {
        this.a = tRTCCloudDef$TRTCPayloadPrivateEncryptionConfig;
    }

    public int getEncryptionAlgorithm() {
        return this.a.encryptionAlgorithm;
    }

    public String getEncryptionKey() {
        String str = this.a.encryptionKey;
        return str != null ? str : "";
    }

    public byte[] getEncryptionSalt() {
        return this.a.encryptionSalt;
    }
}
