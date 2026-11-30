package defpackage;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import java.net.Proxy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class fl5 {
    public String g;
    public boolean h;
    public boolean i;
    public int a = 20000;
    public int b = 20000;
    public Proxy c = null;
    public boolean d = false;
    public int e = 20000;
    public boolean f = true;
    public fl5$a j = fl5$a.NORMAL;
    public fl5$b k = fl5$b.FIRST_NONDEGRADE;

    public static String a(Map map) {
        if (map == null) {
            return null;
        }
        try {
            if (map.containsKey("platinfo")) {
                return n((String) map.get("platinfo"));
            }
            return null;
        } catch (Throwable th) {
            xj5.c(th, "ht", "pnfh");
            return null;
        }
    }

    public static String n(String str) {
        String str2;
        String strTrim = "";
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split(ContainerUtils.FIELD_DELIMITER);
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
                        String[] strArrSplit2 = str2.split(ContainerUtils.KEY_VALUE_DELIMITER);
                        if (strArrSplit2.length > 1) {
                            strTrim = strArrSplit2[1].trim();
                            if (!TextUtils.isEmpty(str3) && TextUtils.isEmpty(hj5.a(strTrim))) {
                                String[] strArrSplit3 = str3.split(ContainerUtils.KEY_VALUE_DELIMITER);
                                if (strArrSplit3.length > 1) {
                                    hj5.b(strTrim, strArrSplit3[1].trim());
                                }
                            }
                        }
                    }
                }
            }
            return strTrim;
        } catch (Throwable th) {
            xj5.c(th, "ht", "pnfp");
            return strTrim;
        }
    }

    public final void A() {
        this.d = true;
    }

    public final boolean B() {
        return this.i;
    }

    public final al5$a C() {
        return null;
    }

    public final fl5$b D() {
        return this.k;
    }

    public final int E() {
        return this.e;
    }

    public final void F() {
        this.f = false;
    }

    public final String G() {
        return this.g;
    }

    public final boolean H() {
        return this.h;
    }

    public final String I() {
        String strT;
        try {
            strT = t();
            try {
                if (TextUtils.isEmpty(strT)) {
                    return this.d ? n(((bl5) this).S()) : a(b());
                }
                return strT;
            } catch (Throwable th) {
                th = th;
                xj5.c(th, "ht", "pnfr");
                return strT;
            }
        } catch (Throwable th2) {
            th = th2;
            strT = "";
        }
    }

    public abstract Map b();

    public final void c(int i) {
        this.a = i;
    }

    public final void d(fl5$a fl5_a) {
        this.j = fl5_a;
    }

    public final void e(fl5$b fl5_b) {
        this.k = fl5_b;
    }

    public final void f(fl5$c fl5_c) {
        this.i = fl5_c == fl5$c.HTTPS;
    }

    public final void g(String str) {
        this.g = str;
    }

    public final void h(Proxy proxy) {
        this.c = proxy;
    }

    public final void i(boolean z) {
        this.h = z;
    }

    public abstract String j();

    public final String k(String str) {
        byte[] bArrR = r();
        if (bArrR != null && bArrR.length != 0) {
            Map mapQ = q();
            HashMap map = al5.e;
            if (map != null) {
                if (mapQ != null) {
                    mapQ.putAll(map);
                } else {
                    mapQ = map;
                }
            }
            if (mapQ != null) {
                String strG = dl5.g(mapQ);
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(str);
                stringBuffer.append("?");
                stringBuffer.append(strG);
                return stringBuffer.toString();
            }
        }
        return str;
    }

    public final void l(int i) {
        this.b = i;
    }

    public String m() {
        return j();
    }

    public final void o(int i) {
        this.e = i;
    }

    public boolean p() {
        return this.f;
    }

    public abstract Map q();

    public abstract byte[] r();

    public String s() {
        return "";
    }

    public String t() {
        return "";
    }

    public final String u() {
        return k(j());
    }

    public final String v() {
        return k(m());
    }

    public final int w() {
        return this.a;
    }

    public final Proxy x() {
        return this.c;
    }

    public final fl5$a y() {
        return this.j;
    }

    public final boolean z() {
        return this.d;
    }
}
