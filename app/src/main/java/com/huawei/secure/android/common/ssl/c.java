package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.ContextUtil;
import com.huawei.secure.android.common.ssl.util.e;
import com.huawei.secure.android.common.ssl.util.h;
import defpackage.lj5;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c implements X509TrustManager {
    private static final String c = "WebViewX509TrustManger";
    private X509Certificate a;
    private List<X509TrustManager> b = new ArrayList();

    public c(Context context) {
        if (context == null) {
            lj5.a("WebViewX509TrustManger context is null");
            throw null;
        }
        ContextUtil.setContext(context);
        X509Certificate x509CertificateB = new h(context).b();
        this.a = x509CertificateB;
        if (x509CertificateB != null) {
            return;
        }
        lj5.a("WebViewX509TrustManger cannot get cbg root ca");
        throw null;
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        e.c(c, "checkClientTrusted");
        if (this.b.isEmpty()) {
            throw new CertificateException("checkClientTrusted CertificateException");
        }
        this.b.get(0).checkClientTrusted(x509CertificateArr, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        e.c(c, "checkServerTrusted");
        boolean zA = false;
        for (int i = 0; i < x509CertificateArr.length; i++) {
            e.a(c, "checkServerTrusted " + i + " : " + x509CertificateArr[i].getIssuerDN().getName());
        }
        X509Certificate[] x509CertificateArr2 = new X509Certificate[x509CertificateArr.length];
        for (int i2 = 0; i2 < x509CertificateArr.length; i2++) {
            x509CertificateArr2[i2] = x509CertificateArr[(x509CertificateArr.length - 1) - i2];
        }
        CertificateException certificateException = new CertificateException("CBG root CA CertificateException");
        try {
            zA = com.huawei.secure.android.common.ssl.util.b.a(this.a, x509CertificateArr2);
        } catch (InvalidKeyException e) {
            e.b(c, "checkServerTrusted InvalidKeyException: " + e.getMessage());
        } catch (NoSuchAlgorithmException e2) {
            e.b(c, "checkServerTrusted NoSuchAlgorithmException: " + e2.getMessage());
        } catch (NoSuchProviderException e3) {
            e.b(c, "checkServerTrusted NoSuchProviderException: " + e3.getMessage());
        } catch (SignatureException e4) {
            e.b(c, "checkServerTrusted SignatureException: " + e4.getMessage());
        } catch (CertificateException e5) {
            certificateException = e5;
            e.b(c, "checkServerTrusted CertificateException: " + certificateException.getMessage());
        }
        if (!zA) {
            throw certificateException;
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<X509TrustManager> it = this.b.iterator();
            while (it.hasNext()) {
                arrayList.addAll(Arrays.asList(it.next().getAcceptedIssuers()));
            }
            return (X509Certificate[]) arrayList.toArray(new X509Certificate[arrayList.size()]);
        } catch (Exception e) {
            e.b(c, "getAcceptedIssuers exception : " + e.getMessage());
            return new X509Certificate[0];
        }
    }
}
