package io.netty.handler.ssl;

import io.netty.internal.tcnative.SSLSession;
import io.netty.util.ResourceLeakDetector;
import io.netty.util.ResourceLeakDetectorFactory;
import io.netty.util.ResourceLeakTracker;
import io.netty.util.internal.EmptyArrays;
import java.security.Principal;
import java.security.cert.Certificate;
import javax.net.ssl.SSLSessionContext;
import javax.security.cert.X509Certificate;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class OpenSslSessionCache$NativeSslSession implements OpenSslSession {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final ResourceLeakDetector<OpenSslSessionCache$NativeSslSession> LEAK_DETECTOR = ResourceLeakDetectorFactory.instance().newResourceLeakDetector(OpenSslSessionCache$NativeSslSession.class);
    private final long creationTime;
    private boolean freed;
    private final OpenSslSessionId id;
    private volatile long lastAccessedTime;
    private final ResourceLeakTracker<OpenSslSessionCache$NativeSslSession> leakTracker;
    private final String peerHost;
    private final int peerPort;
    private final long session;
    private final long timeout;
    private volatile boolean valid;

    public OpenSslSessionCache$NativeSslSession(long j, String str, int i, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.creationTime = jCurrentTimeMillis;
        this.lastAccessedTime = jCurrentTimeMillis;
        this.valid = true;
        this.session = j;
        this.peerHost = str;
        this.peerPort = i;
        this.timeout = j2;
        this.id = new OpenSslSessionId(SSLSession.getSessionId(j));
        this.leakTracker = LEAK_DETECTOR.track(this);
    }

    public void close() {
        this.freed = true;
        invalidate();
        ResourceLeakTracker<OpenSslSessionCache$NativeSslSession> resourceLeakTracker = this.leakTracker;
        if (resourceLeakTracker != null) {
            resourceLeakTracker.close(this);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OpenSslSession) {
            return this.id.equals(((OpenSslSession) obj).sessionId());
        }
        return false;
    }

    public synchronized void free() {
        close();
        SSLSession.free(this.session);
    }

    @Override // javax.net.ssl.SSLSession
    public int getApplicationBufferSize() {
        return ReferenceCountedOpenSslEngine.MAX_PLAINTEXT_LENGTH;
    }

    @Override // javax.net.ssl.SSLSession
    public String getCipherSuite() {
        return null;
    }

    @Override // javax.net.ssl.SSLSession
    public long getCreationTime() {
        return this.creationTime;
    }

    @Override // javax.net.ssl.SSLSession
    public byte[] getId() {
        return this.id.cloneBytes();
    }

    @Override // javax.net.ssl.SSLSession
    public long getLastAccessedTime() {
        return this.lastAccessedTime;
    }

    @Override // javax.net.ssl.SSLSession
    public Certificate[] getLocalCertificates() {
        throw new UnsupportedOperationException();
    }

    @Override // javax.net.ssl.SSLSession
    public Principal getLocalPrincipal() {
        throw new UnsupportedOperationException();
    }

    @Override // javax.net.ssl.SSLSession
    public int getPacketBufferSize() {
        return ReferenceCountedOpenSslEngine.MAX_RECORD_SIZE;
    }

    @Override // javax.net.ssl.SSLSession
    public X509Certificate[] getPeerCertificateChain() {
        throw new UnsupportedOperationException();
    }

    @Override // javax.net.ssl.SSLSession
    public Certificate[] getPeerCertificates() {
        throw new UnsupportedOperationException();
    }

    @Override // javax.net.ssl.SSLSession
    public String getPeerHost() {
        return this.peerHost;
    }

    @Override // javax.net.ssl.SSLSession
    public int getPeerPort() {
        return this.peerPort;
    }

    @Override // javax.net.ssl.SSLSession
    public Principal getPeerPrincipal() {
        throw new UnsupportedOperationException();
    }

    @Override // javax.net.ssl.SSLSession
    public String getProtocol() {
        return null;
    }

    @Override // javax.net.ssl.SSLSession
    public /* bridge */ /* synthetic */ SSLSessionContext getSessionContext() {
        return getSessionContext();
    }

    @Override // javax.net.ssl.SSLSession
    public Object getValue(String str) {
        return null;
    }

    @Override // javax.net.ssl.SSLSession
    public String[] getValueNames() {
        return EmptyArrays.EMPTY_STRINGS;
    }

    @Override // io.netty.handler.ssl.OpenSslSession
    public void handshakeFinished(byte[] bArr, String str, String str2, byte[] bArr2, byte[][] bArr3, long j, long j2) {
        throw new UnsupportedOperationException();
    }

    public int hashCode() {
        return this.id.hashCode();
    }

    @Override // javax.net.ssl.SSLSession
    public void invalidate() {
        this.valid = false;
    }

    public boolean isValid(long j) {
        return this.creationTime + this.timeout >= j && this.valid;
    }

    @Override // javax.net.ssl.SSLSession
    public void putValue(String str, Object obj) {
        throw new UnsupportedOperationException();
    }

    public long session() {
        return this.session;
    }

    @Override // io.netty.handler.ssl.OpenSslSession
    public OpenSslSessionId sessionId() {
        return this.id;
    }

    @Override // io.netty.handler.ssl.OpenSslSession
    public void setLocalCertificate(Certificate[] certificateArr) {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.handler.ssl.OpenSslSession
    public void setSessionId(OpenSslSessionId openSslSessionId) {
        throw new UnsupportedOperationException();
    }

    public boolean shouldBeSingleUse() {
        return SSLSession.shouldBeSingleUse(this.session);
    }

    @Override // io.netty.handler.ssl.OpenSslSession
    public void tryExpandApplicationBufferSize(int i) {
        throw new UnsupportedOperationException();
    }

    public boolean upRef() {
        return SSLSession.upRef(this.session);
    }

    public void updateLastAccessedTime() {
        this.lastAccessedTime = System.currentTimeMillis();
    }

    @Override // io.netty.handler.ssl.OpenSslSession
    public OpenSslSessionContext getSessionContext() {
        return null;
    }

    @Override // javax.net.ssl.SSLSession
    public boolean isValid() {
        return isValid(System.currentTimeMillis());
    }

    @Override // javax.net.ssl.SSLSession
    public void removeValue(String str) {
    }
}
