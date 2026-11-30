package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ln3 implements bi0 {
    public static final Comparator P;
    public static final ln3 Q;
    public final TreeMap O;

    static {
        kn3 kn3Var = new kn3();
        P = kn3Var;
        Q = new ln3(new TreeMap(kn3Var));
    }

    public ln3(TreeMap treeMap) {
        this.O = treeMap;
    }

    public static /* synthetic */ int e0(bi0$a bi0_a, bi0$a bi0_a2) {
        return bi0_a.c().compareTo(bi0_a2.c());
    }

    public static ln3 f0() {
        return Q;
    }

    public static ln3 g0(bi0 bi0Var) {
        if (ln3.class.equals(bi0Var.getClass())) {
            return (ln3) bi0Var;
        }
        TreeMap treeMap = new TreeMap(P);
        for (bi0$a bi0_a : bi0Var.c()) {
            Set<bi0$c> setA = bi0Var.a(bi0_a);
            ArrayMap arrayMap = new ArrayMap();
            for (bi0$c bi0_c : setA) {
                arrayMap.put(bi0_c, bi0Var.g(bi0_a, bi0_c));
            }
            treeMap.put(bi0_a, arrayMap);
        }
        return new ln3(treeMap);
    }

    @Override // defpackage.bi0
    public Set a(bi0$a bi0_a) {
        Map map = (Map) this.O.get(bi0_a);
        return map == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(map.keySet());
    }

    @Override // defpackage.bi0
    public Object b(bi0$a bi0_a, Object obj) {
        try {
            return d(bi0_a);
        } catch (IllegalArgumentException unused) {
            return obj;
        }
    }

    @Override // defpackage.bi0
    public Set c() {
        return Collections.unmodifiableSet(this.O.keySet());
    }

    @Override // defpackage.bi0
    public Object d(bi0$a bi0_a) {
        Map map = (Map) this.O.get(bi0_a);
        if (map != null) {
            return map.get((bi0$c) Collections.min(map.keySet()));
        }
        b.a("Option does not exist: ", bi0_a);
        return null;
    }

    @Override // defpackage.bi0
    public boolean e(bi0$a bi0_a) {
        return this.O.containsKey(bi0_a);
    }

    @Override // defpackage.bi0
    public bi0$c f(bi0$a bi0_a) {
        Map map = (Map) this.O.get(bi0_a);
        if (map != null) {
            return (bi0$c) Collections.min(map.keySet());
        }
        b.a("Option does not exist: ", bi0_a);
        return null;
    }

    @Override // defpackage.bi0
    public Object g(bi0$a bi0_a, bi0$c bi0_c) {
        Map map = (Map) this.O.get(bi0_a);
        if (map == null) {
            b.a("Option does not exist: ", bi0_a);
            return null;
        }
        if (map.containsKey(bi0_c)) {
            return map.get(bi0_c);
        }
        jm0.a("Option does not exist: ", bi0_a, " with priority=", bi0_c);
        return null;
    }

    @Override // defpackage.bi0
    public void h(String str, bi0$b bi0_b) {
        for (Map$Entry map$Entry : this.O.tailMap(bi0$a.a(str, Void.class)).entrySet()) {
            if (!((bi0$a) map$Entry.getKey()).c().startsWith(str) || !bi0_b.a((bi0$a) map$Entry.getKey())) {
                return;
            }
        }
    }
}
