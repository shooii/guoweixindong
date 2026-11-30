package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b60 {
    public static final b60 c = new b60$a().b(0).a();
    public static final b60 d = new b60$a().b(1).a();
    public final LinkedHashSet a;
    public final String b;

    public b60(LinkedHashSet linkedHashSet, String str) {
        this.a = linkedHashSet;
        this.b = str;
    }

    public LinkedHashSet a(LinkedHashSet linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((b50) it.next()).b());
        }
        List listB = b(arrayList);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            b50 b50Var = (b50) it2.next();
            if (listB.contains(b50Var.b())) {
                linkedHashSet2.add(b50Var);
            }
        }
        return linkedHashSet2;
    }

    public List b(List list) {
        List arrayList = new ArrayList(list);
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            arrayList = ((s40) it.next()).a(Collections.unmodifiableList(arrayList));
        }
        arrayList.retainAll(list);
        return arrayList;
    }

    public LinkedHashSet c() {
        return this.a;
    }

    public Integer d() {
        Integer num = null;
        for (s40 s40Var : this.a) {
            if (s40Var instanceof zj2) {
                Integer numValueOf = Integer.valueOf(((zj2) s40Var).b());
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    uk5.a("Multiple conflicting lens facing requirements exist.");
                    return null;
                }
            }
        }
        return num;
    }

    public final String e(Set set) {
        StringBuilder sb = new StringBuilder("Cams:");
        sb.append(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            w40 w40VarL = ((b50) it.next()).l();
            sb.append(String.format(" Id:%s  Lens:%s", w40VarL.g(), Integer.valueOf(w40VarL.i())));
        }
        return sb.toString();
    }

    public final String f() {
        StringBuilder sb = new StringBuilder(String.format("PhyId:%s  Filters:%s", this.b, Integer.valueOf(this.a.size())));
        for (s40 s40Var : this.a) {
            sb.append(" Id:");
            sb.append(s40Var.getIdentifier());
            if (s40Var instanceof zj2) {
                sb.append(" LensFilter:");
                sb.append(((zj2) s40Var).b());
            }
        }
        return sb.toString();
    }

    public b50 g(LinkedHashSet linkedHashSet) {
        Iterator it = a(linkedHashSet).iterator();
        if (it.hasNext()) {
            return (b50) it.next();
        }
        kj5.a("No available camera can be found. %s %s", new Object[]{e(linkedHashSet), f()});
        return null;
    }
}
