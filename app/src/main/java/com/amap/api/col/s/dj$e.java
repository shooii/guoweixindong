package com.amap.api.col.s;

import android.text.TextUtils;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dj$e implements HostnameVerifier {
    private String a;
    private String b;

    private dj$e() {
    }

    public final void a(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(this.a) || !str.contains(":") || (strArrSplit = str.split(":")) == null || strArrSplit.length <= 0) {
            this.a = str;
        } else {
            this.a = strArrSplit[0];
        }
    }

    public final void b(String str) {
        this.b = str;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
        if (TextUtils.isEmpty(this.a)) {
            return !TextUtils.isEmpty(this.b) ? defaultHostnameVerifier.verify(this.b, sSLSession) : defaultHostnameVerifier.verify(str, sSLSession);
        }
        return this.a.equals(str);
    }

    public /* synthetic */ dj$e(byte b) {
        this();
    }

    public final String a() {
        return this.b;
    }
}
