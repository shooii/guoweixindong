package io.netty.handler.ssl;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class SslProvider$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$SslProvider;

    static {
        int[] iArr = new int[SslProvider.values().length];
        $SwitchMap$io$netty$handler$ssl$SslProvider = iArr;
        try {
            iArr[SslProvider.JDK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$SslProvider[SslProvider.OPENSSL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$SslProvider[SslProvider.OPENSSL_REFCNT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
