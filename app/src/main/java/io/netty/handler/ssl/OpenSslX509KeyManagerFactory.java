package io.netty.handler.ssl;

import defpackage.d43;
import io.netty.util.internal.ObjectUtil;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.KeyManagerFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class OpenSslX509KeyManagerFactory extends KeyManagerFactory {
    private final OpenSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi spi;

    private OpenSslX509KeyManagerFactory(OpenSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi openSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi) {
        super(openSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi, openSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi.kmf.getProvider(), openSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi.kmf.getAlgorithm());
        this.spi = openSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi;
    }

    public static OpenSslX509KeyManagerFactory newEngineBased(X509Certificate[] x509CertificateArr, String str) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, CertificateException, KeyStoreException {
        ObjectUtil.checkNotNull(x509CertificateArr, "certificateChain");
        OpenSslX509KeyManagerFactory$OpenSslKeyStore openSslX509KeyManagerFactory$OpenSslKeyStore = new OpenSslX509KeyManagerFactory$OpenSslKeyStore((X509Certificate[]) x509CertificateArr.clone(), false, null);
        openSslX509KeyManagerFactory$OpenSslKeyStore.load(null, null);
        OpenSslX509KeyManagerFactory openSslX509KeyManagerFactory = new OpenSslX509KeyManagerFactory();
        openSslX509KeyManagerFactory.init(openSslX509KeyManagerFactory$OpenSslKeyStore, str != null ? str.toCharArray() : null);
        return openSslX509KeyManagerFactory;
    }

    public static OpenSslX509KeyManagerFactory newKeyless(X509Certificate... x509CertificateArr) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, CertificateException, KeyStoreException {
        ObjectUtil.checkNotNull(x509CertificateArr, "certificateChain");
        OpenSslX509KeyManagerFactory$OpenSslKeyStore openSslX509KeyManagerFactory$OpenSslKeyStore = new OpenSslX509KeyManagerFactory$OpenSslKeyStore((X509Certificate[]) x509CertificateArr.clone(), true, null);
        openSslX509KeyManagerFactory$OpenSslKeyStore.load(null, null);
        OpenSslX509KeyManagerFactory openSslX509KeyManagerFactory = new OpenSslX509KeyManagerFactory();
        openSslX509KeyManagerFactory.init(openSslX509KeyManagerFactory$OpenSslKeyStore, null);
        return openSslX509KeyManagerFactory;
    }

    private static OpenSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi newOpenSslKeyManagerFactorySpi(String str, Provider provider) throws NoSuchAlgorithmException {
        if (str == null) {
            str = KeyManagerFactory.getDefaultAlgorithm();
        }
        return new OpenSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi(provider == null ? KeyManagerFactory.getInstance(str) : KeyManagerFactory.getInstance(str, provider));
    }

    public OpenSslKeyMaterialProvider newProvider() {
        return this.spi.newProvider();
    }

    public OpenSslX509KeyManagerFactory(Provider provider) {
        this(newOpenSslKeyManagerFactorySpi(provider));
    }

    public OpenSslX509KeyManagerFactory(String str, Provider provider) throws NoSuchAlgorithmException {
        this(newOpenSslKeyManagerFactorySpi(str, provider));
    }

    public OpenSslX509KeyManagerFactory() {
        this(newOpenSslKeyManagerFactorySpi(null));
    }

    private static OpenSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi newOpenSslKeyManagerFactorySpi(Provider provider) {
        try {
            return newOpenSslKeyManagerFactorySpi(null, provider);
        } catch (NoSuchAlgorithmException e) {
            d43.a(e);
            return null;
        }
    }

    public static OpenSslX509KeyManagerFactory newKeyless(InputStream inputStream) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, CertificateException, KeyStoreException {
        return newKeyless(SslContext.toX509Certificates(inputStream));
    }

    public static OpenSslX509KeyManagerFactory newKeyless(File file) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, CertificateException, KeyStoreException {
        return newKeyless(SslContext.toX509Certificates(file));
    }

    public static OpenSslX509KeyManagerFactory newEngineBased(File file, String str) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, CertificateException, KeyStoreException {
        return newEngineBased(SslContext.toX509Certificates(file), str);
    }
}
