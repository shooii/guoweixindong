package cn.jiguang.commons.p000a;

import cn.jiguang.commons.C.a;
import cn.jiguang.commons.C.a$g;
import cn.jiguang.commons.L.ac;
import cn.jiguang.commons.p005g.l;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class c {
    private void a(String str, a$g a_g, Runnable runnable) {
        try {
            long jA = l.a().a(str, l.a().a(str), l.a().c(str));
            if (jA <= 0) {
                a.c().a(runnable, a_g);
            } else {
                a.c().a(new c$b(this, runnable, a_g), jA, TimeUnit.MILLISECONDS);
            }
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("JCommon", "schedule task failed, tag:" + str + ", err:" + e.getMessage());
        }
    }

    public static long c(String str) {
        try {
            return ac.a().a(str + "_rlt", 0L);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("JCommon", "get last report time failed: " + e.getMessage());
            return 0L;
        }
    }

    public static void e(String str) {
        try {
            ac.a().c(str + "_rlt", System.currentTimeMillis());
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("JCommon", "set last report time failed: " + e.getMessage());
        }
    }

    public abstract String a();

    public abstract void a(boolean z);

    public void d(String str) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ac.a().c(str + "_blt", jCurrentTimeMillis);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("JCommon", "record biz time failed: " + e.getMessage());
        }
    }

    public void c(a$g a_g) {
        a(a_g, true, (JSONObject) null);
    }

    private Runnable a(String str, boolean z, JSONObject jSONObject) {
        return new c$a(this, str, jSONObject, z);
    }

    public void a(a$g a_g) {
        a(a_g, false, (JSONObject) null);
    }

    public void a(a$g a_g, JSONObject jSONObject) {
        a(a_g, true, jSONObject);
    }

    private void a(a$g a_g, boolean z, JSONObject jSONObject) {
        try {
            String strA = a();
            a(strA, a_g, a(strA, z, jSONObject));
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("JCommon", "schedule collect failed, err:" + e.getMessage());
        }
    }

    public static long a(String str) {
        try {
            return ac.a().a(str + "_blt", 0L);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("JCommon", "get last biz time failed: " + e.getMessage());
            return 0L;
        }
    }

    public void a(boolean z, JSONObject jSONObject) {
    }
}
