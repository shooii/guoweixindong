package androidx.lifecycle;

import defpackage.uk2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$a {
    public final Map a = new HashMap();
    public final Map b;

    public a$a(Map map) {
        this.b = map;
        for (Map$Entry map$Entry : map.entrySet()) {
            g$a g_a = (g$a) map$Entry.getValue();
            List arrayList = (List) this.a.get(g_a);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(g_a, arrayList);
            }
            arrayList.add((a$b) map$Entry.getKey());
        }
    }

    public static void b(List list, uk2 uk2Var, g$a g_a, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((a$b) list.get(size)).a(uk2Var, g_a, obj);
            }
        }
    }

    public void a(uk2 uk2Var, g$a g_a, Object obj) {
        b((List) this.a.get(g_a), uk2Var, g_a, obj);
        b((List) this.a.get(g$a.ON_ANY), uk2Var, g_a, obj);
    }
}
