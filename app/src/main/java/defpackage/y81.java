package defpackage;

import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class y81 {
    public static y81 equals() {
        return y81$b.INSTANCE;
    }

    public static y81 identity() {
        return y81$d.INSTANCE;
    }

    public abstract boolean doEquivalent(Object obj, Object obj2);

    public abstract int doHash(Object obj);

    public final boolean equivalent(@CheckForNull Object obj, @CheckForNull Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return doEquivalent(obj, obj2);
    }

    public final jw3 equivalentTo(@CheckForNull Object obj) {
        return new y81$c(this, obj);
    }

    public final int hash(@CheckForNull Object obj) {
        if (obj == null) {
            return 0;
        }
        return doHash(obj);
    }

    public final <F> y81 onResultOf(uv1 uv1Var) {
        return new hw1(uv1Var, this);
    }

    public final <S> y81 pairwise() {
        return new gp3(this);
    }

    public final <S> y81$e wrap(S s) {
        return new y81$e(this, s, null);
    }
}
