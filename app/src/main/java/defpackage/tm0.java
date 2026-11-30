package defpackage;

import com.google.common.collect.g0;
import com.google.common.collect.k;
import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class tm0 implements Comparable, Serializable {
    private static final long serialVersionUID = 0;
    final Comparable endpoint;

    public tm0(Comparable comparable) {
        this.endpoint = comparable;
    }

    public static <C extends Comparable> tm0 aboveAll() {
        return tm0$b.access$100();
    }

    public static <C extends Comparable> tm0 aboveValue(C c) {
        return new tm0$c(c);
    }

    public static <C extends Comparable> tm0 belowAll() {
        return tm0$d.access$000();
    }

    public static <C extends Comparable> tm0 belowValue(C c) {
        return new tm0$e(c);
    }

    public int compareTo(tm0 tm0Var) {
        if (tm0Var == belowAll()) {
            return 1;
        }
        if (tm0Var == aboveAll()) {
            return -1;
        }
        int iCompareOrThrow = g0.compareOrThrow(this.endpoint, tm0Var.endpoint);
        return iCompareOrThrow != 0 ? iCompareOrThrow : Boolean.compare(this instanceof tm0$c, tm0Var instanceof tm0$c);
    }

    public abstract void describeAsLowerBound(StringBuilder sb);

    public abstract void describeAsUpperBound(StringBuilder sb);

    public Comparable endpoint() {
        return this.endpoint;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof tm0) {
            try {
                if (compareTo((tm0) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @CheckForNull
    public abstract Comparable greatestValueBelow(k kVar);

    public abstract int hashCode();

    public abstract boolean isLessThan(Comparable comparable);

    @CheckForNull
    public abstract Comparable leastValueAbove(k kVar);

    public abstract qt typeAsLowerBound();

    public abstract qt typeAsUpperBound();

    public abstract tm0 withLowerBoundType(qt qtVar, k kVar);

    public abstract tm0 withUpperBoundType(qt qtVar, k kVar);

    public tm0 canonical(k kVar) {
        return this;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((tm0) obj);
    }
}
