package com.umeng.commonsdk.statistics.common;

import java.security.SecureRandom;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class f {
    private static final String a = "TLSv1.2";
    private static final String b = "TLSv1.3";
    private static volatile SSLSocketFactory c = null;
    private static volatile boolean d = false;

    public static void a(HttpsURLConnection httpsURLConnection) {
        SSLSocketFactory sSLSocketFactoryB;
        if (httpsURLConnection == null || (sSLSocketFactoryB = b()) == null) {
            return;
        }
        httpsURLConnection.setSSLSocketFactory(sSLSocketFactoryB);
    }

    private static SSLSocketFactory b() {
        if (!d) {
            synchronized (f.class) {
                try {
                    if (!d) {
                        c = c();
                        d = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    private static SSLSocketFactory c() {
        try {
            try {
                SSLContext sSLContext = SSLContext.getInstance(a);
                sSLContext.init(null, null, new SecureRandom());
                return new f$a(sSLContext.getSocketFactory());
            } catch (Throwable unused) {
                SSLContext sSLContext2 = SSLContext.getInstance("TLS");
                sSLContext2.init(null, null, new SecureRandom());
                return sSLContext2.getSocketFactory();
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static boolean a() {
        return true;
    }
}
