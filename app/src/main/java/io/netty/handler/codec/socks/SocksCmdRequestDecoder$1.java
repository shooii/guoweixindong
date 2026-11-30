package io.netty.handler.codec.socks;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class SocksCmdRequestDecoder$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$socks$SocksAddressType;
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$socks$SocksCmdRequestDecoder$State;

    static {
        int[] iArr = new int[SocksCmdRequestDecoder$State.values().length];
        $SwitchMap$io$netty$handler$codec$socks$SocksCmdRequestDecoder$State = iArr;
        try {
            iArr[SocksCmdRequestDecoder$State.CHECK_PROTOCOL_VERSION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$socks$SocksCmdRequestDecoder$State[SocksCmdRequestDecoder$State.READ_CMD_HEADER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$socks$SocksCmdRequestDecoder$State[SocksCmdRequestDecoder$State.READ_CMD_ADDRESS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[SocksAddressType.values().length];
        $SwitchMap$io$netty$handler$codec$socks$SocksAddressType = iArr2;
        try {
            iArr2[SocksAddressType.IPv4.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$socks$SocksAddressType[SocksAddressType.DOMAIN.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$socks$SocksAddressType[SocksAddressType.IPv6.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$socks$SocksAddressType[SocksAddressType.UNKNOWN.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
