package io.netty.handler.ssl;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class ReferenceCountedOpenSslEngine$3 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol;
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$ClientAuth;
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState;

    static {
        int[] iArr = new int[ApplicationProtocolConfig$Protocol.values().length];
        $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol = iArr;
        try {
            iArr[ApplicationProtocolConfig$Protocol.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol[ApplicationProtocolConfig$Protocol.ALPN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol[ApplicationProtocolConfig$Protocol.NPN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol[ApplicationProtocolConfig$Protocol.NPN_AND_ALPN.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr2 = new int[ClientAuth.values().length];
        $SwitchMap$io$netty$handler$ssl$ClientAuth = iArr2;
        try {
            iArr2[ClientAuth.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$ClientAuth[ClientAuth.REQUIRE.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$ClientAuth[ClientAuth.OPTIONAL.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        int[] iArr3 = new int[ReferenceCountedOpenSslEngine$HandshakeState.values().length];
        $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState = iArr3;
        try {
            iArr3[ReferenceCountedOpenSslEngine$HandshakeState.NOT_STARTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState[ReferenceCountedOpenSslEngine$HandshakeState.FINISHED.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState[ReferenceCountedOpenSslEngine$HandshakeState.STARTED_IMPLICITLY.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState[ReferenceCountedOpenSslEngine$HandshakeState.STARTED_EXPLICITLY.ordinal()] = 4;
        } catch (NoSuchFieldError unused11) {
        }
    }
}
