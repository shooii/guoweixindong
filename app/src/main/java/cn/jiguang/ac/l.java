package cn.jiguang.ac;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.internal.JConstants;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l {
    private long a;
    private long b;
    private final Map<String, Pair<LinkedHashSet<cn.jiguang.ab.g>, Long>> c;

    private l() {
        this.a = JConstants.DAY;
        this.b = 1800000L;
        this.c = new HashMap();
    }

    public static LinkedHashSet<cn.jiguang.ab.g> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArrB = b(str);
            cn.jiguang.w.f.c("SRVLoader", "srv host:" + str);
            String strA = cn.jiguang.al.d.a().a(str);
            LinkedHashSet<cn.jiguang.ab.g> linkedHashSet = new LinkedHashSet<>();
            try {
                String[] strArrA = k.b().a();
                if (strArrA != null && strArrA.length != 0) {
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    cn.jiguang.ae.b bVarA = cn.jiguang.ae.b.a();
                    for (String str2 : strArrA) {
                        InetAddress inetAddressA = bVarA.a((Context) null, str2, 3000L, false);
                        if (inetAddressA != null) {
                            linkedHashSet2.add(inetAddressA);
                        }
                    }
                    Iterator it = linkedHashSet2.iterator();
                    while (it.hasNext()) {
                        try {
                            e eVar = new e(o.a(null, new InetSocketAddress((InetAddress) it.next(), 53), bArrB, System.currentTimeMillis() + 1000));
                            i iVarA = eVar.a();
                            if (iVarA == null) {
                                break;
                            }
                            for (h hVar : eVar.b(1)) {
                                if (hVar.d() == iVarA.g() && hVar.c() == iVarA.e() && hVar.b().equals(iVarA.d())) {
                                    Iterator itA = hVar.a();
                                    while (itA.hasNext()) {
                                        m mVar = (m) itA.next();
                                        if (mVar.j() > 0) {
                                            String string = mVar.k().toString();
                                            if (!TextUtils.isEmpty(string)) {
                                                if (string.endsWith(".")) {
                                                    string = string.substring(0, string.length() - 1);
                                                }
                                                cn.jiguang.ab.g gVar = new cn.jiguang.ab.g(string, mVar.j());
                                                if (gVar.a()) {
                                                    linkedHashSet.add(gVar);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (IOException e) {
                            cn.jiguang.w.f.i("SRVLoader", "tcp send to  err:" + e);
                        }
                    }
                    cn.jiguang.al.d.a().a(strA, 0);
                }
            } catch (Throwable th) {
                cn.jiguang.w.f.j("SRVLoader", "Get default ports error with Exception:" + th);
                cn.jiguang.al.d.a().a(strA, 2);
            }
            return linkedHashSet;
        } catch (IOException e2) {
            cn.jiguang.w.f.i("SRVLoader", "can't srv, create query:" + e2);
            return null;
        }
    }

    private static byte[] b(String str) {
        return e.a(i.a(g.a(g.a(str), g.a), 33, 1)).c(65535);
    }

    public /* synthetic */ l(l$1 l_1) {
        this();
    }

    public static l a() {
        return l$b.a();
    }

    private Pair<LinkedHashSet<cn.jiguang.ab.g>, Boolean> a(String str, long j, long j2) {
        Object obj;
        Pair<LinkedHashSet<cn.jiguang.ab.g>, Long> pair = this.c.get(str);
        boolean z = pair == null || (obj = pair.first) == null || ((LinkedHashSet) obj).size() == 0;
        long jLongValue = ((Long) (z ? cn.jiguang.e.b.a((Context) null, cn.jiguang.e.a.e(str)) : pair.second)).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis > jLongValue + j) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z) {
            String str2 = (String) cn.jiguang.e.b.a((Context) null, cn.jiguang.e.a.d(str));
            if (!TextUtils.isEmpty(str2)) {
                for (String str3 : str2.split(",")) {
                    cn.jiguang.ab.g gVarA = cn.jiguang.ab.g.a(str3);
                    if (gVarA != null && gVarA.a()) {
                        linkedHashSet.add(gVarA);
                    }
                }
                this.c.put(str, new Pair<>(linkedHashSet, Long.valueOf(System.currentTimeMillis())));
            }
        } else {
            linkedHashSet = (LinkedHashSet) pair.first;
        }
        if (linkedHashSet.isEmpty()) {
            return null;
        }
        return new Pair<>(linkedHashSet, Boolean.valueOf(jCurrentTimeMillis > jLongValue + j2));
    }

    public LinkedHashSet<cn.jiguang.ab.g> a(String str, long j) {
        LinkedHashSet<cn.jiguang.ab.g> linkedHashSet;
        StringBuilder sb;
        LinkedHashSet<cn.jiguang.ab.g> linkedHashSet2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Pair<LinkedHashSet<cn.jiguang.ab.g>, Boolean> pairA = a(str, this.a, this.b);
        if (pairA != null) {
            Object obj = pairA.first;
            linkedHashSet = (obj == null || ((LinkedHashSet) obj).size() <= 0) ? null : (LinkedHashSet) pairA.first;
            if (!((Boolean) pairA.second).booleanValue()) {
                return linkedHashSet;
            }
        } else {
            linkedHashSet = null;
        }
        FutureTask futureTask = new FutureTask(new l$a(str, this));
        cn.jiguang.z.b.d(futureTask);
        if (j == 0) {
            sb = new StringBuilder("use cache=");
        } else {
            try {
                linkedHashSet2 = (LinkedHashSet) futureTask.get(j, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                cn.jiguang.w.f.i("SRVLoader", "run futureTask e:" + th);
            }
            if (linkedHashSet2 != null && linkedHashSet2.size() > 0) {
                cn.jiguang.w.f.c("SRVLoader", "use resolved result=" + linkedHashSet2);
                return linkedHashSet2;
            }
            sb = new StringBuilder("use cache=");
        }
        sb.append(linkedHashSet);
        cn.jiguang.w.f.c("SRVLoader", sb.toString());
        return linkedHashSet;
    }

    public static /* synthetic */ void a(l lVar, String str, Pair pair) {
        lVar.a(str, (Pair<LinkedHashSet<cn.jiguang.ab.g>, Long>) pair);
    }

    private void a(String str, Pair<LinkedHashSet<cn.jiguang.ab.g>, Long> pair) {
        Object obj = pair.first;
        if (obj == null || ((LinkedHashSet) obj).size() <= 0 || pair.second == null) {
            return;
        }
        this.c.put(str, pair);
        StringBuilder sb = new StringBuilder();
        Iterator it = ((LinkedHashSet) pair.first).iterator();
        while (it.hasNext()) {
            sb.append(((cn.jiguang.ab.g) it.next()).toString());
            sb.append(",");
        }
        sb.deleteCharAt(sb.length() - 1);
        cn.jiguang.e.b.a((Context) null, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.d(str).a(sb.toString()), cn.jiguang.e.a.e(str).a((Long) pair.second)});
    }
}
