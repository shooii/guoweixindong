package cn.jiguang.v;

import android.content.Context;
import cn.jpush.android.api.JPushInterface;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private static boolean a = false;
    private static boolean b = false;
    private static boolean c = false;
    private static boolean d = false;
    private static boolean e = false;
    private static boolean f = false;
    private static boolean g = false;
    private static boolean h = false;
    private static AtomicInteger i = new AtomicInteger(0);

    private c() {
        a = f();
        b = g();
        c = h();
        d = i();
        e = j();
        f = k();
        g = l();
        h = m();
    }

    public static boolean b() {
        return (!a || e || b || c || d || f || g || h) ? false : true;
    }

    public static boolean c() {
        return (!h || e || b || c || d || f || g || a) ? false : true;
    }

    private static boolean f() {
        int i2;
        boolean z = false;
        try {
            if ((i.intValue() & 1) != 0) {
                cn.jiguang.w.f.c("JClientsHelper", "p jpush init");
                return a;
            }
            int iAddAndGet = i.addAndGet(1);
            try {
                String str = JPushInterface.PUSH_MESSAGE_PERMISSION_POSTFIX;
                z = true;
            } catch (ClassNotFoundException e2) {
                i2 = iAddAndGet;
                e = e2;
                cn.jiguang.w.f.a("JClientsHelper", "isPluginJpushSDK:" + e.getMessage());
                iAddAndGet = i2;
            }
            cn.jiguang.w.f.a("JClientsHelper", "isPluginJpushSDK:" + z + ", mPluginInitState: " + iAddAndGet);
            return z;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i2 = 0;
        }
    }

    private static boolean g() {
        int i2;
        boolean z = false;
        try {
            if ((i.intValue() & 2) != 0) {
                cn.jiguang.w.f.c("JClientsHelper", "p jmessage init");
                return b;
            }
            int iAddAndGet = i.addAndGet(2);
            try {
                Class.forName("cn.jpush.im.android.api.JMessageClient");
                z = true;
            } catch (ClassNotFoundException e2) {
                i2 = iAddAndGet;
                e = e2;
                cn.jiguang.w.f.a("JClientsHelper", "isPluginJMessageSDK:" + e.getMessage());
                iAddAndGet = i2;
            }
            cn.jiguang.w.f.a("JClientsHelper", "isPluginJMessageSDK:" + z + ", pluginState: " + iAddAndGet);
            return z;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i2 = 0;
        }
    }

    private static boolean h() {
        int i2;
        boolean z = false;
        try {
            if ((i.intValue() & 4) != 0) {
                cn.jiguang.w.f.c("JClientsHelper", "p janalytics init");
                return c;
            }
            int iAddAndGet = i.addAndGet(4);
            try {
                Class.forName("cn.jiguang.analytics.android.api.JAnalyticsInterface");
                z = true;
            } catch (ClassNotFoundException e2) {
                i2 = iAddAndGet;
                e = e2;
                cn.jiguang.w.f.a("JClientsHelper", "isPluginJanalyticsSDK:" + e.getMessage());
                iAddAndGet = i2;
            }
            cn.jiguang.w.f.a("JClientsHelper", "isPluginJanalyticsSDK:" + z + ", pluginState: " + iAddAndGet);
            return z;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i2 = 0;
        }
    }

    private static boolean i() {
        int i2;
        boolean z = false;
        try {
            if ((i.intValue() & 8) != 0) {
                cn.jiguang.w.f.c("JClientsHelper", "p jshare init");
                return d;
            }
            int iAddAndGet = i.addAndGet(8);
            try {
                Class.forName("cn.jiguang.share.android.api.JShareInterface");
                z = true;
            } catch (ClassNotFoundException e2) {
                i2 = iAddAndGet;
                e = e2;
                cn.jiguang.w.f.a("JClientsHelper", "isPluginJshareSDK:" + e.getMessage());
                iAddAndGet = i2;
            }
            cn.jiguang.w.f.a("JClientsHelper", "isPluginJshareSDK:" + z + ", pluginState: " + iAddAndGet);
            return z;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i2 = 0;
        }
    }

    private static boolean j() {
        int i2;
        boolean z = false;
        try {
            if ((i.intValue() & 64) != 0) {
                cn.jiguang.w.f.c("JClientsHelper", "p jverification init");
                return e;
            }
            int iAddAndGet = i.addAndGet(64);
            try {
                Class.forName("cn.jiguang.verifysdk.api.JVerificationInterface");
                z = true;
            } catch (ClassNotFoundException e2) {
                i2 = iAddAndGet;
                e = e2;
                cn.jiguang.w.f.a("JClientsHelper", "isPluginJVerificationSDK:" + e.getMessage());
                iAddAndGet = i2;
            }
            cn.jiguang.w.f.a("JClientsHelper", "isPluginJVerificationSDK:" + z + ", pluginState: " + iAddAndGet);
            return z;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i2 = 0;
        }
    }

    private static boolean k() {
        int i2;
        boolean z = false;
        try {
            if ((i.intValue() & 128) != 0) {
                cn.jiguang.w.f.c("JClientsHelper", "p jmlink init");
                return f;
            }
            int iAddAndGet = i.addAndGet(128);
            try {
                Class.forName("cn.jiguang.jmlinksdk.core.JMlinkInterfaceImpl");
                z = true;
            } catch (ClassNotFoundException e2) {
                i2 = iAddAndGet;
                e = e2;
                cn.jiguang.w.f.a("JClientsHelper", "isPluginJMLinkSDK:" + e.getMessage());
                iAddAndGet = i2;
            }
            cn.jiguang.w.f.a("JClientsHelper", "isPluginJMLinkSDK:" + z + ", pluginState: " + iAddAndGet);
            return z;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i2 = 0;
        }
    }

    private static boolean l() {
        int i2;
        boolean z = false;
        try {
            if ((i.intValue() & 256) != 0) {
                cn.jiguang.w.f.c("JClientsHelper", "p junion init");
                return g;
            }
            int iAddAndGet = i.addAndGet(256);
            try {
                Class.forName("cn.jiguang.junion.JUnionInterface");
                z = true;
            } catch (ClassNotFoundException e2) {
                i2 = iAddAndGet;
                e = e2;
                cn.jiguang.w.f.a("JClientsHelper", "isPluginJUnionSDK:" + e.getMessage());
                iAddAndGet = i2;
            }
            cn.jiguang.w.f.a("JClientsHelper", "isPluginJUnionSDK:" + z + ", pluginState: " + iAddAndGet);
            return z;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i2 = 0;
        }
    }

    private static boolean m() {
        int i2;
        boolean z = false;
        try {
            if ((i.intValue() & 2048) != 0) {
                cn.jiguang.w.f.c("JClientsHelper", "p joperate init");
                return h;
            }
            int iAddAndGet = i.addAndGet(2048);
            try {
                Class.forName("cn.jiguang.joperate.api.JOperateInterface");
                z = true;
            } catch (ClassNotFoundException e2) {
                i2 = iAddAndGet;
                e = e2;
                cn.jiguang.w.f.a("JClientsHelper", "isPluginJOperateSDK:" + e.getMessage());
                iAddAndGet = i2;
            }
            cn.jiguang.w.f.a("JClientsHelper", "isPluginJOperateSDK:" + z + ", pluginState: " + iAddAndGet);
            return z;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i2 = 0;
        }
    }

    public boolean a(Context context) {
        boolean z = b || a;
        cn.jiguang.w.f.c("JClientsHelper", "isNeedKeepTcpConnect:" + z);
        return z;
    }

    public boolean d() {
        return b;
    }

    public boolean e() {
        return a;
    }

    public static c a() {
        return c$a.a();
    }

    public /* synthetic */ c(c$1 c_1) {
        this();
    }
}
