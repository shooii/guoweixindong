package io.netty.handler.ssl;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class ReferenceCountedOpenSslContext$3 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol;
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectedListenerFailureBehavior;
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectorFailureBehavior;
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$OpenSslCertificateCompressionConfig$AlgorithmMode;

    static {
        int[] iArr = new int[ApplicationProtocolConfig$SelectedListenerFailureBehavior.values().length];
        $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectedListenerFailureBehavior = iArr;
        try {
            iArr[ApplicationProtocolConfig$SelectedListenerFailureBehavior.CHOOSE_MY_LAST_PROTOCOL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectedListenerFailureBehavior[ApplicationProtocolConfig$SelectedListenerFailureBehavior.ACCEPT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[ApplicationProtocolConfig$SelectorFailureBehavior.values().length];
        $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectorFailureBehavior = iArr2;
        try {
            iArr2[ApplicationProtocolConfig$SelectorFailureBehavior.NO_ADVERTISE.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectorFailureBehavior[ApplicationProtocolConfig$SelectorFailureBehavior.CHOOSE_MY_LAST_PROTOCOL.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr3 = new int[OpenSslCertificateCompressionConfig$AlgorithmMode.values().length];
        $SwitchMap$io$netty$handler$ssl$OpenSslCertificateCompressionConfig$AlgorithmMode = iArr3;
        try {
            iArr3[OpenSslCertificateCompressionConfig$AlgorithmMode.Decompress.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$OpenSslCertificateCompressionConfig$AlgorithmMode[OpenSslCertificateCompressionConfig$AlgorithmMode.Compress.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$OpenSslCertificateCompressionConfig$AlgorithmMode[OpenSslCertificateCompressionConfig$AlgorithmMode.Both.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        int[] iArr4 = new int[ApplicationProtocolConfig$Protocol.values().length];
        $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol = iArr4;
        try {
            iArr4[ApplicationProtocolConfig$Protocol.NPN.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol[ApplicationProtocolConfig$Protocol.ALPN.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol[ApplicationProtocolConfig$Protocol.NPN_AND_ALPN.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol[ApplicationProtocolConfig$Protocol.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused11) {
        }
    }
}
