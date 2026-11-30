package com.amap.api.col.s;

import android.text.TextUtils;
import java.net.Proxy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class dm {
    private String d;
    private boolean e;
    private boolean f;
    dg$a j;
    int g = 20000;
    int h = 20000;
    Proxy i = null;
    private boolean a = false;
    private int b = 20000;
    private boolean c = true;
    private dm$a k = dm$a.NORMAL;
    private dm$b l = dm$b.FIRST_NONDEGRADE;

    private String a(String str) {
        byte[] bArrG = g();
        if (bArrG != null && bArrG.length != 0) {
            Map<String, String> mapE = e();
            HashMap<String, String> map = dg.e;
            if (map != null) {
                if (mapE != null) {
                    mapE.putAll(map);
                } else {
                    mapE = map;
                }
            }
            if (mapE != null) {
                String strA = dj.a(mapE);
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(str);
                stringBuffer.append("?");
                stringBuffer.append(strA);
                return stringBuffer.toString();
            }
        }
        return str;
    }

    private static String b(String str) {
        String str2;
        String strTrim = "";
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split("&");
                if (strArrSplit.length > 1) {
                    int length = strArrSplit.length;
                    int i = 0;
                    String str3 = "";
                    while (true) {
                        if (i >= length) {
                            str2 = "";
                            break;
                        }
                        str2 = strArrSplit[i];
                        if (str2.contains("sdkversion")) {
                            str3 = str2;
                        }
                        if (str2.contains("product")) {
                            break;
                        }
                        i++;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        String[] strArrSplit2 = str2.split("=");
                        if (strArrSplit2.length > 1) {
                            strTrim = strArrSplit2[1].trim();
                            if (!TextUtils.isEmpty(str3) && TextUtils.isEmpty(cm.a(strTrim))) {
                                String[] strArrSplit3 = str3.split("=");
                                if (strArrSplit3.length > 1) {
                                    cm.a(strTrim, strArrSplit3[1].trim());
                                }
                            }
                        }
                    }
                }
            }
            return strTrim;
        } catch (Throwable th) {
            cp.a(th, "ht", "pnfp");
            return strTrim;
        }
    }

    public boolean b_() {
        return this.c;
    }

    public String c() {
        return "";
    }

    public final void d(String str) {
        this.d = str;
    }

    public abstract Map<String, String> e();

    public abstract Map<String, String> f();

    public byte[] g() {
        return null;
    }

    public abstract String h();

    public String i() {
        return "";
    }

    public final String k() {
        return a(h());
    }

    public final String l() {
        return a(a());
    }

    public final int m() {
        return this.g;
    }

    public final Proxy n() {
        return this.i;
    }

    public final dm$a o() {
        return this.k;
    }

    public final boolean p() {
        return this.a;
    }

    public final void q() {
        this.a = true;
    }

    public final boolean r() {
        return this.f;
    }

    public final dg$a s() {
        return this.j;
    }

    public final dm$b t() {
        return this.l;
    }

    public final int u() {
        return this.b;
    }

    public final void v() {
        this.c = false;
    }

    public final String w() {
        return this.d;
    }

    public final boolean x() {
        return this.e;
    }

    public final String y() {
        String strC;
        try {
            strC = c();
            try {
                if (TextUtils.isEmpty(strC)) {
                    return this.a ? b(((dh) this).j()) : a(f());
                }
                return strC;
            } catch (Throwable th) {
                th = th;
                cp.a(th, "ht", "pnfr");
                return strC;
            }
        } catch (Throwable th2) {
            th = th2;
            strC = "";
        }
    }

    public final void c(int i) {
        this.b = i;
    }

    public String a() {
        return h();
    }

    public final void a(int i) {
        this.g = i;
    }

    public final void a(dm$a dm_a) {
        this.k = dm_a;
    }

    public final void a(dm$c dm_c) {
        this.f = dm_c == dm$c.HTTPS;
    }

    public final void a(dm$b dm_b) {
        this.l = dm_b;
    }

    private static String a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        try {
            if (map.containsKey("platinfo")) {
                return b(map.get("platinfo"));
            }
            return null;
        } catch (Throwable th) {
            cp.a(th, "ht", "pnfh");
            return null;
        }
    }

    public final void b(int i) {
        this.h = i;
    }
}
