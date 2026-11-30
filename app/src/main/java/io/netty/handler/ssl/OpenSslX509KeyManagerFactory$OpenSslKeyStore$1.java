package io.netty.handler.ssl;

import io.netty.internal.tcnative.SSL;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class OpenSslX509KeyManagerFactory$OpenSslKeyStore$1 extends KeyStoreSpi {
    private final Date creationDate = new Date();
    final /* synthetic */ X509Certificate[] val$certificateChain;
    final /* synthetic */ boolean val$keyless;

    public OpenSslX509KeyManagerFactory$OpenSslKeyStore$1(boolean z, X509Certificate[] x509CertificateArr) {
        this.val$keyless = z;
        this.val$certificateChain = x509CertificateArr;
    }

    @Override // java.security.KeyStoreSpi
    public Enumeration<String> engineAliases() {
        return Collections.enumeration(Collections.singleton("key"));
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineContainsAlias(String str) {
        return "key".equals(str);
    }

    @Override // java.security.KeyStoreSpi
    public void engineDeleteEntry(String str) throws KeyStoreException {
        throw new KeyStoreException("Not supported");
    }

    @Override // java.security.KeyStoreSpi
    public Certificate engineGetCertificate(String str) {
        if (engineContainsAlias(str)) {
            return this.val$certificateChain[0];
        }
        return null;
    }

    @Override // java.security.KeyStoreSpi
    public String engineGetCertificateAlias(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            return null;
        }
        for (X509Certificate x509Certificate : this.val$certificateChain) {
            if (x509Certificate.equals(certificate)) {
                return "key";
            }
        }
        return null;
    }

    @Override // java.security.KeyStoreSpi
    public Certificate[] engineGetCertificateChain(String str) {
        if (engineContainsAlias(str)) {
            return (X509Certificate[]) this.val$certificateChain.clone();
        }
        return null;
    }

    @Override // java.security.KeyStoreSpi
    public Date engineGetCreationDate(String str) {
        if (engineContainsAlias(str)) {
            return this.creationDate;
        }
        return null;
    }

    @Override // java.security.KeyStoreSpi
    public Key engineGetKey(String str, char[] cArr) throws UnrecoverableKeyException {
        long jLoadPrivateKeyFromEngine;
        String str2 = null;
        if (!engineContainsAlias(str)) {
            return null;
        }
        if (this.val$keyless) {
            jLoadPrivateKeyFromEngine = 0;
        } else {
            if (cArr != null) {
                try {
                    str2 = new String(cArr);
                } catch (Exception e) {
                    UnrecoverableKeyException unrecoverableKeyException = new UnrecoverableKeyException("Unable to load key from engine");
                    unrecoverableKeyException.initCause(e);
                    throw unrecoverableKeyException;
                }
            }
            jLoadPrivateKeyFromEngine = SSL.loadPrivateKeyFromEngine(str, str2);
        }
        return new OpenSslPrivateKey(jLoadPrivateKeyFromEngine);
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineIsCertificateEntry(String str) {
        return engineContainsAlias(str);
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineIsKeyEntry(String str) {
        return engineContainsAlias(str);
    }

    @Override // java.security.KeyStoreSpi
    public void engineLoad(InputStream inputStream, char[] cArr) {
        if (inputStream == null || cArr == null) {
            return;
        }
        p71.a();
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        throw new KeyStoreException("Not supported");
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        throw new KeyStoreException("Not supported");
    }

    @Override // java.security.KeyStoreSpi
    public int engineSize() {
        return 1;
    }

    @Override // java.security.KeyStoreSpi
    public void engineStore(OutputStream outputStream, char[] cArr) {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
        throw new KeyStoreException("Not supported");
    }
}
