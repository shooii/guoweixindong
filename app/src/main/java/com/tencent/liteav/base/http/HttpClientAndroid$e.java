package com.tencent.liteav.base.http;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HttpClientAndroid$e {
    long a;
    String b;
    String c;
    byte[] d;
    Map<String, String> e;
    int f;
    String g;
    boolean h;
    String i;
    byte[] j;
    byte[] k;

    public HttpClientAndroid$e(String str, String str2, byte[] bArr, Map<String, String> map, boolean z, String str3, byte[] bArr2, byte[] bArr3) {
        this.b = str;
        this.c = str2;
        this.d = bArr;
        this.e = map;
        this.f = 0;
        this.g = "";
        this.h = z;
        this.i = str3;
        this.j = bArr2;
        this.k = bArr3;
    }

    public final boolean a() {
        if (TextUtils.isEmpty(this.b)) {
            return false;
        }
        return this.b.startsWith("http://") || this.b.startsWith("https://");
    }

    public final boolean b() {
        byte[] bArr = this.d;
        return bArr != null && bArr.length > 0;
    }

    public final boolean c() {
        return "POST".equals(d()) || "PUT".equals(d());
    }

    public final String d() {
        if (TextUtils.isEmpty(this.c)) {
            return "";
        }
        if ("POST".equalsIgnoreCase(this.c)) {
            return "POST";
        }
        if ("GET".equalsIgnoreCase(this.c)) {
            return "GET";
        }
        return "PUT".equalsIgnoreCase(this.c) ? "PUT" : "";
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{requestId=");
        sb.append(this.a);
        sb.append(", url='");
        sb.append(this.b);
        sb.append("', method='");
        sb.append(this.c);
        sb.append("', body.size=");
        sb.append(b() ? this.d.length : 0);
        sb.append(", headers=");
        sb.append(this.e);
        sb.append(", autoRedirect=");
        sb.append(this.h);
        sb.append('}');
        return sb.toString();
    }

    public HttpClientAndroid$e(String str, String str2, byte[] bArr, Map<String, String> map, boolean z) {
        this(str, str2, bArr, map, z, "", null, null);
    }
}
