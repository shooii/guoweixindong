package io.netty.handler.codec.socks;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class SocksAuthRequestDecoder$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$socks$SocksAuthRequestDecoder$State;

    static {
        int[] iArr = new int[SocksAuthRequestDecoder$State.values().length];
        $SwitchMap$io$netty$handler$codec$socks$SocksAuthRequestDecoder$State = iArr;
        try {
            iArr[SocksAuthRequestDecoder$State.CHECK_PROTOCOL_VERSION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$socks$SocksAuthRequestDecoder$State[SocksAuthRequestDecoder$State.READ_USERNAME.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$socks$SocksAuthRequestDecoder$State[SocksAuthRequestDecoder$State.READ_PASSWORD.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
