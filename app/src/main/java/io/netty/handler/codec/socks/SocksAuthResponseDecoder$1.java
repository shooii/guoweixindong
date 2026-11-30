package io.netty.handler.codec.socks;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class SocksAuthResponseDecoder$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$socks$SocksAuthResponseDecoder$State;

    static {
        int[] iArr = new int[SocksAuthResponseDecoder$State.values().length];
        $SwitchMap$io$netty$handler$codec$socks$SocksAuthResponseDecoder$State = iArr;
        try {
            iArr[SocksAuthResponseDecoder$State.CHECK_PROTOCOL_VERSION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$socks$SocksAuthResponseDecoder$State[SocksAuthResponseDecoder$State.READ_AUTH_RESPONSE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
