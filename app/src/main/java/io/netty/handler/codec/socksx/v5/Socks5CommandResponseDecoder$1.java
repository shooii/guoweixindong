package io.netty.handler.codec.socksx.v5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class Socks5CommandResponseDecoder$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$socksx$v5$Socks5CommandResponseDecoder$State;

    static {
        int[] iArr = new int[Socks5CommandResponseDecoder$State.values().length];
        $SwitchMap$io$netty$handler$codec$socksx$v5$Socks5CommandResponseDecoder$State = iArr;
        try {
            iArr[Socks5CommandResponseDecoder$State.INIT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$socksx$v5$Socks5CommandResponseDecoder$State[Socks5CommandResponseDecoder$State.SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$socksx$v5$Socks5CommandResponseDecoder$State[Socks5CommandResponseDecoder$State.FAILURE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
