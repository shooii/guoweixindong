package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mb4 {
    public final Map a;
    public final Map b;
    public final Map c;
    public final Map d;
    public final tb4$b e;

    public mb4(Map map) {
        map.getClass();
        this.a = lr2.r(map);
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new lb4(this);
    }

    public static Bundle a(mb4 mb4Var) {
        ep3[] ep3VarArr;
        for (Map$Entry map$Entry : lr2.p(mb4Var.d).entrySet()) {
            mb4Var.c((String) map$Entry.getKey(), ((h33) map$Entry.getValue()).getValue());
        }
        for (Map$Entry map$Entry2 : lr2.p(mb4Var.b).entrySet()) {
            mb4Var.c((String) map$Entry2.getKey(), ((tb4$b) map$Entry2.getValue()).a());
        }
        Map map = mb4Var.a;
        if (map.isEmpty()) {
            ep3VarArr = new ep3[0];
        } else {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map$Entry map$Entry3 : map.entrySet()) {
                arrayList.add(q45.a((String) map$Entry3.getKey(), map$Entry3.getValue()));
            }
            ep3VarArr = (ep3[]) arrayList.toArray(new ep3[0]);
        }
        Bundle bundleA = iu.a((ep3[]) Arrays.copyOf(ep3VarArr, ep3VarArr.length));
        ac4.a(bundleA);
        return bundleA;
    }

    public final tb4$b b() {
        return this.e;
    }

    public final void c(String str, Object obj) {
        str.getClass();
        this.a.put(str, obj);
        h33 h33Var = (h33) this.c.get(str);
        if (h33Var != null) {
            h33Var.setValue(obj);
        }
        h33 h33Var2 = (h33) this.d.get(str);
        if (h33Var2 != null) {
            h33Var2.setValue(obj);
        }
    }

    public /* synthetic */ mb4(Map map, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? lr2.g() : map);
    }
}
