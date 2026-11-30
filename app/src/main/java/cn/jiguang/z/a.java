package cn.jiguang.z;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.ad.g;
import cn.jiguang.internal.JConstants;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private static boolean a;

    public static void a(Context context, String str, Bundle bundle) {
        StringBuilder sb;
        a();
        if (TextUtils.isEmpty(str)) {
            f.j("JCoreActionImpl", "handleAction Failed,action is empty");
            return;
        }
        boolean z = JConstants.isCallInit.get();
        f.c("JCoreActionImpl", " isCallInit=" + z);
        f.c("JCoreActionImpl", "handleAction action:" + str);
        String string = bundle != null ? bundle.getString("sdk_type") : "";
        String string2 = null;
        if (str.equals("a1")) {
            if (bundle != null) {
                try {
                    string2 = bundle.getString("report_data");
                } catch (Throwable th) {
                    th = th;
                    sb = new StringBuilder("report failed:");
                }
            }
            b.a(context, (Object) string2);
            return;
        }
        if (str.equals("a12")) {
            if (bundle != null) {
                try {
                    string2 = bundle.getString("save_data");
                } catch (Throwable th2) {
                    th = th2;
                    sb = new StringBuilder("report failed:");
                }
            }
            cn.jiguang.al.c.a().a(string2);
            return;
        }
        if (str.startsWith("tcp_")) {
            if (z) {
                g.a().a(context, str, bundle);
                return;
            }
            return;
        } else if (str.equals("a2")) {
            if (z) {
                cn.jiguang.ad.f.a().a(context, true);
                return;
            }
            return;
        } else if (str.equals("a3")) {
            cn.jiguang.ad.b.a().a(context, string, bundle);
            return;
        } else {
            if (str.equals("a4")) {
                b.a(context, bundle);
                return;
            }
            return;
        }
        sb.append(th.getMessage());
        f.i("JCoreActionImpl", sb.toString());
    }

    public static synchronized void a(Context context) {
        try {
            int iD = cn.jiguang.l.a.d();
            int iE = cn.jiguang.l.a.e();
            f.c("JCoreActionImpl", "custom:" + iD + ",dynamic:" + iE);
            cn.jiguang.c.b.a(context, "core", iD, iE, cn.jiguang.a.a.d);
            cn.jiguang.ad.c.b(cn.jiguang.av.c.a());
        } catch (Throwable th) {
            f.j("JCoreActionImpl", "sdk type call failed:" + th.getMessage());
        }
    }

    private static void a() {
        if (a) {
            return;
        }
        a = true;
        f.c("JCoreActionImpl", "init jcore impl ,version:" + cn.jiguang.a.a.c + ",local version:" + JConstants.SDK_VERSION_INT);
        cn.jiguang.ad.c.a(cn.jiguang.av.c.a());
    }
}
