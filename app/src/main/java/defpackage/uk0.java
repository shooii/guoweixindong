package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class uk0 {
    public static final Set a = Collections.unmodifiableSet(EnumSet.of(a30.PASSIVE_FOCUSED, a30.PASSIVE_NOT_FOCUSED, a30.LOCKED_FOCUSED, a30.LOCKED_NOT_FOCUSED));
    public static final Set b = Collections.unmodifiableSet(EnumSet.of(c30.CONVERGED, c30.UNKNOWN));
    public static final Set c;
    public static final Set d;

    static {
        y20 y20Var = y20.CONVERGED;
        y20 y20Var2 = y20.FLASH_REQUIRED;
        y20 y20Var3 = y20.UNKNOWN;
        Set setUnmodifiableSet = Collections.unmodifiableSet(EnumSet.of(y20Var, y20Var2, y20Var3));
        c = setUnmodifiableSet;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) setUnmodifiableSet);
        enumSetCopyOf.remove(y20Var2);
        enumSetCopyOf.remove(y20Var3);
        d = Collections.unmodifiableSet(enumSetCopyOf);
    }

    public static boolean a(f30 f30Var, boolean z) {
        boolean z2 = f30Var.j() == z20.OFF || f30Var.j() == z20.UNKNOWN || a.contains(f30Var.h());
        boolean z3 = f30Var.g() == x20.OFF;
        boolean z4 = !z ? !(z3 || c.contains(f30Var.k())) : !(z3 || d.contains(f30Var.k()));
        boolean z5 = f30Var.e() == b30.OFF || b.contains(f30Var.i());
        wn2.a("ConvergenceUtils", "checkCaptureResult, AE=" + f30Var.k() + " AF =" + f30Var.h() + " AWB=" + f30Var.i());
        return z2 && z4 && z5;
    }
}
