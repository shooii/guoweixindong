package cn.jiguang.ag;

import javax.net.ssl.SSLEngineResult$HandshakeStatus;
import javax.net.ssl.SSLEngineResult$Status;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class b$1 {
    static final /* synthetic */ int[] a;
    static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[SSLEngineResult$HandshakeStatus.values().length];
        b = iArr;
        try {
            iArr[SSLEngineResult$HandshakeStatus.FINISHED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[SSLEngineResult$HandshakeStatus.NEED_TASK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            b[SSLEngineResult$HandshakeStatus.NEED_UNWRAP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            b[SSLEngineResult$HandshakeStatus.NEED_WRAP.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            b[SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        int[] iArr2 = new int[SSLEngineResult$Status.values().length];
        a = iArr2;
        try {
            iArr2[SSLEngineResult$Status.OK.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[SSLEngineResult$Status.BUFFER_OVERFLOW.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            a[SSLEngineResult$Status.BUFFER_UNDERFLOW.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            a[SSLEngineResult$Status.CLOSED.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
    }
}
