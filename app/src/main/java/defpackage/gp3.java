package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class gp3 extends y81 implements Serializable {
    private static final long serialVersionUID = 1;
    final y81 elementEquivalence;

    public gp3(y81 y81Var) {
        this.elementEquivalence = (y81) fw3.n(y81Var);
    }

    public boolean doEquivalent(Iterable<Object> iterable, Iterable<Object> iterable2) {
        Iterator<Object> it = iterable.iterator();
        Iterator<Object> it2 = iterable2.iterator();
        while (it.hasNext() && it2.hasNext()) {
            if (!this.elementEquivalence.equivalent(it.next(), it2.next())) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public int doHash(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        int iHash = 78721;
        while (it.hasNext()) {
            iHash = (iHash * 24943) + this.elementEquivalence.hash(it.next());
        }
        return iHash;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof gp3) {
            return this.elementEquivalence.equals(((gp3) obj).elementEquivalence);
        }
        return false;
    }

    public int hashCode() {
        return this.elementEquivalence.hashCode() ^ 1185147655;
    }

    public String toString() {
        return this.elementEquivalence + ".pairwise()";
    }

    @Override // defpackage.y81
    public /* bridge */ /* synthetic */ int doHash(Object obj) {
        return doHash((Iterable<Object>) obj);
    }

    @Override // defpackage.y81
    public /* bridge */ /* synthetic */ boolean doEquivalent(Object obj, Object obj2) {
        return doEquivalent((Iterable<Object>) obj, (Iterable<Object>) obj2);
    }
}
