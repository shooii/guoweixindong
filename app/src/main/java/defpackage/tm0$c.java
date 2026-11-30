package defpackage;

import com.google.common.collect.g0;
import com.google.common.collect.k;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class tm0$c extends tm0 {
    private static final long serialVersionUID = 0;

    public tm0$c(Comparable comparable) {
        super((Comparable) fw3.n(comparable));
    }

    @Override // defpackage.tm0
    public tm0 canonical(k kVar) {
        Comparable comparableLeastValueAbove = leastValueAbove(kVar);
        return comparableLeastValueAbove != null ? tm0.belowValue(comparableLeastValueAbove) : tm0.aboveAll();
    }

    @Override // defpackage.tm0, java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return super.compareTo((tm0) obj);
    }

    @Override // defpackage.tm0
    public void describeAsLowerBound(StringBuilder sb) {
        sb.append('(');
        sb.append(this.endpoint);
    }

    @Override // defpackage.tm0
    public void describeAsUpperBound(StringBuilder sb) {
        sb.append(this.endpoint);
        sb.append(']');
    }

    @Override // defpackage.tm0
    public Comparable greatestValueBelow(k kVar) {
        return this.endpoint;
    }

    @Override // defpackage.tm0
    public int hashCode() {
        return ~this.endpoint.hashCode();
    }

    @Override // defpackage.tm0
    public boolean isLessThan(Comparable comparable) {
        return g0.compareOrThrow(this.endpoint, comparable) < 0;
    }

    @Override // defpackage.tm0
    @CheckForNull
    public Comparable leastValueAbove(k kVar) {
        return kVar.next(this.endpoint);
    }

    public String toString() {
        return "/" + this.endpoint + "\\";
    }

    @Override // defpackage.tm0
    public qt typeAsLowerBound() {
        return qt.OPEN;
    }

    @Override // defpackage.tm0
    public qt typeAsUpperBound() {
        return qt.CLOSED;
    }

    @Override // defpackage.tm0
    public tm0 withLowerBoundType(qt qtVar, k kVar) {
        int i = tm0$a.a[qtVar.ordinal()];
        if (i == 1) {
            Comparable next = kVar.next(this.endpoint);
            return next == null ? tm0.belowAll() : tm0.belowValue(next);
        }
        if (i == 2) {
            return this;
        }
        mj5.a();
        return null;
    }

    @Override // defpackage.tm0
    public tm0 withUpperBoundType(qt qtVar, k kVar) {
        int i = tm0$a.a[qtVar.ordinal()];
        if (i == 1) {
            return this;
        }
        if (i == 2) {
            Comparable next = kVar.next(this.endpoint);
            return next == null ? tm0.aboveAll() : tm0.belowValue(next);
        }
        mj5.a();
        return null;
    }
}
