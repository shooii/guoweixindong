package cn.jiguang.v;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ComponentInfo;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.service.JCommonService;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    private static String a;
    private static String b;

    private d() {
    }

    public static String c(Context context) {
        ComponentInfo componentInfoA;
        try {
            String str = a;
            if (str != null) {
                return str;
            }
            Intent intent = new Intent();
            intent.setAction(JConstants.USER_SERVICE_ACTION);
            intent.setPackage(context.getPackageName());
            String strA = cn.jiguang.av.a.a(context, intent, "");
            if (!TextUtils.isEmpty(strA) && JCommonService.class.isAssignableFrom(Class.forName(strA))) {
                a = strA;
                cn.jiguang.w.f.h("JCommonServiceHelper", "found userServiceClass :" + a + " by getCommonServiceNames");
            }
        } catch (Throwable th) {
            cn.jiguang.w.f.c("JCommonServiceHelper", "getUserServiceClass failed:" + th);
        }
        if (TextUtils.isEmpty(a) && (componentInfoA = cn.jiguang.av.a.a(context, context.getPackageName(), (Class<?>) JCommonService.class)) != null) {
            a = componentInfoA.name;
            cn.jiguang.w.f.h("JCommonServiceHelper", "found userServiceClass :" + a + " by getComponentInfo");
        }
        if (TextUtils.isEmpty(a)) {
            a = "";
        }
        return a;
    }

    public void a(Context context, String str, Bundle bundle) {
        try {
            StringBuilder sb = new StringBuilder("onAction action:");
            sb.append(str);
            sb.append(" bundle:");
            sb.append(bundle == null ? "null" : bundle.toString());
            cn.jiguang.w.f.c("JCommonServiceHelper", sb.toString());
            String strC = c(context);
            if (TextUtils.isEmpty(strC)) {
                cn.jiguang.a.a.b(context, str, bundle);
            } else {
                e.a().a(context, strC, str, bundle);
            }
        } catch (Throwable th) {
            cn.jiguang.w.f.f("JCommonServiceHelper", "onAction failed", th);
        }
    }

    public void b(Context context, String str, Bundle bundle) {
        try {
            StringBuilder sb = new StringBuilder("callAction action:");
            sb.append(str);
            sb.append(" bundle:");
            sb.append(bundle == null ? "null" : bundle.toString());
            cn.jiguang.w.f.f("JCommonServiceHelper", sb.toString());
            cn.jiguang.z.a.a(cn.jiguang.av.c.a(context), str, bundle);
        } catch (Throwable th) {
            cn.jiguang.w.f.f("JCommonServiceHelper", "callAction failed", th);
        }
    }

    public /* synthetic */ d(d$1 d_1) {
        this();
    }

    public static boolean b(Context context) {
        return cn.jiguang.av.a.a(context).equals(a(context));
    }

    public static String a(Context context) {
        StringBuilder sb;
        String str = b;
        if (str != null) {
            return str;
        }
        String strC = c(context);
        if (TextUtils.isEmpty(strC)) {
            b = context.getPackageName();
            sb = new StringBuilder("user serviceProcess is curProcessName:");
        } else {
            b = cn.jiguang.av.a.a(context, strC);
            sb = new StringBuilder("user serviceProcess is:");
        }
        sb.append(b);
        cn.jiguang.w.f.c("JCommonServiceHelper", sb.toString());
        return b;
    }

    public static d a() {
        return d$a.a();
    }
}
