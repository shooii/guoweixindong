package cn.jiguang.commons.L;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class r {
    public static int a(ConcurrentHashMap concurrentHashMap, int i, double d) {
        if (concurrentHashMap.size() <= i) {
            return 0;
        }
        try {
            int size = (int) (((double) concurrentHashMap.size()) * d);
            Iterator it = concurrentHashMap.keySet().iterator();
            int i2 = 0;
            while (it.hasNext() && i2 < size) {
                if (concurrentHashMap.remove(it.next()) != null) {
                    i2++;
                }
            }
            cn.jiguang.commons.w.a.a("MapCompatUtils", "cleanup: removed " + i2 + " entries, remaining: " + concurrentHashMap.size());
            return i2;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("MapCompatUtils", "cleanup error: " + e.getMessage());
            return 0;
        }
    }

    public static Object a(Map map, Object obj, Object obj2) {
        return map.getOrDefault(obj, obj2);
    }

    public static Object a(ConcurrentHashMap concurrentHashMap, Object obj, r$c r_c) {
        return concurrentHashMap.computeIfAbsent(obj, new r$a(r_c));
    }
}
