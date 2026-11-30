package io.netty.handler.codec.socksx.v4;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class Socks4ServerDecoder$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$socksx$v4$Socks4ServerDecoder$State;

    static {
        int[] iArr = new int[Socks4ServerDecoder$State.values().length];
        $SwitchMap$io$netty$handler$codec$socksx$v4$Socks4ServerDecoder$State = iArr;
        try {
            iArr[Socks4ServerDecoder$State.START.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$socksx$v4$Socks4ServerDecoder$State[Socks4ServerDecoder$State.READ_USERID.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$socksx$v4$Socks4ServerDecoder$State[Socks4ServerDecoder$State.READ_DOMAIN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$socksx$v4$Socks4ServerDecoder$State[Socks4ServerDecoder$State.SUCCESS.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$socksx$v4$Socks4ServerDecoder$State[Socks4ServerDecoder$State.FAILURE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
