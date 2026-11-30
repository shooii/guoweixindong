package io.netty.handler.codec.socksx.v5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class Socks5PasswordAuthRequestDecoder$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$socksx$v5$Socks5PasswordAuthRequestDecoder$State;

    static {
        int[] iArr = new int[Socks5PasswordAuthRequestDecoder$State.values().length];
        $SwitchMap$io$netty$handler$codec$socksx$v5$Socks5PasswordAuthRequestDecoder$State = iArr;
        try {
            iArr[Socks5PasswordAuthRequestDecoder$State.INIT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$socksx$v5$Socks5PasswordAuthRequestDecoder$State[Socks5PasswordAuthRequestDecoder$State.SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$socksx$v5$Socks5PasswordAuthRequestDecoder$State[Socks5PasswordAuthRequestDecoder$State.FAILURE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
