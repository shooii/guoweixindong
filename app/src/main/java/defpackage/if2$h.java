package defpackage;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class if2$h extends if2 implements if2$d {
    public static final if2$h a = new if2$h();

    @Override // defpackage.if2
    public void a(xf2 xf2Var, oe2$a oe2_a) {
        c(oe2_a);
    }

    @Override // defpackage.if2
    public void c(oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (obj == null) {
            return;
        }
        Object obj2 = null;
        if (obj instanceof Collection) {
            for (Object obj3 : (Collection) obj) {
                if (obj3 != null && (obj2 == null || c55.d(obj2, obj3) > 0)) {
                    obj2 = obj3;
                }
            }
        } else if (obj instanceof Object[]) {
            for (Object obj4 : (Object[]) obj) {
                if (obj4 != null && (obj2 == null || c55.d(obj2, obj4) > 0)) {
                    obj2 = obj4;
                }
            }
        } else {
            if (!(obj instanceof oe2$e)) {
                p71.a();
                return;
            }
            for (Object obj5 : ((oe2$e) obj).a) {
                if (obj5 != null && (obj2 == null || c55.d(obj2, obj5) > 0)) {
                    obj2 = obj5;
                }
            }
        }
        oe2_a.g = obj2;
        oe2_a.h = true;
    }
}
