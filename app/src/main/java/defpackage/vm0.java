package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class vm0 {
    public static void a(List list) {
        Set<vm0$b> setC = c(list);
        Set setB = b(setC);
        int i = 0;
        while (!setB.isEmpty()) {
            vm0$b vm0_b = (vm0$b) setB.iterator().next();
            setB.remove(vm0_b);
            i++;
            for (vm0$b vm0_b2 : vm0_b.d()) {
                vm0_b2.g(vm0_b);
                if (vm0_b2.f()) {
                    setB.add(vm0_b2);
                }
            }
        }
        if (i == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (vm0$b vm0_b3 : setC) {
            if (!vm0_b3.f() && !vm0_b3.e()) {
                arrayList.add(vm0_b3.c());
            }
        }
        throw new nx0(arrayList);
    }

    public static Set b(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            vm0$b vm0_b = (vm0$b) it.next();
            if (vm0_b.f()) {
                hashSet.add(vm0_b);
            }
        }
        return hashSet;
    }

    public static Set c(List list) {
        Set<vm0$b> set;
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qg0 qg0Var = (qg0) it.next();
            vm0$b vm0_b = new vm0$b(qg0Var);
            for (Class cls : qg0Var.e()) {
                vm0$c vm0_c = new vm0$c(cls, !qg0Var.j(), null);
                if (!map.containsKey(vm0_c)) {
                    map.put(vm0_c, new HashSet());
                }
                Set set2 = (Set) map.get(vm0_c);
                if (!set2.isEmpty() && !vm0$c.a(vm0_c)) {
                    kj5.a("Multiple components provide %s.", new Object[]{cls});
                    return null;
                }
                set2.add(vm0_b);
            }
        }
        Iterator it2 = map.values().iterator();
        while (it2.hasNext()) {
            for (vm0$b vm0_b2 : (Set) it2.next()) {
                for (lx0 lx0Var : vm0_b2.c().c()) {
                    if (lx0Var.d() && (set = (Set) map.get(new vm0$c(lx0Var.b(), lx0Var.f(), null))) != null) {
                        for (vm0$b vm0_b3 : set) {
                            vm0_b2.a(vm0_b3);
                            vm0_b3.b(vm0_b2);
                        }
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it3 = map.values().iterator();
        while (it3.hasNext()) {
            hashSet.addAll((Set) it3.next());
        }
        return hashSet;
    }
}
