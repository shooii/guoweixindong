package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class kw3 {
    public static /* synthetic */ String a(String str, Iterable iterable) {
        return e(str, iterable);
    }

    public static jw3 b() {
        return kw3$c.ALWAYS_TRUE.withNarrowedType();
    }

    public static jw3 c(jw3 jw3Var, jw3 jw3Var2) {
        return new kw3$b(d((jw3) fw3.n(jw3Var), (jw3) fw3.n(jw3Var2)), null);
    }

    public static List d(jw3 jw3Var, jw3 jw3Var2) {
        return Arrays.asList(jw3Var, jw3Var2);
    }

    public static String e(String str, Iterable iterable) {
        StringBuilder sb = new StringBuilder("Predicates.");
        sb.append(str);
        sb.append('(');
        boolean z = true;
        for (Object obj : iterable) {
            if (!z) {
                sb.append(',');
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
