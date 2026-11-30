package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ConnectionSpec$Builder {
    private String[] cipherSuites;
    private boolean supportsTlsExtensions;
    private boolean tls;
    private String[] tlsVersions;

    public ConnectionSpec$Builder(ConnectionSpec connectionSpec) {
        connectionSpec.getClass();
        this.tls = connectionSpec.isTls();
        this.cipherSuites = ConnectionSpec.access$getCipherSuitesAsString$p(connectionSpec);
        this.tlsVersions = ConnectionSpec.access$getTlsVersionsAsString$p(connectionSpec);
        this.supportsTlsExtensions = connectionSpec.supportsTlsExtensions();
    }

    public final ConnectionSpec$Builder allEnabledCipherSuites() {
        if (this.tls) {
            this.cipherSuites = null;
            return this;
        }
        xm5.a("no cipher suites for cleartext connections");
        return null;
    }

    public final ConnectionSpec$Builder allEnabledTlsVersions() {
        if (this.tls) {
            this.tlsVersions = null;
            return this;
        }
        xm5.a("no TLS versions for cleartext connections");
        return null;
    }

    public final ConnectionSpec build() {
        return new ConnectionSpec(this.tls, this.supportsTlsExtensions, this.cipherSuites, this.tlsVersions);
    }

    public final ConnectionSpec$Builder cipherSuites(CipherSuite... cipherSuiteArr) {
        cipherSuiteArr.getClass();
        if (!this.tls) {
            xm5.a("no cipher suites for cleartext connections");
            return null;
        }
        ArrayList arrayList = new ArrayList(cipherSuiteArr.length);
        for (CipherSuite cipherSuite : cipherSuiteArr) {
            arrayList.add(cipherSuite.javaName());
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        return cipherSuites((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final String[] getCipherSuites$okhttp() {
        return this.cipherSuites;
    }

    public final boolean getSupportsTlsExtensions$okhttp() {
        return this.supportsTlsExtensions;
    }

    public final boolean getTls$okhttp() {
        return this.tls;
    }

    public final String[] getTlsVersions$okhttp() {
        return this.tlsVersions;
    }

    public final void setCipherSuites$okhttp(String[] strArr) {
        this.cipherSuites = strArr;
    }

    public final void setSupportsTlsExtensions$okhttp(boolean z) {
        this.supportsTlsExtensions = z;
    }

    public final void setTls$okhttp(boolean z) {
        this.tls = z;
    }

    public final void setTlsVersions$okhttp(String[] strArr) {
        this.tlsVersions = strArr;
    }

    public final ConnectionSpec$Builder supportsTlsExtensions(boolean z) {
        if (this.tls) {
            this.supportsTlsExtensions = z;
            return this;
        }
        xm5.a("no TLS extensions for cleartext connections");
        return null;
    }

    public final ConnectionSpec$Builder tlsVersions(TlsVersion... tlsVersionArr) {
        tlsVersionArr.getClass();
        if (!this.tls) {
            xm5.a("no TLS versions for cleartext connections");
            return null;
        }
        ArrayList arrayList = new ArrayList(tlsVersionArr.length);
        for (TlsVersion tlsVersion : tlsVersionArr) {
            arrayList.add(tlsVersion.javaName());
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        return tlsVersions((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public ConnectionSpec$Builder(boolean z) {
        this.tls = z;
    }

    public final ConnectionSpec$Builder cipherSuites(String... strArr) {
        strArr.getClass();
        if (this.tls) {
            if (!(strArr.length == 0)) {
                this.cipherSuites = (String[]) strArr.clone();
                return this;
            }
            xm5.a("At least one cipher suite is required");
            return null;
        }
        xm5.a("no cipher suites for cleartext connections");
        return null;
    }

    public final ConnectionSpec$Builder tlsVersions(String... strArr) {
        strArr.getClass();
        if (this.tls) {
            if (!(strArr.length == 0)) {
                this.tlsVersions = (String[]) strArr.clone();
                return this;
            }
            xm5.a("At least one TLS version is required");
            return null;
        }
        xm5.a("no TLS versions for cleartext connections");
        return null;
    }
}
