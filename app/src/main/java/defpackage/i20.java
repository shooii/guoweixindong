package defpackage;

import android.content.Context;
import android.os.Build$VERSION;
import android.util.Size;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i20 implements m40 {
    public final Object a;
    public final Map b;
    public final ny c;
    public final d50 d;
    public final Context e;

    public i20(Context context, ny nyVar, Object obj, Set set) throws l60 {
        this.a = new Object();
        this.b = new HashMap();
        hw3.g(nyVar);
        this.c = nyVar;
        this.e = context;
        if (obj instanceof d50) {
            this.d = (d50) obj;
        } else {
            this.d = d50.a(context);
        }
        try {
            f(new ArrayList(set));
        } catch (n60 e) {
            if (!(e.getCause() instanceof l60)) {
                throw new l60(3, e);
            }
            throw ((l60) e.getCause());
        }
    }

    @Override // defpackage.m40
    public ps4 a(int i, String str, int i2, Size size, rn4 rn4Var) {
        ns4 ns4Var = (ns4) this.b.get(str);
        hw3.b(ns4Var != null, "No such camera id in supported combination list: " + str);
        return ns4Var.a0(i, i2, size, rn4Var);
    }

    @Override // defpackage.ha2
    public void f(List list) throws n60 {
        HashSet<String> hashSet;
        HashMap map = new HashMap();
        synchronized (this.a) {
            hashSet = new HashSet(list);
            hashSet.removeAll(this.b.keySet());
        }
        try {
            for (String str : hashSet) {
                map.put(str, i(str));
            }
            synchronized (this.a) {
                try {
                    HashMap map2 = new HashMap();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        if (this.b.containsKey(str2)) {
                            map2.put(str2, (ns4) this.b.get(str2));
                        } else {
                            map2.put(str2, (ns4) map.get(str2));
                        }
                    }
                    this.b.clear();
                    this.b.putAll(map2);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (RuntimeException | l60 e) {
            throw new n60("Failed to create SupportedSurfaceCombination", e);
        }
    }

    @Override // defpackage.m40
    public au4 g(int i, String str, List list, Map map, boolean z, boolean z2, boolean z3, boolean z4) {
        hw3.b(!map.isEmpty(), "No new use cases to be bound.");
        ns4 ns4Var = (ns4) this.b.get(str);
        hw3.b(ns4Var != null, "No such camera id in supported combination list: " + str);
        return ns4Var.K(i, list, map, z, z2, z3, z4);
    }

    public final ns4 i(String str) {
        vh1 ii1Var = vh1.b;
        if (Build$VERSION.SDK_INT >= 35) {
            ii1Var = new ii1(this.e, str, this.d);
        }
        return new ns4(this.e, str, this.d, this.c, ii1Var);
    }

    public i20(Context context, Object obj, Set set) {
        this(context, new i20$a(), obj, set);
    }
}
