package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class re2$f extends re2 {
    public final String b;
    public final long c;

    public re2$f(String str, long j) {
        this.b = str;
        this.c = j;
    }

    @Override // defpackage.if2
    public void a(xf2 xf2Var, oe2$a oe2_a) {
        c(oe2_a);
    }

    @Override // defpackage.if2
    public void c(oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        vd2 vd2Var = new vd2();
        int i = 0;
        if (obj instanceof List) {
            List list = (List) obj;
            while (i < list.size()) {
                Object obj2 = list.get(i);
                if ((obj2 instanceof Map) && ((Map) obj2).containsKey(this.b)) {
                    vd2Var.add(obj2);
                }
                i++;
            }
            oe2_a.g = vd2Var;
            return;
        }
        if (obj instanceof Map) {
            if (((Map) obj).get(this.b) == null) {
                obj = null;
            }
            oe2_a.g = obj;
        } else {
            if (!(obj instanceof oe2$e)) {
                p71.a();
                return;
            }
            List list2 = ((oe2$e) obj).a;
            while (i < list2.size()) {
                Object obj3 = list2.get(i);
                if ((obj3 instanceof Map) && ((Map) obj3).containsKey(this.b)) {
                    vd2Var.add(obj3);
                }
                i++;
            }
            if (oe2_a.d != null) {
                oe2_a.g = new oe2$e(vd2Var);
            } else {
                oe2_a.g = vd2Var;
            }
        }
    }

    @Override // defpackage.re2
    public boolean f(oe2$a oe2_a, Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return "?" + this.b;
    }
}
