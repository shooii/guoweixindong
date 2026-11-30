package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class if2$f extends if2 implements if2$d {
    public static final if2$f a = new if2$f();

    @Override // defpackage.if2
    public void a(xf2 xf2Var, oe2$a oe2_a) {
        if (oe2_a.b == null) {
            oe2_a.f = xf2Var.w1();
            oe2_a.h = true;
        }
        c(oe2_a);
    }

    @Override // defpackage.if2
    public void c(oe2$a oe2_a) {
        int size;
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (obj == null) {
            return;
        }
        if (obj instanceof Collection) {
            size = ((Collection) obj).size();
        } else if (obj.getClass().isArray()) {
            size = Array.getLength(obj);
        } else if (obj instanceof Map) {
            size = ((Map) obj).size();
        } else if (obj instanceof String) {
            size = ((String) obj).length();
        } else {
            size = obj instanceof oe2$e ? ((oe2$e) obj).a.size() : 1;
        }
        oe2_a.g = Integer.valueOf(size);
    }
}
