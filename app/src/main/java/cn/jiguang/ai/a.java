package cn.jiguang.ai;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Build$VERSION;
import cn.jiguang.av.o;
import cn.jiguang.f.b$a;
import cn.jiguang.w.f;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private static volatile a t;
    private static final Object u = new Object();
    private static String v;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public int g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    private transient AtomicBoolean s = new AtomicBoolean(false);

    private a(Context context) {
        c(context);
    }

    public static a a(Context context) {
        if (t == null) {
            synchronized (u) {
                try {
                    if (t == null) {
                        t = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return t;
    }

    public static void b(Context context) {
        synchronized (u) {
            try {
                if (t != null) {
                    t = null;
                    a(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void c(Context context) {
        if (this.s.get() || context == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(a(cn.jiguang.av.a.a().w(context)));
        sb.append(",");
        int i = Build$VERSION.SDK_INT;
        sb.append(i);
        this.b = sb.toString();
        this.c = cn.jiguang.av.a.a().r(context);
        this.d = b$a.a(context).c();
        f.c("DeviceInfo", "baseBandVer:" + this.d);
        this.l = cn.jiguang.av.a.a().u(context);
        this.n = cn.jiguang.av.a.a().s(context);
        this.h = b$a.a(context).e();
        f.c("DeviceInfo", "resolution:" + this.h);
        this.i = b$a.a(context).d();
        f.c("DeviceInfo", "androidId:" + this.i);
        this.j = " ";
        this.e = a(Build.DEVICE);
        this.k = a(cn.jiguang.av.a.a().n(context));
        this.m = a(cn.jiguang.av.a.a().o(context));
        this.a = d(context);
        this.f = cn.jiguang.d.a.h(context);
        this.g = cn.jiguang.av.a.d(context) ? 1 : 0;
        this.o = cn.jiguang.av.a.a().d(context, "");
        this.p = cn.jiguang.av.a.a().c(context, "");
        this.q = i + "";
        this.r = context.getApplicationInfo().targetSdkVersion + "";
        this.s.set(true);
    }

    private static String d(Context context) {
        if (v == null) {
            try {
                PackageInfo packageInfoA = o.a(context, 0);
                if (packageInfoA != null) {
                    String str = packageInfoA.versionName;
                    byte[] bytes = str.getBytes("UTF-8");
                    if (bytes.length > 30) {
                        str = new String(bytes, 0, 30);
                    }
                    v = str;
                } else {
                    f.d("DeviceInfo", "NO versionName defined in manifest.");
                }
            } catch (Throwable unused) {
                f.d("DeviceInfo", "NO versionName defined in manifest.");
            }
        }
        String str2 = v;
        return str2 == null ? "" : str2;
    }

    private String a(String str) {
        if (str != null) {
            return str.trim();
        }
        return null;
    }
}
