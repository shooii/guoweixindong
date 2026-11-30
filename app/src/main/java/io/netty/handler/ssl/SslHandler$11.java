package io.netty.handler.ssl;

import javax.net.ssl.SSLEngineResult$HandshakeStatus;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class SslHandler$11 {
    static final /* synthetic */ int[] $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus;

    static {
        int[] iArr = new int[SSLEngineResult$HandshakeStatus.values().length];
        $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus = iArr;
        try {
            iArr[SSLEngineResult$HandshakeStatus.NEED_TASK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[SSLEngineResult$HandshakeStatus.FINISHED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[SSLEngineResult$HandshakeStatus.NEED_WRAP.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[SSLEngineResult$HandshakeStatus.NEED_UNWRAP.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
