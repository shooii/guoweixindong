package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class y02$a {
    public /* synthetic */ y02$a(ts0 ts0Var) {
        this();
    }

    public final boolean a(Collection collection, Collection collection2) {
        boolean z;
        collection.getClass();
        collection2.getClass();
        Collection collection3 = collection;
        ArrayList arrayList = new ArrayList(if0.u(collection3, 10));
        Iterator it = collection3.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((ff) it.next()).f()));
        }
        Collection collection4 = collection2;
        ArrayList arrayList2 = new ArrayList(if0.u(collection4, 10));
        Iterator it2 = collection4.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(((j75) it2.next()).n(0)));
        }
        List listE0 = pf0.e0(arrayList, arrayList2);
        boolean z2 = listE0 instanceof Collection;
        if (!z2 || !listE0.isEmpty()) {
            Iterator it3 = listE0.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z = false;
                    break;
                }
                if (((Number) it3.next()).intValue() == 1) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (!z || (z2 && listE0.isEmpty())) {
            return z;
        }
        Iterator it4 = listE0.iterator();
        while (it4.hasNext()) {
            if (((Number) it4.next()).intValue() != 1) {
                xm5.a("All sessionTypes should be high-speed when any of them is high-speed");
                return false;
            }
        }
        return z;
    }

    public y02$a() {
    }
}
