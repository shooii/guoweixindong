package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class re2$c extends if2 implements if2$d {
    public final List a;

    public re2$c(List list) {
        this.a = list;
    }

    @Override // defpackage.if2
    public void a(xf2 xf2Var, oe2$a oe2_a) {
        if (oe2_a.b == null) {
            oe2_a.f = xf2Var.w1();
        }
        c(oe2_a);
    }

    @Override // defpackage.if2
    public void c(oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        List<re2> arrayList = new ArrayList();
        List list = this.a;
        if (list != null) {
            arrayList = (List) list.stream().sorted(Comparator.comparing(new se2())).collect(Collectors.toList());
        }
        boolean z = false;
        if (!(obj instanceof List)) {
            Iterator it = arrayList.iterator();
            boolean z2 = false;
            while (true) {
                if (!it.hasNext()) {
                    z = z2;
                    break;
                }
                re2 re2Var = (re2) it.next();
                boolean zG = re2Var.g();
                boolean zF = re2Var.f(oe2_a, obj);
                if (!zG) {
                    if (zF) {
                        z = true;
                        break;
                    }
                    z2 = zG;
                } else if (!zF) {
                    break;
                } else {
                    z2 = zG;
                }
            }
            if (z) {
                oe2_a.g = obj;
            }
            oe2_a.h = true;
            return;
        }
        List list2 = (List) obj;
        vd2 vd2Var = new vd2(list2.size());
        for (int i = 0; i < list2.size(); i++) {
            Object obj2 = list2.get(i);
            boolean z3 = false;
            for (re2 re2Var2 : arrayList) {
                boolean zG2 = re2Var2.g();
                boolean zF2 = re2Var2.f(oe2_a, obj2);
                if (zG2) {
                    if (!zF2) {
                        z3 = false;
                        break;
                    }
                    z3 = zG2;
                } else {
                    if (zF2) {
                        z3 = true;
                        break;
                    }
                    z3 = zG2;
                }
            }
            if (z3) {
                vd2Var.add(obj2);
            }
        }
        oe2_a.g = vd2Var;
        oe2_a.h = true;
    }
}
