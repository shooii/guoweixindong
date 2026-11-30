package io.netty.handler.ssl.util;

import io.netty.util.concurrent.FastThreadLocal;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class FingerprintTrustManagerFactory$2 extends FastThreadLocal<MessageDigest> {
    final /* synthetic */ FingerprintTrustManagerFactory this$0;
    final /* synthetic */ String val$algorithm;

    public FingerprintTrustManagerFactory$2(FingerprintTrustManagerFactory fingerprintTrustManagerFactory, String str) {
        this.this$0 = fingerprintTrustManagerFactory;
        this.val$algorithm = str;
    }

    @Override // io.netty.util.concurrent.FastThreadLocal
    /* JADX INFO: renamed from: initialValue, reason: avoid collision after fix types in other method */
    public MessageDigest initialValue2() {
        try {
            return MessageDigest.getInstance(this.val$algorithm);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalArgumentException(String.format("Unsupported hash algorithm: %s", this.val$algorithm), e);
        }
    }

    @Override // io.netty.util.concurrent.FastThreadLocal
    public /* bridge */ /* synthetic */ MessageDigest initialValue() throws Exception {
        return initialValue2();
    }
}
