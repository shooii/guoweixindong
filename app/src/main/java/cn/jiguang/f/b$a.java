package cn.jiguang.f;

import android.content.Context;
import cn.jiguang.v.d;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$a {
    private static volatile b$a b;
    private boolean a;
    private Context c;

    private b$a(Context context) {
        this.a = false;
        this.c = context;
        this.a = ((Boolean) cn.jiguang.e.b.a(context, b(context))).booleanValue();
        f.c("DataCollectorDefaultApi", "isConfigControl:" + this.a);
    }

    private static cn.jiguang.e.a<Boolean> b(Context context) {
        return new cn.jiguang.e.a<>("cn.jiguang.sdk.common.core_middle_common_" + d.b(context), "load_config", Boolean.FALSE);
    }

    private static String f() {
        try {
            f.c("DataCollectorDefaultApi", "getBaseBandApi");
            Object objA = b.a(2001, true);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("DataCollectorDefaultApi", "getBaseBandApi() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("DataCollectorDefaultApi", "Exception in getBaseBandApi: " + th.getMessage());
            return "";
        }
    }

    private static String g() {
        try {
            f.c("DataCollectorDefaultApi", "getAndroidIdApi");
            Object objA = b.a(1001, true);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("DataCollectorDefaultApi", "getAndroidIdApi() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("DataCollectorDefaultApi", "Exception in getAndroidIdApi: " + th.getMessage());
            return "";
        }
    }

    private static String h() {
        try {
            f.c("DataCollectorDefaultApi", "getAndroidIdApi");
            Object objA = b.a(1017, true);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("DataCollectorDefaultApi", "getResolutioneApi() returned non-String object: " + objA);
            return "0*0";
        } catch (Throwable th) {
            f.i("DataCollectorDefaultApi", "Exception in getResolutioneApi: " + th.getMessage());
            return "0*0";
        }
    }

    public void a() {
        f.c("DataCollectorDefaultApi", "setConfigControl:" + this.a);
        if (this.a) {
            return;
        }
        Context context = this.c;
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{b(context).a(Boolean.TRUE)});
        this.a = true;
    }

    public String c() {
        if (this.a) {
            return b.a();
        }
        f.c("DataCollectorDefaultApi", "getBaseBandApi:" + this.a);
        return f();
    }

    public String d() {
        return this.a ? b.l() : g();
    }

    public String e() {
        if (this.a) {
            return b.g();
        }
        f.c("DataCollectorDefaultApi", "getResolutioneApi:" + this.a);
        return h();
    }

    public boolean b() {
        return this.a;
    }

    public static b$a a(Context context) {
        if (b == null) {
            synchronized (b$a.class) {
                try {
                    if (b == null) {
                        b = new b$a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }
}
