package io.netty.handler.ssl;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class JdkSslContext$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol;
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectedListenerFailureBehavior;
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectorFailureBehavior;
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$ClientAuth;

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
        int[] iArr2 = new int[ApplicationProtocolConfig$SelectedListenerFailureBehavior.values().length];
        $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectedListenerFailureBehavior = iArr2;
        try {
            iArr2[ApplicationProtocolConfig$SelectedListenerFailureBehavior.ACCEPT.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectedListenerFailureBehavior[ApplicationProtocolConfig$SelectedListenerFailureBehavior.FATAL_ALERT.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        int[] iArr3 = new int[ApplicationProtocolConfig$SelectorFailureBehavior.values().length];
        $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectorFailureBehavior = iArr3;
        try {
            iArr3[ApplicationProtocolConfig$SelectorFailureBehavior.FATAL_ALERT.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectorFailureBehavior[ApplicationProtocolConfig$SelectorFailureBehavior.NO_ADVERTISE.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        int[] iArr4 = new int[ClientAuth.values().length];
        $SwitchMap$io$netty$handler$ssl$ClientAuth = iArr4;
        try {
            iArr4[ClientAuth.OPTIONAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$ClientAuth[ClientAuth.REQUIRE.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$ClientAuth[ClientAuth.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
    }
}
