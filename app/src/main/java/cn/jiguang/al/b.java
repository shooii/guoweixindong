package cn.jiguang.al;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static String a = "ex_stat.catch.";
    private static String b = "ex_stat.catch.";
    private Context c;

    private b() {
    }

    public static /* synthetic */ String c() {
        return b;
    }

    public static /* synthetic */ String d() {
        return a;
    }

    public void a(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            f.i("ExceptMonitorManager", "exception occurred for param is null, exType is " + str2);
        } else if (((Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.o())).booleanValue()) {
            a(TextUtils.equals(str2, "EX_ANR") ? new cn.jiguang.ao.a(context, str) : new cn.jiguang.ao.b(context, str));
        }
    }

    public void b() {
        long jLongValue = ((Long) cn.jiguang.e.b.a(this.c, cn.jiguang.e.a.d())).longValue();
        if (0 == jLongValue) {
            jLongValue = System.currentTimeMillis();
            cn.jiguang.e.b.a(this.c, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.d().a(Long.valueOf(jLongValue))});
        }
        if (System.currentTimeMillis() - jLongValue < JConstants.DAY) {
            f.c("ExceptMonitorManager", "it not business time, interval: 86400000");
        } else {
            cn.jiguang.au.d.a("FUTURE_TASK", new b$1(this, jLongValue));
        }
    }

    public /* synthetic */ b(b$1 b_1) {
        this();
    }

    public static b a() {
        return b$a.a();
    }

    public void a(Context context) {
        if (this.c == null) {
            this.c = context.getApplicationContext();
            b += cn.jiguang.av.a.a(this.c).replace(this.c.getPackageName(), "");
        }
    }

    public static /* synthetic */ Context a(b bVar) {
        return bVar.c;
    }

    private void a(cn.jiguang.am.a aVar) {
        cn.jiguang.au.d.a("FUTURE_TASK", new b$2(this, aVar));
    }
}
