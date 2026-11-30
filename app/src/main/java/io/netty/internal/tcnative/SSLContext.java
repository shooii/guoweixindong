package io.netty.internal.tcnative;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class SSLContext {
    private static final int MAX_ALPN_NPN_PROTO_SIZE = 65535;

    private SSLContext() {
    }

    public static int addCertificateCompressionAlgorithm(long j, int i, CertificateCompressionAlgo certificateCompressionAlgo) {
        return addCertificateCompressionAlgorithm0(j, i, certificateCompressionAlgo.algorithmId(), certificateCompressionAlgo);
    }

    private static native int addCertificateCompressionAlgorithm0(long j, int i, int i2, CertificateCompressionAlgo certificateCompressionAlgo);

    public static native void clearOptions(long j, int i);

    public static native void disableOcsp(long j);

    public static native void enableOcsp(long j, boolean z);

    public static native int free(long j);

    public static native int getMode(long j);

    public static native int getOptions(long j);

    public static native long getSessionCacheMode(long j);

    public static native long getSessionCacheSize(long j);

    public static native long getSessionCacheTimeout(long j);

    public static native long getSslCtx(long j);

    public static native long make(int i, int i2) throws Exception;

    private static byte[] protocolsToWireFormat(String[] strArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                for (String str : strArr) {
                    byte[] bytes = str.getBytes(StandardCharsets.US_ASCII);
                    if (bytes.length <= 65535) {
                        byteArrayOutputStream.write(bytes.length);
                        byteArrayOutputStream.write(bytes);
                    }
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused) {
                }
                return byteArray;
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }

    public static native long sessionAccept(long j);

    public static native long sessionAcceptGood(long j);

    public static native long sessionAcceptRenegotiate(long j);

    public static native long sessionCacheFull(long j);

    public static native long sessionCbHits(long j);

    public static native long sessionConnect(long j);

    public static native long sessionConnectGood(long j);

    public static native long sessionConnectRenegotiate(long j);

    public static native long sessionHits(long j);

    public static native long sessionMisses(long j);

    public static native long sessionNumber(long j);

    public static native long sessionTicketKeyFail(long j);

    public static native long sessionTicketKeyNew(long j);

    public static native long sessionTicketKeyRenew(long j);

    public static native long sessionTicketKeyResume(long j);

    public static native long sessionTimeouts(long j);

    public static void setAlpnProtos(long j, String[] strArr, int i) {
        setAlpnProtos0(j, protocolsToWireFormat(strArr), i);
    }

    private static native void setAlpnProtos0(long j, byte[] bArr, int i);

    public static native boolean setCACertificateBio(long j, long j2);

    @Deprecated
    public static native void setCertRequestedCallback(long j, CertificateRequestedCallback certificateRequestedCallback);

    public static native void setCertVerifyCallback(long j, CertificateVerifier certificateVerifier);

    public static native boolean setCertificate(long j, String str, String str2, String str3) throws Exception;

    public static native boolean setCertificateBio(long j, long j2, long j3, String str) throws Exception;

    public static native void setCertificateCallback(long j, CertificateCallback certificateCallback);

    public static native boolean setCertificateChainBio(long j, long j2, boolean z);

    public static native boolean setCertificateChainFile(long j, String str, boolean z);

    @Deprecated
    public static boolean setCipherSuite(long j, String str) throws Exception {
        return setCipherSuite(j, str, false);
    }

    public static native boolean setCipherSuite(long j, String str, boolean z) throws Exception;

    public static native void setContextId(long j, String str);

    public static boolean setCurvesList(long j, String... strArr) {
        if (strArr == null) {
            lj5.a("curves");
            return false;
        }
        if (strArr.length == 0) {
            ce4.a();
            return false;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            sb.append(str);
            sb.append(':');
        }
        sb.setLength(sb.length() - 1);
        return setCurvesList0(j, sb.toString());
    }

    private static native boolean setCurvesList0(long j, String str);

    public static native int setMode(long j, int i);

    public static void setNpnProtos(long j, String[] strArr, int i) {
        setNpnProtos0(j, protocolsToWireFormat(strArr), i);
    }

    private static native void setNpnProtos0(long j, byte[] bArr, int i);

    public static native boolean setNumTickets(long j, int i);

    public static native void setOptions(long j, int i);

    public static void setPrivateKeyMethod(long j, SSLPrivateKeyMethod sSLPrivateKeyMethod) {
        setPrivateKeyMethod(j, new AsyncSSLPrivateKeyMethodAdapter(sSLPrivateKeyMethod));
    }

    private static native void setPrivateKeyMethod0(long j, AsyncSSLPrivateKeyMethod asyncSSLPrivateKeyMethod);

    public static native void setSSLSessionCache(long j, SSLSessionCache sSLSessionCache);

    public static native long setSessionCacheMode(long j, long j2);

    public static native long setSessionCacheSize(long j, long j2);

    public static native long setSessionCacheTimeout(long j, long j2);

    public static native boolean setSessionIdContext(long j, byte[] bArr);

    public static void setSessionTicketKeys(long j, SessionTicketKey[] sessionTicketKeyArr) {
        if (sessionTicketKeyArr == null || sessionTicketKeyArr.length == 0) {
            xm5.a("Length of the keys should be longer than 0.");
            return;
        }
        byte[] bArr = new byte[sessionTicketKeyArr.length * 48];
        for (int i = 0; i < sessionTicketKeyArr.length; i++) {
            SessionTicketKey sessionTicketKey = sessionTicketKeyArr[i];
            int i2 = i * 48;
            System.arraycopy(sessionTicketKey.name, 0, bArr, i2, 16);
            System.arraycopy(sessionTicketKey.hmacKey, 0, bArr, i2 + 16, 16);
            System.arraycopy(sessionTicketKey.aesKey, 0, bArr, i2 + 32, 16);
        }
        setSessionTicketKeys0(j, bArr);
    }

    private static native void setSessionTicketKeys0(long j, byte[] bArr);

    public static native void setSniHostnameMatcher(long j, SniHostNameMatcher sniHostNameMatcher);

    public static native void setTmpDHLength(long j, int i);

    public static native void setUseTasks(long j, boolean z);

    public static native void setVerify(long j, int i, int i2);

    public static void setPrivateKeyMethod(long j, AsyncSSLPrivateKeyMethod asyncSSLPrivateKeyMethod) {
        setPrivateKeyMethod0(j, asyncSSLPrivateKeyMethod);
    }
}
