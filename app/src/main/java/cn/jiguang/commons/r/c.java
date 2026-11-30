package cn.jiguang.commons.r;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import cn.jiguang.commons.L.ad;
import cn.jpush.android.service.WakedResultReceiver;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private static Context a = null;
    private static boolean c = false;
    private static c d;
    private static a e;
    private static Object f = new Object();
    private static HandlerThread g;
    private static Handler h;
    private static String i;
    private static String j;
    private static String k;
    private static String l;

    private c() {
    }

    private void c(int i2, String str) {
        Message messageObtainMessage = h.obtainMessage();
        messageObtainMessage.what = 11;
        Bundle bundle = new Bundle();
        bundle.putInt("type", i2);
        if (i2 == 1 || i2 == 2) {
            bundle.putString("appid", str);
        }
        messageObtainMessage.setData(bundle);
        h.sendMessage(messageObtainMessage);
    }

    public static void d() {
        c = WakedResultReceiver.CONTEXT_KEY.equals(ad.a("persist.sys.identifierid.supported", "0"));
    }

    private static void e() {
        HandlerThread handlerThread = g;
        if (handlerThread == null || !handlerThread.isAlive()) {
            g();
        }
    }

    private static void g() {
        HandlerThread handlerThread = new HandlerThread("jg_c_vivo_db");
        g = handlerThread;
        handlerThread.start();
        h = new c$a(g.getLooper());
    }

    private static void i() {
        HandlerThread handlerThread = g;
        if (handlerThread != null && handlerThread.isAlive()) {
            try {
                g.quitSafely();
            } catch (Throwable th) {
                cn.jiguang.commons.w.a.f("VivoIdManager", "quit thread err: " + th.getMessage());
            }
        }
        g = null;
        h = null;
    }

    public void a(int i2, String str) {
        String str2;
        e();
        try {
            synchronized (f) {
                c(i2, str);
                long jUptimeMillis = SystemClock.uptimeMillis();
                try {
                    f.wait(2000L);
                } catch (InterruptedException e2) {
                    cn.jiguang.commons.w.a.f("VivoIdManager", "lock wait error: " + e2.getMessage());
                }
                if (SystemClock.uptimeMillis() - jUptimeMillis < 2000) {
                    if (i2 == 0) {
                        j = i;
                    } else if (i2 == 1) {
                        String str3 = i;
                        if (str3 == null) {
                            str2 = "get vaid failed";
                        } else {
                            k = str3;
                        }
                    } else if (i2 == 2) {
                        String str4 = i;
                        if (str4 == null) {
                            str2 = "get aaid failed";
                        } else {
                            l = str4;
                        }
                    }
                    i = null;
                } else {
                    str2 = "query timeout";
                }
                cn.jiguang.commons.w.a.a("VivoIdManager", str2);
            }
            i();
        } catch (Throwable th) {
            i();
            throw th;
        }
    }

    public String f() {
        if (!h()) {
            return null;
        }
        String str = j;
        if (str != null) {
            return str;
        }
        a(0, null);
        return j;
    }

    public boolean h() {
        return c;
    }

    public static /* synthetic */ Object c() {
        return f;
    }

    public static c a(Context context) {
        if (d == null) {
            synchronized (c.class) {
                try {
                    if (d == null) {
                        d = new c();
                        a = context;
                        e = new a(context);
                        d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public static /* synthetic */ String a(String str) {
        i = str;
        return str;
    }

    public static /* synthetic */ a a() {
        return e;
    }
}
