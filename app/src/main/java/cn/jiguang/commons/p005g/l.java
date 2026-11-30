package cn.jiguang.commons.p005g;

import cn.jiguang.commons.L.r;
import cn.jiguang.commons.L.r$c;
import cn.jiguang.commons.p001c.c;
import cn.jiguang.commons.p001c.i;
import cn.jiguang.commons.p004f.g;
import cn.jiguang.commons.p004f.j;
import cn.jiguang.commons.p004f.k;
import cn.jiguang.commons.w.a;
import cn.jiguang.internal.JConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l {
    private List a;
    private List c;
    private ConcurrentHashMap d;
    private List e;

    private l() {
        c();
    }

    private boolean c(int i, i iVar) {
        StringBuilder sb;
        String str;
        int iH = iVar.h();
        if (iH == 0) {
            sb = new StringBuilder("scd:");
            sb.append(i);
            str = " freq 0";
        } else {
            c cVarD = d(i, iVar);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (iH != -1) {
                if (iH <= 0) {
                    return true;
                }
                synchronized (cVarD) {
                    try {
                        long jAbs = Math.abs(jCurrentTimeMillis - cVarD.e);
                        long j = jAbs / 1000;
                        long j2 = iH / 1000;
                        if (jAbs < iH) {
                            a.a("DataCollectionController", "scd:" + i + " freq check: elapsed:" + j + "s, limit:" + j2 + "s, result:skip");
                            return false;
                        }
                        cVarD.e = jCurrentTimeMillis;
                        a.a("DataCollectionController", "scd:" + i + " freq check: elapsed:" + j + "s, limit:" + j2 + "s, result:allow");
                        return true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (!cVarD.f.compareAndSet(false, true)) {
                a.a("DataCollectionController", "scd:" + i + " freq -1 collected");
                return false;
            }
            sb = new StringBuilder("scd:");
            sb.append(i);
            str = " freq -1 check ok";
        }
        sb.append(str);
        a.a("DataCollectionController", sb.toString());
        return true;
    }

    private c d(int i, i iVar) {
        return (c) r.a(this.d, (Object) Integer.valueOf(i), (r$c) new l$a(this, i));
    }

    public boolean a(String str, long j) {
        int iA = a(str);
        if (iA == -1) {
            a.a("TopicManager", str + " no config mapping found, result:skip");
            return false;
        }
        try {
            if (!p.e().m()) {
                a.a("TopicManager", str + " scd:" + iA + " disabled use no auth. result:skip");
                cn.jiguang.commons.A.a.f().a(iA, 3007);
                return false;
            }
            if (!k.a().a(iA)) {
                cn.jiguang.commons.A.a.f().a(iA, 3008);
                return false;
            }
            i iVarA = j.j().a(iA);
            if (iVarA == null) {
                a.a("TopicManager", str + " scd:" + iA + " disabled, result:skip");
                cn.jiguang.commons.A.a.f().a(iA, 3010);
                return false;
            }
            if (c(iVarA)) {
                a.a("TopicManager", str + " scd:" + iA + " disabled in rpp, result:skip");
                cn.jiguang.commons.A.a.f().a(iA, 3011);
                return false;
            }
            long jA = cn.jiguang.commons.p000a.c.a(str);
            long jD = iVarA.d() > 0 ? iVarA.d() : JConstants.DAY;
            boolean z = true;
            if (jA == 0) {
                a.a("TopicManager", str + " scd:" + iA + " interval check: first, result:allow");
                cn.jiguang.commons.A.a.f().a(iA, 3015);
                return true;
            }
            long jAbs = Math.abs(j - jA);
            if (jAbs <= jD) {
                z = false;
            }
            long j2 = jAbs / 1000;
            long j3 = jD / 1000;
            if (z) {
                a.a("TopicManager", str + " scd:" + iA + " interval check: elapsed:" + j2 + "s, limit:" + j3 + "s, result:allow");
                cn.jiguang.commons.A.a.f().a(iA, 3015);
                return z;
            }
            a.a("TopicManager", str + " scd:" + iA + " interval check: elapsed:" + j2 + "s, limit:" + j3 + "s, result:skip");
            cn.jiguang.commons.A.a.f().a(iA, 3016);
            return z;
        } catch (Throwable th) {
            a.f("DataCollectionController", "shouldCollectTopic failed: " + th.getMessage());
            return false;
        }
    }

    public /* synthetic */ l(l$a l_a) {
        this();
    }

    private void c() {
        this.a = new ArrayList(g.g);
        this.c = new ArrayList();
        this.d = new ConcurrentHashMap();
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        arrayList.add(1106);
    }

    public long c(String str) {
        Long l = (Long) g.f.get(str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    private boolean c(int i, boolean z) {
        try {
            if (z) {
                cn.jiguang.commons.A.a.f().a(i, 3009);
                return true;
            }
            i iVarA = j.j().a(i);
            if (iVarA == null) {
                a.a("DataCollectionController", "scd:" + i + " disabled");
                cn.jiguang.commons.A.a.f().a(i, 3010);
                return false;
            }
            if (c(iVarA)) {
                cn.jiguang.commons.A.a.f().a(i, 3011);
                return false;
            }
            if (!a(iVarA)) {
                a.a("DataCollectionController", "scd:" + i + " not fg");
                cn.jiguang.commons.A.a.f().a(i, 3012);
                return false;
            }
            if (!c(i, iVarA)) {
                cn.jiguang.commons.A.a.f().a(i, 3013);
                return false;
            }
            if (a(i, iVarA)) {
                cn.jiguang.commons.A.a.f().a(i, 3015);
                return true;
            }
            cn.jiguang.commons.A.a.f().a(i, 3014);
            return false;
        } catch (Throwable th) {
            a.f("DataCollectionController", "shouldCollectDataFromService failed: " + th.getMessage());
            return false;
        }
    }

    public boolean c(i iVar) {
        int iG = iVar.g();
        long jI = iVar.i();
        if (this.e.contains(Integer.valueOf(iG))) {
            jI = Math.max(jI, 604800000L);
        }
        if (jI <= 0) {
            return false;
        }
        long jC = p.e().c();
        if (jC <= 0) {
            a.a("DataCollectionController", "scd:" + iG + " server time <=0,value=" + jC + "result: in rpp");
            return true;
        }
        long jAbs = Math.abs(System.currentTimeMillis() - jC);
        long j = jAbs / 1000;
        long j2 = jI / 1000;
        boolean z = jAbs < jI;
        if (z) {
            a.a("DataCollectionController", "scd:" + iG + " elapsed:" + j + "s, limit:" + j2 + "s, result: in rpp");
        }
        return z;
    }

    public long a(String str, int i, long j) {
        try {
            i iVarA = j.j().a(i);
            if (iVarA == null) {
                a.a("DataCollectionController", "tag:" + str + " scd:" + i + " no config, delay:" + (j / 1000) + "s");
                return j;
            }
            long jE = iVarA.e();
            if (this.c.contains(str)) {
                jE = 0;
            } else {
                this.c.add(str);
            }
            long j2 = jE + j;
            a.a("DataCollectionController", "tag:" + str + " scd:" + i + " calc delay:" + (j2 / 1000) + "s (cold:" + (jE / 1000) + "s + extra:" + (j / 1000) + "s)");
            return j2;
        } catch (Exception e) {
            a.c("DataCollectionController", "calc task delay failed, tag:" + str + " scd:" + i + ", err:" + e.getMessage());
            return j;
        }
    }

    public static l a() {
        return l$b.a();
    }

    public Object a(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        try {
            if (!p.e().m()) {
                a.a("TopicManager", " scd:" + i + " disabled use no auth");
                return Boolean.FALSE;
            }
            if (z && !k.a().a(i)) {
                return Boolean.FALSE;
            }
            i iVarA = j.j().a(i);
            if (iVarA == null) {
                a.a("DataCollectionController", "scd:" + i + " disabled");
                return Boolean.FALSE;
            }
            if (z2 && c(iVarA)) {
                return Boolean.FALSE;
            }
            if (z3 && !a(iVarA)) {
                return Boolean.FALSE;
            }
            if (!z4 || c(i, iVarA)) {
                return (!z5 || c(i, iVarA)) ? Boolean.TRUE : Boolean.FALSE;
            }
            return Boolean.FALSE;
        } catch (Throwable th) {
            a.f("DataCollectionController", "shouldCollectData all enable failed: " + th.getMessage());
            return Boolean.FALSE;
        }
    }

    public boolean a(int i) {
        return a(i, false);
    }

    private boolean a(int i, i iVar) {
        long jC = iVar.c();
        if (jC <= 0) {
            return true;
        }
        c cVarD = d(i, iVar);
        synchronized (cVarD) {
            try {
                int i2 = cVarD.g;
                if (i2 >= jC) {
                    a.a("DataCollectionController", "scd:" + i + " count limited:" + cVarD.g + "/" + jC);
                    return false;
                }
                cVarD.g = i2 + 1;
                a.a("DataCollectionController", "scd:" + i + " count check ok:" + cVarD.g + "/" + jC);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean a(int i, boolean z) {
        try {
            if (p.e().m()) {
                if (k.a().a(i)) {
                    return c(i, z);
                }
                cn.jiguang.commons.A.a.f().a(i, 3008);
                return false;
            }
            a.a("TopicManager", " scd:" + i + " disabled use no auth");
            cn.jiguang.commons.A.a.f().a(i, 3007);
            return false;
        } catch (Throwable th) {
            a.f("DataCollectionController", "shouldCollectData failed: " + th.getMessage());
            return false;
        }
    }

    private boolean a(i iVar) {
        boolean zN = p.e().n();
        a.a("DataCollectionController", "fg check:" + zN);
        return zN || iVar.a() != 0;
    }

    public int a(String str) {
        Integer num = (Integer) g.d.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}
