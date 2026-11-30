package defpackage;

import android.util.Size;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface y62 extends p34 {
    public static final bi0$a m = bi0$a.a("camerax.core.imageOutput.targetAspectRatio", ie.class);
    public static final bi0$a n;
    public static final bi0$a o;
    public static final bi0$a p;
    public static final bi0$a q;
    public static final bi0$a r;
    public static final bi0$a s;
    public static final bi0$a t;
    public static final bi0$a u;
    public static final bi0$a v;

    static {
        Class cls = Integer.TYPE;
        n = bi0$a.a("camerax.core.imageOutput.targetRotation", cls);
        o = bi0$a.a("camerax.core.imageOutput.appTargetRotation", cls);
        p = bi0$a.a("camerax.core.imageOutput.mirrorMode", cls);
        q = bi0$a.a("camerax.core.imageOutput.targetResolution", Size.class);
        r = bi0$a.a("camerax.core.imageOutput.defaultResolution", Size.class);
        s = bi0$a.a("camerax.core.imageOutput.maxResolution", Size.class);
        t = bi0$a.a("camerax.core.imageOutput.supportedResolutions", List.class);
        u = bi0$a.a("camerax.core.imageOutput.resolutionSelector", n64.class);
        v = bi0$a.a("camerax.core.imageOutput.customOrderedResolutions", List.class);
    }

    static void D(y62 y62Var) {
        boolean zX = y62Var.x();
        boolean z = y62Var.P(null) != null;
        if (zX && z) {
            xm5.a("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        } else if (y62Var.T(null) != null) {
            if (zX || z) {
                xm5.a("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    default int E(int i) {
        return ((Integer) b(n, Integer.valueOf(i))).intValue();
    }

    default List J(List list) {
        List list2 = (List) b(v, list);
        if (list2 != null) {
            return new ArrayList(list2);
        }
        return null;
    }

    default Size L(Size size) {
        return (Size) b(r, size);
    }

    default Size P(Size size) {
        return (Size) b(q, size);
    }

    default n64 T(n64 n64Var) {
        return (n64) b(u, n64Var);
    }

    default int c0(int i) {
        return ((Integer) b(p, Integer.valueOf(i))).intValue();
    }

    default Size i(Size size) {
        return (Size) b(s, size);
    }

    default List k(List list) {
        return (List) b(t, list);
    }

    default n64 l() {
        return (n64) d(u);
    }

    default int q(int i) {
        return ((Integer) b(o, Integer.valueOf(i))).intValue();
    }

    default boolean x() {
        return e(m);
    }

    default int z() {
        return ((Integer) d(m)).intValue();
    }
}
