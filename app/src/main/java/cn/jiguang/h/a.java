package cn.jiguang.h;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class a {
    private void f(Context context, String str) {
        boolean zB = b(context, str);
        f.c("JCommon", str + " isBusinessEnable:" + zB);
        if (zB) {
            cn.jiguang.f.b.h(str);
            d(context, str);
        }
        boolean zC = c(context, str);
        f.c("JCommon", str + " isReportEnable:" + zC);
        if (zC) {
            e(context, str);
        }
    }

    private boolean g(Context context, String str) {
        boolean zA = a();
        boolean zB = b();
        boolean zC = c(context);
        boolean zA2 = a(context, str);
        boolean z = zA && zB && zC && zA2;
        f.c("JCommon", str + " isActionEnable:" + z + ",actionUserEnable:" + zA + ",actionCommandEnable:" + zB + ",actionUidEnable:" + zC + ",actionProtectionEnable:" + zA2);
        return z;
    }

    public void a(Context context) {
        try {
            String strB = b(context);
            f.c("JCommon", "executeAction: [" + strB + "] from heartBeat");
            boolean zG = g(context, strB);
            boolean zB = b(context, strB);
            boolean zC = c(context, strB);
            f.c("JCommon", strB + " - isActionEnable:" + zG + ", isBusinessEnable:" + zB + ", reportEnable:" + zC);
            if (zG) {
                if (zB || zC) {
                    cn.jiguang.z.b.a(new a$b(this, context, strB));
                }
            }
        } catch (Throwable th) {
            f.c("JCommon", "executeAction failed, error:" + th);
        }
    }

    public abstract String b(Context context);

    public boolean b() {
        return true;
    }

    public boolean c(Context context) {
        return cn.jiguang.d.a.f(context) > 0;
    }

    public void d(Context context, String str) {
        b.b(context, str);
    }

    public void e(Context context, String str) {
        b.e(context, str);
    }

    public boolean b(Context context, String str) {
        return false;
    }

    public boolean c() {
        return true;
    }

    public boolean c(Context context, String str) {
        return false;
    }

    public void a(Context context, Bundle bundle) {
        String strB = b(context);
        f.c("JCommon", "executeBundleAction: [" + strB + "] from bundle");
        boolean zA = a();
        f.c("JCommon", strB + " isActionUserEnable:" + zA);
        if (zA) {
            cn.jiguang.z.b.a(new a$a(this, context, strB, bundle));
        }
    }

    private void a(Context context, String str, Bundle bundle) {
        a(str, bundle);
        boolean zC = c();
        f.c("JCommon", str + " isActionBundleEnable:" + zC);
        if (zC) {
            d(context, str);
            e(context, str);
        }
    }

    public static /* synthetic */ void a(a aVar, Context context, String str) {
        aVar.f(context, str);
    }

    public static /* synthetic */ void a(a aVar, Context context, String str, Bundle bundle) {
        aVar.a(context, str, bundle);
    }

    public void a(String str, Bundle bundle) {
        if (bundle != null) {
            f.c("JCommon", str + " parseJson:" + bundle.toString());
        }
    }

    public boolean a() {
        return true;
    }

    public boolean a(Context context, String str) {
        long jB = cn.jiguang.d.b.b(context) * 1000;
        if (Math.abs(jB - cn.jiguang.d.a.g(context)) < cn.jiguang.f.b.g(str)) {
            f.c("JCommon", "isProtectionTime is false");
            return false;
        }
        f.c("JCommon", "isProtectionTime is true");
        return true;
    }
}
