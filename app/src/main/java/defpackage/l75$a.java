package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class l75$a {
    public /* synthetic */ l75$a(ts0 ts0Var) {
        this();
    }

    public final li1 a(c75 c75Var) {
        Object next;
        c75Var.getClass();
        Iterator it = li1.getEntries().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (l75.Companion.d((li1) next, c75Var)) {
                return (li1) next;
            }
        }
        next = null;
        return (li1) next;
    }

    public final l75 b(c75 c75Var) {
        c75Var.getClass();
        if (c75Var instanceof ww3) {
            return l75.PREVIEW;
        }
        if (c75Var instanceof i62) {
            return l75.IMAGE_CAPTURE;
        }
        if (q60.d0(c75Var)) {
            return l75.VIDEO_CAPTURE;
        }
        return c75Var instanceof jn4 ? l75.STREAM_SHARING : l75.UNDEFINED;
    }

    public final l75 c(j75 j75Var) {
        j75Var.getClass();
        int i = l75$a$a.a[j75Var.S().ordinal()];
        if (i == 1) {
            return l75.IMAGE_CAPTURE;
        }
        if (i == 2) {
            return l75.PREVIEW;
        }
        if (i != 3) {
            return i != 4 ? l75.UNDEFINED : l75.STREAM_SHARING;
        }
        return l75.VIDEO_CAPTURE;
    }

    public final boolean d(li1 li1Var, c75 c75Var) {
        int i = l75$a$a.b[li1Var.ordinal()];
        if (i == 1) {
            return e(c75Var);
        }
        if (i == 2) {
            return f(c75Var);
        }
        if (i == 3) {
            return h(c75Var);
        }
        if (i == 4) {
            return g(c75Var);
        }
        throw new a53();
    }

    public final boolean e(c75 c75Var) {
        return c75Var.e().K();
    }

    public final boolean f(c75 c75Var) {
        return c75Var.e().b0();
    }

    public final boolean g(c75 c75Var) {
        return c75Var.e().e(k62.T);
    }

    public final boolean h(c75 c75Var) {
        return c75Var.e().e(j75.K) || c75Var.e().e(j75.L);
    }

    public l75$a() {
    }
}
