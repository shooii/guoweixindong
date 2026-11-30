package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class p51 {
    public static l51 a(List list) {
        if (list.isEmpty()) {
            return null;
        }
        l51 l51Var = (l51) list.get(0);
        Integer numValueOf = Integer.valueOf(l51Var.b());
        Integer numValueOf2 = Integer.valueOf(l51Var.a());
        for (int i = 1; i < list.size(); i++) {
            l51 l51Var2 = (l51) list.get(i);
            numValueOf = c(numValueOf, Integer.valueOf(l51Var2.b()));
            numValueOf2 = b(numValueOf2, Integer.valueOf(l51Var2.a()));
            if (numValueOf == null || numValueOf2 == null) {
                return null;
            }
        }
        return new l51(numValueOf.intValue(), numValueOf2.intValue());
    }

    public static Integer b(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (num2.equals(0) || num.equals(num2)) {
            return num;
        }
        return null;
    }

    public static Integer c(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (!num2.equals(0)) {
            if (num.equals(2) && !num2.equals(1)) {
                return num2;
            }
            if ((!num2.equals(2) || num.equals(1)) && !num.equals(num2)) {
                return null;
            }
        }
        return num;
    }

    public static l51 d(Set set) {
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((j75) it.next()).H());
        }
        return a(arrayList);
    }
}
