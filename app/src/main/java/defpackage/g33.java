package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class g33 extends ln3 implements d33 {
    public static final bi0$c R = bi0$c.OPTIONAL;

    public g33(TreeMap treeMap) {
        super(treeMap);
    }

    public static g33 h0() {
        return new g33(new TreeMap(ln3.P));
    }

    public static g33 i0(bi0 bi0Var) {
        TreeMap treeMap = new TreeMap(ln3.P);
        for (bi0$a bi0_a : bi0Var.c()) {
            Set<bi0$c> setA = bi0Var.a(bi0_a);
            ArrayMap arrayMap = new ArrayMap();
            for (bi0$c bi0_c : setA) {
                arrayMap.put(bi0_c, bi0Var.g(bi0_a, bi0_c));
            }
            treeMap.put(bi0_a, arrayMap);
        }
        return new g33(treeMap);
    }

    @Override // defpackage.d33
    public void I(bi0$a bi0_a, Object obj) {
        W(bi0_a, R, obj);
    }

    @Override // defpackage.d33
    public void W(bi0$a bi0_a, bi0$c bi0_c, Object obj) {
        Map map = (Map) this.O.get(bi0_a);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            this.O.put(bi0_a, arrayMap);
            arrayMap.put(bi0_c, obj);
            return;
        }
        bi0$c bi0_c2 = (bi0$c) Collections.min(map.keySet());
        if (Objects.equals(map.get(bi0_c2), obj) || !bi0.t(bi0_c2, bi0_c)) {
            map.put(bi0_c, obj);
            return;
        }
        StringBuilder sb = new StringBuilder("Option values conflicts: ");
        sb.append(bi0_a.c());
        sb.append(", existing value (");
        sb.append(bi0_c2);
        Object obj2 = map.get(bi0_c2);
        sb.append(")=");
        sb.append(obj2);
        sb.append(", conflicting (");
        sb.append(bi0_c);
        sb.append(")=");
        sb.append(obj);
        throw new IllegalArgumentException(sb.toString());
    }

    public Object j0(bi0$a bi0_a) {
        return this.O.remove(bi0_a);
    }
}
