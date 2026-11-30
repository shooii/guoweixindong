package defpackage;

import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ox3 {
    public static SparseArray a = new SparseArray();
    public static HashMap b;

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(lx3.DEFAULT, 0);
        b.put(lx3.VERY_LOW, 1);
        b.put(lx3.HIGHEST, 2);
        for (lx3 lx3Var : b.keySet()) {
            a.append(((Integer) b.get(lx3Var)).intValue(), lx3Var);
        }
    }

    public static int a(lx3 lx3Var) {
        Integer num = (Integer) b.get(lx3Var);
        if (num != null) {
            return num.intValue();
        }
        qh4.a("PriorityMapping is missing known Priority value ", lx3Var);
        return 0;
    }

    public static lx3 b(int i) {
        lx3 lx3Var = (lx3) a.get(i);
        if (lx3Var != null) {
            return lx3Var;
        }
        a.a("Unknown Priority for value ", i);
        return null;
    }
}
