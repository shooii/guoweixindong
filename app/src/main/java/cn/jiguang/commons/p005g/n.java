package cn.jiguang.commons.p005g;

import cn.jiguang.commons.p004f.g;
import cn.jiguang.commons.w.a;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class n {
    private final m a;

    private n() {
        this.a = new m();
    }

    public Map a(Map map) {
        if (map == null || map.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        HashMap map2 = new HashMap(map.size());
        for (Map$Entry map$Entry : map.entrySet()) {
            Integer num = (Integer) map$Entry.getKey();
            Boolean bool = (Boolean) map$Entry.getValue();
            try {
                if (a(num)) {
                    try {
                        map2.put(num, a(num.intValue(), bool != null ? bool.booleanValue() : false));
                    } catch (Throwable th) {
                        a.c("DataManager", "error getting data for actionid " + num + ":" + th.getMessage());
                    }
                }
            } catch (Exception e) {
                a.c("DataManager", "error validating actionid " + num + " in map getdata:" + e.getMessage());
            }
        }
        return map2;
    }

    public List c(int i, boolean z) {
        try {
            Object objA = a(i, z);
            if (objA instanceof List) {
                return (List) objA;
            }
            return null;
        } catch (Exception e) {
            a.f("DataManager", "cast list err:" + i + ":" + e.getMessage());
            return null;
        }
    }

    public String d(int i, boolean z) {
        try {
            Object objA = a(i, z);
            if (objA == null) {
                return null;
            }
            return objA instanceof String ? (String) objA : objA.toString();
        } catch (Exception e) {
            a.f("DataManager", "cast str err:" + i + ":" + e.getMessage());
            return null;
        }
    }

    public /* synthetic */ n(n$a n_a) {
        this();
    }

    public List c(int i) {
        return c(i, false);
    }

    public String d(int i) {
        return d(i, false);
    }

    public static n a() {
        return n$b.a();
    }

    public Object a(int i) {
        return a(i, false);
    }

    public Object a(int i, boolean z) {
        if (!a(Integer.valueOf(i))) {
            return null;
        }
        if (z) {
            a.a("DataManager", "cmd:" + i);
        }
        return this.a.d(i, z, new Object[0]);
    }

    public Object a(Class cls, int i) {
        return a(cls, i, false);
    }

    public Object a(Class cls, int i, boolean z) {
        try {
            Object objA = a(i, z);
            if (objA != null && cls.isInstance(objA)) {
                return objA;
            }
            return null;
        } catch (Exception e) {
            a.f("DataManager", "cast " + cls.getSimpleName() + " err:" + i + ":" + e.getMessage());
            return null;
        }
    }

    public int a(int i, boolean z, int i2) {
        try {
            Object objA = a(i, z);
            if (objA instanceof Integer) {
                return ((Integer) objA).intValue();
            }
            if (objA instanceof Number) {
                return ((Number) objA).intValue();
            }
            return objA instanceof String ? Integer.parseInt((String) objA) : i2;
        } catch (Exception e) {
            a.f("DataManager", "cast int err:" + i + ":" + e.getMessage());
            return i2;
        }
    }

    public Map a(Set set) {
        if (set == null || set.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            try {
                if (a(num)) {
                    try {
                        map.put(num, a(num.intValue()));
                    } catch (Throwable th) {
                        a.c("DataManager", "error getting data for actionid " + num + ":" + th.getMessage());
                    }
                }
            } catch (Exception e) {
                a.c("DataManager", "error validating actionid " + num + " in batch getdata:" + e.getMessage());
            }
        }
        return map;
    }

    private boolean a(Integer num) {
        try {
            if (num == null) {
                a.f("DataManager", "gd: null configId");
                return false;
            }
            if (g.d(num.intValue())) {
                return true;
            }
            a.f("DataManager", "gd:" + num + " not found");
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
