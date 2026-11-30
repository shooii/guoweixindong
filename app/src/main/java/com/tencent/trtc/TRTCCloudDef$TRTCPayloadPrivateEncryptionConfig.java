package com.tencent.trtc;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TRTCCloudDef$TRTCPayloadPrivateEncryptionConfig {
    public int encryptionAlgorithm = 0;
    public String encryptionKey = null;
    public final byte[] encryptionSalt;

    public TRTCCloudDef$TRTCPayloadPrivateEncryptionConfig() {
        byte[] bArr = new byte[32];
        this.encryptionSalt = bArr;
        Arrays.fill(bArr, (byte) 0);
    }
}
