package cn.jiguang.al;

import android.content.Context;
import cn.jiguang.w.f;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$a {
    private static final Map<Integer, cn.jiguang.aq.b> a = new HashMap();

    public static cn.jiguang.aq.b a(Context context, int i) {
        cn.jiguang.aq.b bVarB;
        if (context == null) {
            f.i("MonitorCache", "context is null, cannot get monitor");
            return null;
        }
        Map<Integer, cn.jiguang.aq.b> map = a;
        cn.jiguang.aq.b bVar = map.get(Integer.valueOf(i));
        if (bVar != null) {
            return bVar;
        }
        synchronized (map) {
            try {
                bVarB = map.get(Integer.valueOf(i));
                if (bVarB == null && (bVarB = b(context, i)) != null) {
                    bVarB.j();
                    map.put(Integer.valueOf(i), bVarB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVarB;
    }

    private static cn.jiguang.aq.b b(Context context, int i) {
        return e.b(context, i, e.d(context));
    }

    public static void a() {
        Map<Integer, cn.jiguang.aq.b> map = a;
        synchronized (map) {
            map.clear();
        }
    }
}
