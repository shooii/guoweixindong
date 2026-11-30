package cn.jiguang.v;

import android.content.Context;
import cn.jiguang.av.u;
import cn.jiguang.dy.b$a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l$b {
    private static Map<Integer, Integer> a;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put(0, 600000);
        a.put(1, 480000);
        a.put(2, 360000);
        a.put(3, 240000);
        a.put(4, 180000);
        a.put(5, 60000);
        a.put(6, 30000);
        a.put(7, 10000);
        a.put(8, 5000);
    }

    public static boolean a(Context context, boolean z, long j, long j2, long j3, String str, Runnable runnable) {
        if (!z || j2 <= 0 || j - j2 < j3 * 2) {
            cn.jiguang.h.b.a(context, str, 0);
            return false;
        }
        if (cn.jiguang.av.l.a().b(str)) {
            cn.jiguang.w.f.c("ResetConfigurationHelper", "delayed tag:" + str + ", is has delayed");
            return true;
        }
        int iC = cn.jiguang.h.b.c(context, str);
        Integer num = a.get(Integer.valueOf(iC));
        if (num == null) {
            num = 5000;
        }
        long jA = u.a(num.intValue());
        cn.jiguang.av.l.a().a(str, runnable, jA);
        cn.jiguang.w.f.c("ResetConfigurationHelper", "delayed tag:" + str + ", time:" + jA + ", n:" + iC);
        cn.jiguang.h.b.a(context, str, iC + 1);
        return true;
    }

    public static b$a a() {
        return l$b$a.a();
    }
}
