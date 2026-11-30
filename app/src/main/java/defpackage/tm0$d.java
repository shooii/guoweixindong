package defpackage;

import com.google.common.collect.k;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class tm0$d extends tm0 {
    private static final tm0$d INSTANCE = new tm0$d();
    private static final long serialVersionUID = 0;

    private tm0$d() {
        super("");
    }

    public static /* synthetic */ tm0$d access$000() {
        return INSTANCE;
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // defpackage.tm0
    public tm0 canonical(k kVar) {
        try {
            return tm0.belowValue(kVar.minValue());
        } catch (NoSuchElementException unused) {
            return this;
        }
    }

    @Override // defpackage.tm0, java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((tm0) obj);
    }

    @Override // defpackage.tm0
    public void describeAsLowerBound(StringBuilder sb) {
        sb.append("(-∞");
    }

    @Override // defpackage.tm0
    public void describeAsUpperBound(StringBuilder sb) {
        throw new AssertionError();
    }

    @Override // defpackage.tm0
    public Comparable<?> endpoint() {
        throw new IllegalStateException("range unbounded on this side");
    }

    @Override // defpackage.tm0
    public Comparable<?> greatestValueBelow(k kVar) {
        throw new AssertionError();
    }

    @Override // defpackage.tm0
    public int hashCode() {
        return System.identityHashCode(this);
    }

    @Override // defpackage.tm0
    public boolean isLessThan(Comparable<?> comparable) {
        return true;
    }

    @Override // defpackage.tm0
    public Comparable<?> leastValueAbove(k kVar) {
        return kVar.minValue();
    }

    public String toString() {
        return "-∞";
    }

    @Override // defpackage.tm0
    public qt typeAsLowerBound() {
        throw new IllegalStateException();
    }

    @Override // defpackage.tm0
    public qt typeAsUpperBound() {
        throw new AssertionError("this statement should be unreachable");
    }

    @Override // defpackage.tm0
    public tm0 withLowerBoundType(qt qtVar, k kVar) {
        throw new IllegalStateException();
    }

    @Override // defpackage.tm0
    public tm0 withUpperBoundType(qt qtVar, k kVar) {
        throw new AssertionError("this statement should be unreachable");
    }

    @Override // defpackage.tm0
    public int compareTo(tm0 tm0Var) {
        return tm0Var == this ? 0 : -1;
    }
}
