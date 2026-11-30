package io.netty.handler.ssl;

import io.netty.handler.ssl.util.LazyJavaxX509Certificate;
import io.netty.handler.ssl.util.LazyX509Certificate;
import io.netty.internal.tcnative.SSL;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSessionBindingEvent;
import javax.net.ssl.SSLSessionBindingListener;
import javax.net.ssl.SSLSessionContext;
import javax.security.cert.X509Certificate;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ReferenceCountedOpenSslEngine$DefaultOpenSslSession implements OpenSslSession {
    private String cipher;
    private volatile long creationTime;
    private volatile Certificate[] localCertificateChain;
    private Certificate[] peerCerts;
    private String protocol;
    private final OpenSslSessionContext sessionContext;
    final /* synthetic */ ReferenceCountedOpenSslEngine this$0;
    private Map<String, Object> values;
    private X509Certificate[] x509PeerCerts;
    private boolean valid = true;
    private OpenSslSessionId id = OpenSslSessionId.NULL_ID;
    private volatile int applicationBufferSize = ReferenceCountedOpenSslEngine.MAX_PLAINTEXT_LENGTH;

    public ReferenceCountedOpenSslEngine$DefaultOpenSslSession(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine, OpenSslSessionContext openSslSessionContext) {
        this.this$0 = referenceCountedOpenSslEngine;
        this.sessionContext = openSslSessionContext;
    }

    private void initCerts(byte[][] bArr, int i) {
        for (int i2 = 0; i2 < bArr.length; i2++) {
            int i3 = i + i2;
            this.peerCerts[i3] = new LazyX509Certificate(bArr[i2]);
            this.x509PeerCerts[i3] = new LazyJavaxX509Certificate(bArr[i2]);
        }
    }

    private SSLSessionBindingEvent newSSLSessionBindingEvent(String str) {
        return new SSLSessionBindingEvent(ReferenceCountedOpenSslEngine.access$800(this.this$0), str);
    }

    private void notifyUnbound(Object obj, String str) {
        if (obj instanceof SSLSessionBindingListener) {
            ((SSLSessionBindingListener) obj).valueUnbound(newSSLSessionBindingEvent(str));
        }
    }

    @Override // javax.net.ssl.SSLSession
    public int getApplicationBufferSize() {
        return this.applicationBufferSize;
    }

    @Override // javax.net.ssl.SSLSession
    public String getCipherSuite() {
        synchronized (this.this$0) {
            try {
                String str = this.cipher;
                return str == null ? "SSL_NULL_WITH_NULL_NULL" : str;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // javax.net.ssl.SSLSession
    public long getCreationTime() {
        long j;
        synchronized (this.this$0) {
            j = this.creationTime;
        }
        return j;
    }

    @Override // javax.net.ssl.SSLSession
    public byte[] getId() {
        return sessionId().cloneBytes();
    }

    @Override // javax.net.ssl.SSLSession
    public long getLastAccessedTime() {
        long jAccess$900 = ReferenceCountedOpenSslEngine.access$900(this.this$0);
        return jAccess$900 == -1 ? getCreationTime() : jAccess$900;
    }

    @Override // javax.net.ssl.SSLSession
    public Certificate[] getLocalCertificates() {
        Certificate[] certificateArr = this.localCertificateChain;
        if (certificateArr == null) {
            return null;
        }
        return (Certificate[]) certificateArr.clone();
    }

    @Override // javax.net.ssl.SSLSession
    public Principal getLocalPrincipal() {
        Certificate[] certificateArr = this.localCertificateChain;
        if (certificateArr == null || certificateArr.length == 0) {
            return null;
        }
        return ((java.security.cert.X509Certificate) certificateArr[0]).getSubjectX500Principal();
    }

    @Override // javax.net.ssl.SSLSession
    public int getPacketBufferSize() {
        return SSL.SSL_MAX_ENCRYPTED_LENGTH;
    }

    @Override // javax.net.ssl.SSLSession
    public X509Certificate[] getPeerCertificateChain() throws SSLPeerUnverifiedException {
        X509Certificate[] x509CertificateArr;
        synchronized (this.this$0) {
            try {
                if (ReferenceCountedOpenSslEngine.access$1100(this.x509PeerCerts)) {
                    throw new SSLPeerUnverifiedException("peer not verified");
                }
                x509CertificateArr = (X509Certificate[]) this.x509PeerCerts.clone();
            } catch (Throwable th) {
                throw th;
            }
        }
        return x509CertificateArr;
    }

    @Override // javax.net.ssl.SSLSession
    public Certificate[] getPeerCertificates() throws SSLPeerUnverifiedException {
        Certificate[] certificateArr;
        synchronized (this.this$0) {
            try {
                if (ReferenceCountedOpenSslEngine.access$1100(this.peerCerts)) {
                    throw new SSLPeerUnverifiedException("peer not verified");
                }
                certificateArr = (Certificate[]) this.peerCerts.clone();
            } catch (Throwable th) {
                throw th;
            }
        }
        return certificateArr;
    }

    @Override // javax.net.ssl.SSLSession
    public String getPeerHost() {
        return this.this$0.getPeerHost();
    }

    @Override // javax.net.ssl.SSLSession
    public int getPeerPort() {
        return this.this$0.getPeerPort();
    }

    @Override // javax.net.ssl.SSLSession
    public Principal getPeerPrincipal() throws SSLPeerUnverifiedException {
        return ((java.security.cert.X509Certificate) getPeerCertificates()[0]).getSubjectX500Principal();
    }

    @Override // javax.net.ssl.SSLSession
    public String getProtocol() {
        String version;
        String str = this.protocol;
        if (str != null) {
            return str;
        }
        synchronized (this.this$0) {
            try {
                version = !ReferenceCountedOpenSslEngine.access$400(this.this$0) ? SSL.getVersion(ReferenceCountedOpenSslEngine.access$500(this.this$0)) : "";
            } catch (Throwable th) {
                throw th;
            }
        }
        return version;
    }

    @Override // javax.net.ssl.SSLSession
    public /* bridge */ /* synthetic */ SSLSessionContext getSessionContext() {
        return getSessionContext();
    }

    @Override // javax.net.ssl.SSLSession
    public Object getValue(String str) {
        ObjectUtil.checkNotNull(str, "name");
        synchronized (this) {
            try {
                Map<String, Object> map = this.values;
                if (map == null) {
                    return null;
                }
                return map.get(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // javax.net.ssl.SSLSession
    public String[] getValueNames() {
        synchronized (this) {
            try {
                Map<String, Object> map = this.values;
                if (map != null && !map.isEmpty()) {
                    return (String[]) map.keySet().toArray(new String[0]);
                }
                return EmptyArrays.EMPTY_STRINGS;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.netty.handler.ssl.OpenSslSession
    public void handshakeFinished(byte[] bArr, String str, String str2, byte[] bArr2, byte[][] bArr3, long j, long j2) throws SSLException {
        synchronized (this.this$0) {
            try {
                if (ReferenceCountedOpenSslEngine.access$400(this.this$0)) {
                    throw new SSLException("Already closed");
                }
                this.creationTime = j;
                OpenSslSessionId openSslSessionId = this.id;
                OpenSslSessionId openSslSessionId2 = OpenSslSessionId.NULL_ID;
                if (openSslSessionId == openSslSessionId2) {
                    if (bArr != null) {
                        openSslSessionId2 = new OpenSslSessionId(bArr);
                    }
                    this.id = openSslSessionId2;
                }
                this.cipher = ReferenceCountedOpenSslEngine.access$1000(this.this$0, str);
                this.protocol = str2;
                if (ReferenceCountedOpenSslEngine.access$200(this.this$0)) {
                    if (ReferenceCountedOpenSslEngine.access$1100(bArr3)) {
                        this.peerCerts = EmptyArrays.EMPTY_CERTIFICATES;
                        this.x509PeerCerts = EmptyArrays.EMPTY_JAVAX_X509_CERTIFICATES;
                    } else {
                        this.peerCerts = new Certificate[bArr3.length];
                        this.x509PeerCerts = new X509Certificate[bArr3.length];
                        initCerts(bArr3, 0);
                    }
                } else if (ReferenceCountedOpenSslEngine.access$1200(bArr2)) {
                    this.peerCerts = EmptyArrays.EMPTY_CERTIFICATES;
                    this.x509PeerCerts = EmptyArrays.EMPTY_JAVAX_X509_CERTIFICATES;
                } else if (ReferenceCountedOpenSslEngine.access$1100(bArr3)) {
                    this.peerCerts = new Certificate[]{new LazyX509Certificate(bArr2)};
                    this.x509PeerCerts = new X509Certificate[]{new LazyJavaxX509Certificate(bArr2)};
                } else {
                    Certificate[] certificateArr = new Certificate[bArr3.length + 1];
                    this.peerCerts = certificateArr;
                    this.x509PeerCerts = new X509Certificate[bArr3.length + 1];
                    certificateArr[0] = new LazyX509Certificate(bArr2);
                    this.x509PeerCerts[0] = new LazyJavaxX509Certificate(bArr2);
                    initCerts(bArr3, 1);
                }
                ReferenceCountedOpenSslEngine.access$1300(this.this$0);
                ReferenceCountedOpenSslEngine.access$1402(this.this$0, ReferenceCountedOpenSslEngine$HandshakeState.FINISHED);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // javax.net.ssl.SSLSession
    public void invalidate() {
        synchronized (this.this$0) {
            this.valid = false;
            this.sessionContext.removeFromCache(this.id);
        }
    }

    @Override // javax.net.ssl.SSLSession
    public boolean isValid() {
        boolean z;
        synchronized (this.this$0) {
            try {
                z = this.valid || this.sessionContext.isInCache(this.id);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // javax.net.ssl.SSLSession
    public void putValue(String str, Object obj) {
        Object objPut;
        ObjectUtil.checkNotNull(str, "name");
        ObjectUtil.checkNotNull(obj, "value");
        synchronized (this) {
            try {
                Map map = this.values;
                if (map == null) {
                    map = new HashMap(2);
                    this.values = map;
                }
                objPut = map.put(str, obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj instanceof SSLSessionBindingListener) {
            ((SSLSessionBindingListener) obj).valueBound(newSSLSessionBindingEvent(str));
        }
        notifyUnbound(objPut, str);
    }

    @Override // javax.net.ssl.SSLSession
    public void removeValue(String str) {
        ObjectUtil.checkNotNull(str, "name");
        synchronized (this) {
            try {
                Map<String, Object> map = this.values;
                if (map == null) {
                    return;
                }
                notifyUnbound(map.remove(str), str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.netty.handler.ssl.OpenSslSession
    public OpenSslSessionId sessionId() {
        OpenSslSessionId openSslSessionId;
        byte[] sessionId;
        synchronized (this.this$0) {
            try {
                if (this.id == OpenSslSessionId.NULL_ID && !ReferenceCountedOpenSslEngine.access$400(this.this$0) && (sessionId = SSL.getSessionId(ReferenceCountedOpenSslEngine.access$500(this.this$0))) != null) {
                    this.id = new OpenSslSessionId(sessionId);
                }
                openSslSessionId = this.id;
            } catch (Throwable th) {
                throw th;
            }
        }
        return openSslSessionId;
    }

    @Override // io.netty.handler.ssl.OpenSslSession
    public void setLocalCertificate(Certificate[] certificateArr) {
        this.localCertificateChain = certificateArr;
    }

    @Override // io.netty.handler.ssl.OpenSslSession
    public void setSessionId(OpenSslSessionId openSslSessionId) {
        synchronized (this.this$0) {
            try {
                if (this.id == OpenSslSessionId.NULL_ID) {
                    this.id = openSslSessionId;
                    this.creationTime = System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return "DefaultOpenSslSession{sessionContext=" + this.sessionContext + ", id=" + this.id + '}';
    }

    @Override // io.netty.handler.ssl.OpenSslSession
    public void tryExpandApplicationBufferSize(int i) {
        if (i > ReferenceCountedOpenSslEngine.MAX_PLAINTEXT_LENGTH) {
            int i2 = this.applicationBufferSize;
            int i3 = ReferenceCountedOpenSslEngine.MAX_RECORD_SIZE;
            if (i2 != i3) {
                this.applicationBufferSize = i3;
            }
        }
    }

    @Override // io.netty.handler.ssl.OpenSslSession
    public OpenSslSessionContext getSessionContext() {
        return this.sessionContext;
    }
}
