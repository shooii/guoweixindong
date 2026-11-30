package defpackage;

import com.google.common.collect.k;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class tm0$b extends tm0 {
    private static final tm0$b INSTANCE = new tm0$b();
    private static final long serialVersionUID = 0;

    private tm0$b() {
        super("");
    }

    public static /* synthetic */ tm0$b access$100() {
        return INSTANCE;
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // defpackage.tm0, java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((tm0) obj);
    }

    @Override // defpackage.tm0
    public void describeAsLowerBound(StringBuilder sb) {
        throw new AssertionError();
    }

    @Override // defpackage.tm0
    public void describeAsUpperBound(StringBuilder sb) {
        sb.append("+∞)");
    }

    @Override // defpackage.tm0
    public Comparable<?> endpoint() {
        throw new IllegalStateException("range unbounded on this side");
    }

    @Override // defpackage.tm0
    public Comparable<?> greatestValueBelow(k kVar) {
        return kVar.maxValue();
    }

    @Override // defpackage.tm0
    public int hashCode() {
        return System.identityHashCode(this);
    }

    @Override // defpackage.tm0
    public boolean isLessThan(Comparable<?> comparable) {
        return false;
    }

    @Override // defpackage.tm0
    public Comparable<?> leastValueAbove(k kVar) {
        throw new AssertionError();
    }

    public String toString() {
        return "+∞";
    }

    @Override // defpackage.tm0
    public qt typeAsLowerBound() {
        throw new AssertionError("this statement should be unreachable");
    }

    @Override // defpackage.tm0
    public qt typeAsUpperBound() {
        throw new IllegalStateException();
    }

    @Override // defpackage.tm0
    public tm0 withLowerBoundType(qt qtVar, k kVar) {
        throw new AssertionError("this statement should be unreachable");
    }

    @Override // defpackage.tm0
    public tm0 withUpperBoundType(qt qtVar, k kVar) {
        throw new IllegalStateException();
    }

    @Override // defpackage.tm0
    public int compareTo(tm0 tm0Var) {
        return tm0Var == this ? 0 : 1;
    }
}
