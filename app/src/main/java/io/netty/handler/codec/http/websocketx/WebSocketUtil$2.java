package io.netty.handler.codec.http.websocketx;

import io.netty.util.concurrent.FastThreadLocal;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketUtil$2 extends FastThreadLocal<MessageDigest> {
    @Override // io.netty.util.concurrent.FastThreadLocal
    /* JADX INFO: renamed from: initialValue, reason: avoid collision after fix types in other method */
    public MessageDigest initialValue2() throws Exception {
        try {
            return MessageDigest.getInstance("SHA1");
        } catch (NoSuchAlgorithmException unused) {
            throw new InternalError("SHA-1 not supported on this platform - Outdated?");
        }
    }

    @Override // io.netty.util.concurrent.FastThreadLocal
    public /* bridge */ /* synthetic */ MessageDigest initialValue() throws Exception {
        return initialValue2();
    }
}
