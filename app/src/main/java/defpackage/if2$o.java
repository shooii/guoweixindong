package defpackage;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class if2$o extends if2 implements if2$d {
    public static final if2$o a = new if2$o();

    public static Number f(Number number, Number number2) {
        boolean z = true;
        boolean z2 = (number instanceof Byte) || (number instanceof Short) || (number instanceof Integer) || (number instanceof Long);
        if (!(number2 instanceof Byte) && !(number2 instanceof Short) && !(number2 instanceof Integer) && !(number2 instanceof Long)) {
            z = false;
        }
        if (z2 && z) {
            return Long.valueOf(number.longValue() + number2.longValue());
        }
        he2.a("not support operation");
        return null;
    }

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
        Number numberF = 0;
        if (obj instanceof Collection) {
            for (Object obj2 : (Collection) obj) {
                if (obj2 != null) {
                    numberF = f(numberF, (Number) obj2);
                }
            }
        } else if (obj instanceof Object[]) {
            for (Object obj3 : (Object[]) obj) {
                if (obj3 != null) {
                    numberF = f(numberF, (Number) obj3);
                }
            }
        } else {
            if (!(obj instanceof oe2$e)) {
                p71.a();
                return;
            }
            for (Object obj4 : ((oe2$e) obj).a) {
                if (obj4 != null) {
                    numberF = f(numberF, (Number) obj4);
                }
            }
        }
        oe2_a.g = numberF;
        oe2_a.h = true;
    }
}
