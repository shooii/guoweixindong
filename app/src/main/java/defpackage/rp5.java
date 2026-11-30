package defpackage;

import android.content.Context;
import com.umeng.analytics.pro.bv;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class rp5 {
    public static rp5 f;
    public al5 a;
    public Context b;
    public int c = xp5.j;
    public boolean d = false;
    public int e = 0;

    public rp5(Context context) {
        this.a = null;
        this.b = null;
        try {
            yq5.b().c(context);
        } catch (Throwable unused) {
        }
        this.b = context;
        this.a = al5.b();
    }

    public static rp5 b(Context context) {
        rp5 rp5Var = f;
        if (rp5Var != null) {
            return rp5Var;
        }
        rp5 rp5Var2 = new rp5(context);
        f = rp5Var2;
        return rp5Var2;
    }

    public final gl5 a(sp5 sp5Var) {
        if (this.d) {
            sp5Var.f(fl5$c.HTTPS);
        }
        return al5.c(sp5Var);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00de A[Catch: all -> 0x0103, TRY_ENTER, TryCatch #1 {all -> 0x0103, blocks: (B:4:0x0012, B:6:0x007a, B:7:0x0081, B:10:0x008f, B:18:0x00e4, B:20:0x00eb, B:22:0x00fc, B:16:0x00de), top: B:29:0x0012 }] */
    public final sp5 c(Context context, byte[] bArr, String str, String str2, boolean z) {
        String str3;
        try {
            HashMap map = new HashMap(16);
            sp5 sp5Var = new sp5(context, xp5.q());
            try {
                map.put("Content-Type", "application/octet-stream");
                map.put("Accept-Encoding", "gzip");
                map.put("gzipped", SdkVersion.MINI_VERSION);
                map.put("Connection", "Keep-Alive");
                map.put("User-Agent", "AMAP_Location_SDK_Android 6.4.9");
                map.put("KEY", tq5.j(context));
                map.put("enginever", xp5.a);
                String strA = vq5.a();
                String strC = vq5.c(context, strA, "key=" + tq5.j(context));
                map.put("ts", strA);
                map.put("scode", strC);
                if (Double.valueOf(xp5.a).doubleValue() >= 5.3d) {
                    map.put("aps_s_src", "openapi");
                }
                map.put("encr", SdkVersion.MINI_VERSION);
                sp5Var.W(map);
                String str4 = z ? "loc" : "locf";
                sp5Var.a0(true);
                sp5Var.V(String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "6.4.9", str4, 3));
                sp5Var.X(z);
                sp5Var.Z(str);
                sp5Var.c0(str2);
                sp5Var.b0(gq5.x(bArr));
                sp5Var.h(dr5.a(context));
                HashMap map2 = new HashMap(16);
                map2.put("output", "bin");
                map2.put(bv.br, "3103");
                int i = this.e;
                if (i == 0) {
                    map2.remove("custom");
                } else {
                    if (i == 1) {
                        str3 = "language:cn";
                    } else if (i != 2) {
                        map2.remove("custom");
                    } else {
                        str3 = "language:en";
                    }
                    map2.put("custom", str3);
                }
                sp5Var.U(map2);
                sp5Var.c(this.c);
                sp5Var.l(this.c);
                if (this.d) {
                    sp5Var.f(fl5$c.HTTPS);
                }
                return sp5Var;
            } catch (Throwable unused) {
                return sp5Var;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0053 A[Catch: all -> 0x00fc, TryCatch #1 {all -> 0x00fc, blocks: (B:2:0x0000, B:10:0x004c, B:13:0x0056, B:17:0x0065, B:24:0x00f5, B:12:0x0053, B:18:0x00d3, B:20:0x00e1, B:21:0x00e6), top: B:30:0x0000, inners: #0 }] */
    public final String d(Context context, double d, double d2) {
        String str;
        try {
            HashMap map = new HashMap(16);
            sp5 sp5Var = new sp5(context, xp5.q());
            map.clear();
            map.put("Content-Type", "application/x-www-form-urlencoded");
            map.put("Connection", "Keep-Alive");
            map.put("User-Agent", "AMAP_Location_SDK_Android 6.4.9");
            HashMap map2 = new HashMap(16);
            map2.put("custom", "26260A1F00020002");
            map2.put("key", tq5.j(context));
            int i = this.e;
            if (i == 0) {
                map2.remove(bv.N);
            } else {
                if (i == 1) {
                    str = "zh-CN";
                } else if (i != 2) {
                    map2.remove(bv.N);
                } else {
                    str = "en";
                }
                map2.put(bv.N, str);
            }
            map2.put("curLocationType", gq5.f0(this.b) ? "coarseLoc" : "fineLoc");
            String strA = vq5.a();
            String strC = vq5.c(context, strA, fr5.p(map2));
            map2.put("ts", strA);
            map2.put("scode", strC);
            sp5Var.Y(("output=json&radius=1000&extensions=all&location=" + d2 + "," + d).getBytes("UTF-8"));
            sp5Var.a0(false);
            sp5Var.X(true);
            sp5Var.V(String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "6.4.9", "loc", 3));
            sp5Var.U(map2);
            sp5Var.W(map);
            sp5Var.h(dr5.a(context));
            sp5Var.c(xp5.j);
            sp5Var.l(xp5.j);
            try {
                sp5Var.c0("http://dualstack-arestapi.amap.com/v3/geocode/regeo");
                sp5Var.Z("http://restsdk.amap.com/v3/geocode/regeo");
                if (this.d) {
                    sp5Var.f(fl5$c.HTTPS);
                }
                return new String(al5.c(sp5Var).a, "utf-8");
            } catch (Throwable th) {
                xp5.h(th, "LocNetManager", "post");
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void e(long j, boolean z, int i) {
        try {
            this.d = z;
            this.c = Long.valueOf(j).intValue();
            this.e = i;
        } catch (Throwable th) {
            xp5.h(th, "LocNetManager", "setOption");
        }
    }
}
