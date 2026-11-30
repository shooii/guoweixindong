package cn.jiguang.commons.p002d;

import android.text.TextUtils;
import cn.jiguang.commons.C.a$g;
import cn.jiguang.commons.L.ac;
import cn.jiguang.commons.L.ad;
import cn.jiguang.commons.L.m;
import cn.jiguang.commons.p001c.i;
import cn.jiguang.commons.p004f.g;
import cn.jiguang.commons.p004f.j;
import cn.jiguang.commons.w.a;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private final ConcurrentHashMap a;
    private c$d c;

    private c() {
        this.c = new c$d();
        this.a = new ConcurrentHashMap();
    }

    private Object f(int i) {
        cn.jiguang.commons.p001c.c cVarA = a(String.valueOf(i));
        if (cVarA == null || !cVarA.c()) {
            a.f("CacheManager", "al expired:" + i);
            cn.jiguang.commons.L.c.a(String.valueOf(i));
            return null;
        }
        List listC = cn.jiguang.commons.L.c.c(i);
        if (listC == null || listC.isEmpty()) {
            StringBuilder sb = new StringBuilder("c:");
            sb.append(i);
            sb.append(", al=");
            sb.append(listC == null ? "null" : "empty");
            a.f("CacheManager", sb.toString());
            return null;
        }
        cn.jiguang.commons.p001c.c cVar = (cn.jiguang.commons.p001c.c) this.a.get(Integer.valueOf(i));
        if (cVar != null) {
            cVar.a(null, cVarA.c, cVarA.d);
        } else {
            this.a.put(Integer.valueOf(i), new cn.jiguang.commons.p001c.c(null, cVarA.c, cVarA.d));
        }
        a.a("CacheManager", "al valid:" + i + ":" + listC.size());
        return listC;
    }

    private Object g(int i) {
        try {
            String strA = m.a(i);
            String strJ = m.j(strA);
            if (TextUtils.isEmpty(strJ)) {
                a.a("CacheManager", "file empty:" + i);
                return null;
            }
            cn.jiguang.commons.p001c.c cVarA = a(String.valueOf(i));
            if (cVarA == null || !cVarA.c()) {
                m.d(strA);
                ac.a().a(String.valueOf(i));
                a.a("CacheManager", "file expired:" + i);
                return null;
            }
            cn.jiguang.commons.p001c.c cVar = (cn.jiguang.commons.p001c.c) this.a.get(Integer.valueOf(i));
            if (cVar != null) {
                cVar.a(strJ, cVarA.c, cVarA.d);
            } else {
                this.a.put(Integer.valueOf(i), new cn.jiguang.commons.p001c.c(strJ, cVarA.c, cVarA.d));
            }
            a.a("CacheManager", "file valid:" + i);
            return strJ;
        } catch (Throwable th) {
            a.f("CacheManager", "file cache err:" + i + ":" + th.getMessage());
            return null;
        }
    }

    public void a(int i, Object obj) {
        Exception exc;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iC = g.c(i);
            long jA = a(i, this.c.d);
            try {
                if (iC == 0) {
                    d(i, obj, jA, jCurrentTimeMillis);
                    return;
                }
                if ((i == 1100 || i == 1110) && iC == 2) {
                    try {
                        cn.jiguang.commons.p001c.c cVar = (cn.jiguang.commons.p001c.c) this.a.get(Integer.valueOf(i));
                        if (cVar != null) {
                            cVar.a(null, jA, jCurrentTimeMillis);
                        } else {
                            this.a.put(Integer.valueOf(i), new cn.jiguang.commons.p001c.c(null, jA, jCurrentTimeMillis));
                        }
                        ac.a().c(String.valueOf(i), new cn.jiguang.commons.p001c.c(null, jA, jCurrentTimeMillis).d());
                    } catch (Exception e) {
                        exc = e;
                        a.f("CacheManager", "update cache err:" + i + ":" + exc.getMessage());
                    }
                }
                a(i, obj, iC, jA, jCurrentTimeMillis);
            } catch (Exception e2) {
                e = e2;
                exc = e;
                a.f("CacheManager", "update cache err:" + i + ":" + exc.getMessage());
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public Object c(int i) {
        String str;
        try {
            Object objF = (i == 1100 || i == 1110) ? f(i) : g(i);
            if (objF != null) {
                str = "file hit:" + i;
            } else {
                str = "file miss:" + i;
            }
            a.a("CacheManager", str);
            return objF;
        } catch (Exception e) {
            a.f("CacheManager", "file err:" + i + ":" + e.getMessage());
            return null;
        }
    }

    public Object d(int i) {
        Object objC;
        StringBuilder sb;
        try {
            cn.jiguang.commons.p001c.c cVar = (cn.jiguang.commons.p001c.c) this.a.get(Integer.valueOf(i));
            if (cVar == null || !cVar.c()) {
                if (cVar == null || cVar.c()) {
                    return null;
                }
                this.a.remove(Integer.valueOf(i));
                if (1100 != i && 1110 != i) {
                    return null;
                }
                cn.jiguang.commons.L.c.a(String.valueOf(i));
                return null;
            }
            if (1100 == i || 1110 == i) {
                objC = cn.jiguang.commons.L.c.c(i);
                if (!ad.a(objC)) {
                    return null;
                }
                sb = new StringBuilder("get:");
                sb.append(i);
                sb.append(":mem");
            } else {
                objC = cVar.a();
                if (!ad.a(objC)) {
                    return null;
                }
                sb = new StringBuilder("get:");
                sb.append(i);
                sb.append(":mem");
            }
            a.a("CacheManager", sb.toString());
            return objC;
        } catch (Exception e) {
            a.f("CacheManager", "mem err:" + i + ":" + e.getMessage());
            return null;
        }
    }

    public Object e(int i) {
        try {
            cn.jiguang.commons.p001c.c cVarA = a(String.valueOf(i));
            if (cVarA == null || !cVarA.c()) {
                ac.a().a(String.valueOf(i));
                return null;
            }
            Object objA = cVarA.a();
            if (!ad.a(objA)) {
                return null;
            }
            this.a.put(Integer.valueOf(i), cVarA);
            a.a("CacheManager", "get:" + i + ":sp");
            return objA;
        } catch (Exception e) {
            a.f("CacheManager", "sp err:" + i + ":" + e.getMessage());
            return null;
        }
    }

    public /* synthetic */ c(c$a c_a) {
        this();
    }

    private void c(int i, Object obj, long j, long j2) {
        try {
            cn.jiguang.commons.p001c.c cVar = (cn.jiguang.commons.p001c.c) this.a.get(Integer.valueOf(i));
            if (cVar != null) {
                cVar.a(obj, j, j2);
            } else {
                this.a.put(Integer.valueOf(i), new cn.jiguang.commons.p001c.c(obj, j, j2));
            }
        } catch (Exception e) {
            a.f("CacheManager", "mem update err:" + i + ":" + e.getMessage());
        }
    }

    private void d(int i, Object obj, long j, long j2) {
        try {
            cn.jiguang.commons.p001c.c cVar = (cn.jiguang.commons.p001c.c) this.a.get(Integer.valueOf(i));
            if (cVar != null) {
                cVar.a(obj, j, j2);
            } else {
                cn.jiguang.commons.p001c.c cVar2 = new cn.jiguang.commons.p001c.c(obj, j, j2);
                this.a.put(Integer.valueOf(i), cVar2);
                cVar = cVar2;
            }
            ac.a().c(String.valueOf(i), cVar.e());
        } catch (Exception e) {
            a.f("CacheManager", "sp+mem update err:" + i + ":" + e.getMessage());
        }
    }

    public cn.jiguang.commons.p001c.c a(int i) {
        return (cn.jiguang.commons.p001c.c) this.a.get(Integer.valueOf(i));
    }

    private cn.jiguang.commons.p001c.c a(String str) {
        try {
            String strA = ac.a().a(str, (String) null);
            if (TextUtils.isEmpty(strA)) {
                return null;
            }
            return cn.jiguang.commons.p001c.c.a(strA);
        } catch (Exception unused) {
            return null;
        }
    }

    public static c a() {
        return c$c.a();
    }

    public static /* synthetic */ ConcurrentHashMap a(c cVar) {
        return cVar.a;
    }

    private long a(int i, long j) {
        try {
            i iVarA = j.j().a(i);
            if (iVarA != null) {
                long jF = iVarA.f();
                if (jF >= 0) {
                    return jF;
                }
            }
            return j;
        } catch (Exception e) {
            a.c("CacheManager", "exp err:" + i, e);
            return j;
        }
    }

    public void a(int i, Object obj, int i2, long j, long j2) {
        if (i2 == 2) {
            a(i, obj, j, j2);
        } else if (i2 == 3 || i2 == 4) {
            c(i, obj, j, j2);
        } else {
            d(i, obj, j, j2);
        }
    }

    private void a(int i, Object obj, long j, long j2) {
        int i2;
        try {
            c$b c_b = new c$b(null);
            i2 = i;
            try {
                c_b.a(i2, obj, j, j2);
                if (cn.jiguang.commons.C.a.c().a(c_b, a$g.DEVICE_INFO)) {
                    return;
                }
                a.f("CacheManager", "set bulk submit failed: cid=" + i2);
            } catch (Exception e) {
                e = e;
                a.f("CacheManager", "set bulk err: cid=" + i2 + ":" + e.getMessage());
            }
        } catch (Exception e2) {
            e = e2;
            i2 = i;
        }
    }

    public void a(int i, String str, cn.jiguang.commons.p001c.c cVar) {
        try {
            if (!m.c(m.a(i), str)) {
                a.f("CacheManager", "file save failed:" + i);
            } else if (cVar != null) {
                ac.a().c(String.valueOf(i), cVar.d());
                a.a("CacheManager", "file saved:" + i);
            }
        } catch (Exception e) {
            a.f("CacheManager", "file save err:" + i + ":" + e.getMessage());
        }
    }
}
