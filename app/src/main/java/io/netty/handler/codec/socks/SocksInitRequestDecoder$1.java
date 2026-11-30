package io.netty.handler.codec.socks;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class SocksInitRequestDecoder$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$socks$SocksInitRequestDecoder$State;

    static {
        int[] iArr = new int[SocksInitRequestDecoder$State.values().length];
        $SwitchMap$io$netty$handler$codec$socks$SocksInitRequestDecoder$State = iArr;
        try {
            iArr[SocksInitRequestDecoder$State.CHECK_PROTOCOL_VERSION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$socks$SocksInitRequestDecoder$State[SocksInitRequestDecoder$State.READ_AUTH_SCHEMES.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
