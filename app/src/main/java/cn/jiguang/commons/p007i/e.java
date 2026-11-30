package cn.jiguang.commons.p007i;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import cn.jiguang.commons.L.ad;
import cn.jiguang.commons.L.h;
import cn.jiguang.commons.p005g.n;
import cn.jiguang.commons.p009k.c;
import cn.jiguang.commons.p009k.d;
import cn.jiguang.commons.p010l.ai;
import cn.jiguang.commons.p010l.aj;
import cn.jiguang.commons.w.a;
import com.amap.api.services.core.AMapException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class e {
    public static String a;
    private static String c;
    private static String d;
    private static String e;
    private static String f;
    private static String g;
    private static String h;
    private static String i;

    private static String a(Context context) {
        if (context == null) {
            return "";
        }
        try {
            String str = f;
            if (str != null) {
                return str;
            }
            f = "";
            String strD = ad.d("AVy8x+cBVze9OKJHZKioHyNDBGqtEllVM4dvG69zMJc=");
            if (TextUtils.isEmpty(strD)) {
                return "";
            }
            Intent intent = new Intent(strD);
            String strD2 = ad.d("8lAhWp7NB89J3VIJU4lIGQtLf0YkfPcfFvWDnnGUuiQ=");
            if (TextUtils.isEmpty(strD2)) {
                return "";
            }
            String strD3 = ad.d("8lAhWp7NB89J3VIJU4lIGQnPwmB8zgbENyN+gUA8dpRI7pO4GGAXufB+HCPmLRg7bL9N6o9V3Rxxk98J3lyy6g==");
            if (TextUtils.isEmpty(strD3)) {
                return "";
            }
            ComponentName componentName = new ComponentName(strD2, strD3);
            Intent intent2 = new Intent(intent);
            intent2.setComponent(componentName);
            a.d("IDUtils", "start to bind did service.");
            d dVar = new d();
            boolean zBindService = context.bindService(intent2, dVar, 1);
            if (zBindService) {
                try {
                    String strA = new c((IBinder) dVar.a.take()).a();
                    a.a("IDUtils", "asus ids-oa; " + strA);
                    f = strA;
                    if (!zBindService) {
                        return strA;
                    }
                    a.d("IDUtils", "start to unbind did service");
                    context.unbindService(dVar);
                    return strA;
                } catch (Throwable th) {
                    try {
                        a.f("IDUtils", "get asus ids-oa error: " + th.getMessage());
                        return "";
                    } finally {
                        if (zBindService) {
                            a.d("IDUtils", "start to unbind did service");
                            context.unbindService(dVar);
                        }
                    }
                }
            }
        } catch (Exception e2) {
            a.f("IDUtils", "asus getAdvertisingIdInfo Exception: " + e2.toString());
        }
        return "";
    }

    public static String c() {
        try {
            Context contextA = h.a();
            String strD = n.a().d(AMapException.CODE_AMAP_NOT_SUPPORT_HTTPS, false);
            if (TextUtils.isEmpty(strD)) {
                return "";
            }
            String strD2 = ad.d("KACzk43fXSu6fNDY3NHiRg==");
            String strD3 = ad.d("1uhzqUdzasJ2ZR3KEL+MzQ==");
            if (TextUtils.isEmpty(strD2) || !strD.toLowerCase().equals(strD2)) {
                if (TextUtils.isEmpty(strD3) || !strD.toLowerCase().equals(strD3)) {
                    String strD4 = ad.d("abElWL6JFOA3DmtpsVXe5g==");
                    String strD5 = ad.d("qqDQS9ZdTx8AkhCp5nUUmQ==");
                    if ((!TextUtils.isEmpty(strD4) && strD.toLowerCase().equals(strD4)) || (!TextUtils.isEmpty(strD5) && strD.toLowerCase().equals(strD5))) {
                        return k(contextA);
                    }
                    String strD6 = ad.d("ZCUqO8ru60AnJTvdxNftwg==");
                    if (!TextUtils.isEmpty(strD6) && strD.toLowerCase().equals(strD6)) {
                        return j(contextA);
                    }
                    String strD7 = ad.d("Sqo/G40afBQEk/ThxiHCDA==");
                    if (!TextUtils.isEmpty(strD7) && strD.toLowerCase().equals(strD7)) {
                        return g(contextA);
                    }
                    String strD8 = ad.d("Fl44OKc45ZSCqG4pxdgAdA==");
                    if (!TextUtils.isEmpty(strD8) && strD.toLowerCase().equals(strD8)) {
                        return i(contextA);
                    }
                    String strD9 = ad.d("v4ibuvMAw0xxYGyCW947bw==");
                    String strD10 = ad.d("lJTl9z+ZycJlu+D6qavE9g==");
                    if ((!TextUtils.isEmpty(strD9) && strD.toLowerCase().equals(strD9)) || (!TextUtils.isEmpty(strD10) && strD.toLowerCase().equals(strD10))) {
                        return e(contextA);
                    }
                    String strD11 = ad.d("7UUoz3VX0wN8BuYNQ77o2g==");
                    if (!TextUtils.isEmpty(strD11) && strD.toLowerCase().equals(strD11)) {
                        return f(contextA);
                    }
                    String strD12 = ad.d("NftKgs8fjwuVYJ3VslncvA==");
                    String strD13 = ad.d("Wq1559o9+HHChTmry59Bkg==");
                    if ((!TextUtils.isEmpty(strD12) && strD.toLowerCase().equals(strD12)) || (!TextUtils.isEmpty(strD13) && strD.toLowerCase().equals(strD13))) {
                        return m(contextA);
                    }
                    String strD14 = ad.d("fmTCWm9ViPlyzM8H0bOrgw==");
                    if (!TextUtils.isEmpty(strD14) && strD.toLowerCase().equals(strD14)) {
                        return a(contextA);
                    }
                    String strD15 = ad.d("bbyVCf9F4jMXWPUAeT3frw==");
                    if (!TextUtils.isEmpty(strD15) && strD.toLowerCase().equals(strD15)) {
                        return l(contextA);
                    }
                    String strD16 = ad.d("0kbg5dLQpyr1z+M/7Qkp7A==");
                    if ((!TextUtils.isEmpty(strD16) && strD.toLowerCase().equals(strD16)) || cn.jiguang.commons.t.a.a()) {
                        return d(contextA);
                    }
                    String strD17 = ad.d("7kOXkVyi2CnACIIN3msOQg==");
                    if ((!TextUtils.isEmpty(strD17) && strD.toLowerCase().equals(strD17)) || cn.jiguang.commons.t.a.c()) {
                        return h(contextA);
                    }
                    a.f("IDUtils", "not supported this device: " + strD);
                    return "";
                }
            }
            return c(contextA);
        } catch (Throwable th) {
            a.f("IDUtils", "getIdsByLocal failed:" + th.getMessage());
        }
    }

    private static String d(Context context) {
        String str = h;
        if (str != null) {
            return str;
        }
        String strA = new cn.jiguang.commons.t.c(context).a();
        h = strA;
        String str2 = TextUtils.isEmpty(strA) ? "" : h;
        h = str2;
        return str2;
    }

    private static String e(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            return new cn.jiguang.commons.n.d(context).a();
        } catch (Throwable th) {
            a.f("IDUtils", "getVivoIds err: " + th.getMessage());
            return jSONObject.toString();
        }
    }

    private static String f(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            return new cn.jiguang.commons.o.c(context).a();
        } catch (Throwable th) {
            a.f("IDUtils", "getNubiaIds err: " + th.getMessage());
            return jSONObject.toString();
        }
    }

    private static String g(Context context) {
        try {
            String str = e;
            if (str != null) {
                return str;
            }
            String strD = ad.d("qFFOesfckPwVmbfqzGl5oG9IMWwJa4PjDfKEUokUsrU=");
            if (TextUtils.isEmpty(strD)) {
                return "";
            }
            e = "";
            String strD2 = ad.d("qFFOesfckPwVmbfqzGl5oOMkBF5tSSPHMYAiT/owwSwoCrUg5HXoJRYDJrCupV3K");
            if (TextUtils.isEmpty(strD2)) {
                return "";
            }
            Intent intent = new Intent(strD2);
            intent.setPackage(strD);
            String strD3 = ad.d("/3gurUKcGzqF8/YMsL45D9RvCsSd5y5lQDTuvU2S5vtG2aMIkkluUNr+NKF2loi0");
            if (TextUtils.isEmpty(strD3)) {
                return "";
            }
            intent.setAction(strD3);
            cn.jiguang.commons.p.c cVar = new cn.jiguang.commons.p.c();
            boolean zBindService = context.bindService(intent, cVar, 1);
            if (zBindService) {
                try {
                    String strA = new cn.jiguang.commons.p.a((IBinder) cVar.a.take()).a(context);
                    a.a("IDUtils", "oppo ids-oa: " + strA);
                    e = strA;
                    if (!zBindService) {
                        return strA;
                    }
                    context.unbindService(cVar);
                    return strA;
                } catch (Throwable th) {
                    try {
                        a.f("IDUtils", "get oppo ids-oa error: " + th.getMessage());
                        return "";
                    } finally {
                        if (zBindService) {
                            context.unbindService(cVar);
                        }
                    }
                }
            }
            a.f("IDUtils", "oppo service bind failed");
        } catch (Exception e2) {
            a.f("IDUtils", "oppo getAdvertisingIdInfo Exception: " + e2.toString());
        }
        return "";
    }

    private static String h(Context context) {
        String str = i;
        if (str != null) {
            return str;
        }
        String strA = new cn.jiguang.commons.t.c(context).a();
        i = strA;
        String str2 = TextUtils.isEmpty(strA) ? "" : i;
        i = str2;
        return str2;
    }

    private static String i(Context context) {
        try {
            String str = d;
            if (str != null) {
                return str;
            }
            String strD = ad.d("NZZdxIY39aBpJdeuRJ0VLp5xPlLZJqfiSSPak26ACVtSyGK74B1pfv+DoniV/u8H");
            if (TextUtils.isEmpty(strD)) {
                return "";
            }
            d = "";
            String strD2 = ad.d("NZZdxIY39aBpJdeuRJ0VLp5xPlLZJqfiSSPak26ACVsaSg3goTgfCOA0dOFWjVLPc7dVv4XHGL0Dk7MQTYMVQw==");
            if (TextUtils.isEmpty(strD2)) {
                return "";
            }
            Intent intent = new Intent();
            intent.setClassName(strD, strD2);
            cn.jiguang.commons.q.c cVar = new cn.jiguang.commons.q.c();
            boolean zBindService = context.bindService(intent, cVar, 1);
            if (zBindService) {
                try {
                    String strA = new cn.jiguang.commons.q.a((IBinder) cVar.a.take()).a(context);
                    a.a("IDUtils", "sumsuang ids-oa:" + strA);
                    d = strA;
                    if (!zBindService) {
                        return strA;
                    }
                    context.unbindService(cVar);
                    return strA;
                } catch (Throwable th) {
                    try {
                        a.f("IDUtils", "get sumsung Ids-oa error: " + th.getMessage());
                        return "";
                    } finally {
                        if (zBindService) {
                            context.unbindService(cVar);
                        }
                    }
                }
            }
            a.f("IDUtils", "sumsung service bind failed");
        } catch (Exception e2) {
            a.f("IDUtils", "sumsung getAdvertisingIdInfo Exception: " + e2.toString());
        }
        return "";
    }

    private static String j(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            cn.jiguang.commons.r.d dVar = new cn.jiguang.commons.r.d(context);
            dVar.a("");
            return dVar.a();
        } catch (Throwable th) {
            a.f("IDUtils", "getVivoIds err: " + th.getMessage());
            return jSONObject.toString();
        }
    }

    private static String k(Context context) {
        return cn.jiguang.commons.s.a.a(context);
    }

    private static String l(Context context) {
        String str = g;
        if (str != null) {
            return str;
        }
        String strA = new cn.jiguang.commons.t.c(context).a();
        g = strA;
        String str2 = TextUtils.isEmpty(strA) ? "" : g;
        g = str2;
        return str2;
    }

    private static String m(Context context) {
        try {
            String str = c;
            if (str != null) {
                return str;
            }
            String strD = ad.d("Mpy0fkBSw1N+kug2cBPj2YJ2JkldBoT0Hj8EbMwXMGU=");
            if (TextUtils.isEmpty(strD)) {
                return "";
            }
            c = "";
            String strD2 = ad.d("Mpy0fkBSw1N+kug2cBPj2dTFEwqSue3aUHyxqBhF0BWQuC1TiTYwRmpXbBFYowSK");
            if (TextUtils.isEmpty(strD2)) {
                return "";
            }
            Intent intent = new Intent(strD2);
            intent.setPackage(strD);
            cn.jiguang.commons.u.c cVar = new cn.jiguang.commons.u.c();
            boolean zBindService = context.bindService(intent, cVar, 1);
            if (zBindService) {
                try {
                    String strA = new cn.jiguang.commons.u.a((IBinder) cVar.a.take()).a();
                    a.a("IDUtils", "zui ids-oa:" + strA);
                    c = strA;
                    if (!zBindService) {
                        return strA;
                    }
                    context.unbindService(cVar);
                    return strA;
                } catch (Throwable th) {
                    try {
                        a.f("IDUtils", "get zui ids-oa error: " + th.getMessage());
                        return "";
                    } finally {
                        if (zBindService) {
                            context.unbindService(cVar);
                        }
                    }
                }
            }
            a.f("IDUtils", "zui service bind failed");
        } catch (Exception e2) {
            a.f("IDUtils", "zui getAdvertisingIdInfo Exception: " + e2.toString());
        }
        return "";
    }

    public static String a() {
        try {
            String strD = ad.d("+Fc+/S0DV5xukan0E/9N4RvXQpEI8h8+6y3k9NAvwjLhqIYeN+juscczCl6Sq6PxwLAq9CdDlLtmxsbD83akRg==");
            if (TextUtils.isEmpty(strD)) {
                return "";
            }
            Intent intent = new Intent(strD);
            String strD2 = ad.d("+Fc+/S0DV5xukan0E/9N4VArQdi8pEVBp8UquAC8VbE=");
            if (TextUtils.isEmpty(strD2)) {
                return "";
            }
            intent.setPackage(strD2);
            aj ajVar = new aj();
            if (h.a().bindService(intent, ajVar, 1)) {
                try {
                    if (ajVar.a) {
                        a.f("IDUtils", "google service repeat bind");
                        h.a().unbindService(ajVar);
                        return "";
                    }
                    String strD3 = new ai((IBinder) ajVar.c.take()).d();
                    a.a("IDUtils", "google ad id:" + strD3);
                    h.a().unbindService(ajVar);
                    return strD3;
                } catch (Throwable th) {
                    try {
                        a.f("IDUtils", "get google Ids by service error: " + th.getMessage());
                        return "";
                    } finally {
                        h.a().unbindService(ajVar);
                    }
                }
            }
            a.f("IDUtils", "google service bind failed");
        } catch (Throwable th2) {
            a.f("IDUtils", "google getAdvertisingIdInfo Exception: " + th2.toString());
        }
        return "";
    }

    private static String c(Context context) {
        if (context == null) {
            return "";
        }
        try {
            String str = a;
            if (str != null) {
                return str;
            }
            String strD = ad.d("CV+BUnOM9r9hBWkUu5oSnA==");
            if (TextUtils.isEmpty(strD)) {
                return "";
            }
            a = "";
            String strD2 = ad.d("axDZqud6H+CDQBXA/yBXOiEPy9gW6px8eLENPXdBlBHSZeanEgWxhi72s58AM6wZ");
            if (TextUtils.isEmpty(strD2)) {
                return "";
            }
            Intent intent = new Intent(strD2);
            intent.setPackage(strD);
            cn.jiguang.commons.m.c cVar = new cn.jiguang.commons.m.c();
            boolean zBindService = context.bindService(intent, cVar, 1);
            if (zBindService) {
                try {
                    String strD3 = new cn.jiguang.commons.m.a((IBinder) cVar.a.take()).d();
                    a.a("IDUtils", "hw ids-o:" + strD3);
                    a = strD3;
                    if (!zBindService) {
                        return strD3;
                    }
                    context.unbindService(cVar);
                    return strD3;
                } catch (Throwable th) {
                    try {
                        a.f("IDUtils", "hw get Ids-oa error: " + th.getMessage());
                        return "";
                    } finally {
                        if (zBindService) {
                            context.unbindService(cVar);
                        }
                    }
                }
            }
            a.f("IDUtils", "hw service bind failed");
        } catch (Throwable th2) {
            a.f("IDUtils", "hw getAdvertisingIdInfo Exception: " + th2.toString());
        }
        return "";
    }
}
