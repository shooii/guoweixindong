package cn.jpush.android.ab;

import android.content.Context;
import cn.jiguang.api.JCoreManager;
import cn.jpush.android.ac.e;
import cn.jpush.android.ad.f;
import cn.jpush.android.api.JPushInterface$ErrorCode;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.ActionHelper;
import cn.jpush.android.local.JPushConstants;
import defpackage.wt3;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    public static String a = "JPushStatusUtils";
    private static boolean b = false;
    private static int c = 0;
    private static boolean d = false;
    private static boolean e = false;

    public static synchronized void a(Context context, int i, int i2, int i3) {
        String str;
        try {
            Logger.dd(a, "dealCallBack:" + i + ", actionType:" + i2 + ", status:" + i3);
            boolean z = true;
            if (i == 0) {
                if (i2 == 0) {
                    e(context);
                    str = "set success";
                    cn.jpush.android.x.b.a(context, wt3.ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED, i, str);
                } else if (1 == i2) {
                    cn.jpush.android.cache.a.a(context, 0);
                    cn.jpush.android.x.b.a(context, wt3.ERROR_CODE_IO_NO_PERMISSION, i, "set success");
                    e.a().d(context, "third_resume");
                } else if (2 == i2) {
                    if (i3 != 1) {
                        z = false;
                    }
                    if (z) {
                        e(context);
                    }
                    cn.jpush.android.x.b.a(context, 2003, i3, z ? "stopped" : "not stop");
                }
            } else if (i2 == 0) {
                str = "set fail";
                cn.jpush.android.x.b.a(context, wt3.ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED, i, str);
            } else if (1 == i2) {
                cn.jpush.android.x.b.a(context, wt3.ERROR_CODE_IO_NO_PERMISSION, i, "set fail");
            } else if (2 == i2) {
                cn.jpush.android.x.b.a(context, 2003, i, "get fail");
            }
        } catch (Throwable th) {
            try {
                Logger.w(a, "dealCallBack:", th);
            } catch (Throwable th2) {
                b = false;
                throw th2;
            }
        }
        b = false;
    }

    public static synchronized void b(Context context) {
        if (cn.jpush.android.cache.a.b(context, 0)) {
            Logger.dd(a, "set stop status stoped");
            cn.jpush.android.x.b.a(context, wt3.ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED, 1, "set failed");
        } else if (b) {
            Logger.dd(a, "set stop status isSend true");
            a(context, JPushInterface$ErrorCode.ERROR_CODE_PROPERTIES_OPERATORING, 0);
        } else {
            c = 0;
            b = true;
            Logger.dd(a, "set stop status ");
            ActionHelper.getInstance().setPushStatusWithCallBack(context, 4, 0);
        }
    }

    public static synchronized void c(Context context) {
        try {
            boolean zD = cn.jpush.android.cache.a.d(context);
            if (zD) {
                Logger.dd(a, "getPushStatus status stoped");
                cn.jpush.android.x.b.a(context, 2003, zD ? 1 : 0, zD ? "stopped" : "not stop");
            } else if (b) {
                Logger.dd(a, "getPushStatus status isSend true");
                a(context, JPushInterface$ErrorCode.ERROR_CODE_PROPERTIES_OPERATORING, 2);
            } else {
                c = 2;
                b = true;
                Logger.dd(a, "getPushStatus status ");
                ActionHelper.getInstance().setPushStatusWithCallBack(context, 4, 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void d(Context context) {
        try {
            boolean zD = cn.jpush.android.cache.a.d(context);
            cn.jpush.android.x.b.a(context, 2003, zD ? 1 : 0, zD ? "stopped" : "not stop");
        } catch (Throwable th) {
            throw th;
        }
    }

    private static void e(Context context) {
        cn.jpush.android.cache.a.a(context, 1);
        JCoreManager.onEvent(context, JPushConstants.SDK_TYPE, 0, null, null, new Object[0]);
        e.a().d(context, "third_stop");
    }

    private static synchronized void f(Context context) {
        Logger.d(a, "resumeCache " + b + "," + e + "," + c);
        if (b && e && 1 == c) {
            f.a(context, 1);
            Logger.dd(a, "set resume status ");
            ActionHelper.getInstance().setPushStatusWithCallBack(context, 4, 1);
        }
    }

    public static synchronized void b(Context context, boolean z) {
        Logger.d(a, "setTcpConnected " + z);
        e = z;
        if (z) {
            f(context);
        }
    }

    public static synchronized void a(Context context, int i, int i2) {
        a(context, i, i2, -1000);
    }

    public static synchronized void a(Context context) {
        if (cn.jpush.android.cache.a.b(context, 0)) {
            Logger.dd(a, "set resume status stoped");
            cn.jpush.android.x.b.a(context, wt3.ERROR_CODE_IO_NO_PERMISSION, 1, "set failed");
            return;
        }
        if (b) {
            Logger.dd(a, "set resume status isSend true");
            a(context, JPushInterface$ErrorCode.ERROR_CODE_PROPERTIES_OPERATORING, 1);
            return;
        }
        c = 1;
        b = true;
        Logger.dd(a, "set resume status");
        cn.jpush.android.cache.a.a(context, 0);
        JCoreManager.onEvent(context, JPushConstants.SDK_TYPE, 1, null, null, new Object[0]);
        f.a(context, 1);
        f.a(context, 1, 20000L, new a$1(context));
    }

    public static synchronized void a(Context context, long j, int i, int i2) {
        try {
            Logger.d(a, "dealCallBack code=" + i);
            c$a c_aA = c.a().a(context, j, i);
            a(context, i, c_aA != null ? c_aA.b : -1, i2);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void a(Context context, boolean z) {
        Logger.d(a, "setTcpState " + z);
        d = z;
        if (!z) {
            f(context);
        }
    }
}
