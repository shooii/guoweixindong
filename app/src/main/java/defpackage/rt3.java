package defpackage;

import com.google.common.collect.z;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class rt3 {
    public static Object[] a(Object[] objArr, int i, int i2, Object[] objArr2) {
        return Arrays.copyOfRange(objArr, i, i2, objArr2.getClass());
    }

    public static Object[] b(Object[] objArr, int i) {
        if (objArr.length != 0) {
            objArr = Arrays.copyOf(objArr, 0);
        }
        return Arrays.copyOf(objArr, i);
    }

    public static Map c(int i) {
        return fg0.createWithExpectedSize(i);
    }

    public static Set d(int i) {
        return gg0.createWithExpectedSize(i);
    }

    public static Map e() {
        return cg0.create();
    }

    public static Map f(int i) {
        return z.p(i);
    }

    public static cr2 g(cr2 cr2Var) {
        return cr2Var.l();
    }
}
