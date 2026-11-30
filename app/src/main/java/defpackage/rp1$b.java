package defpackage;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class rp1$b implements Serializable, Comparator {
    private rp1$b() {
    }

    public int compare(pp1 pp1Var, pp1 pp1Var2) {
        return Float.compare(pp1Var.i(), pp1Var2.i());
    }

    public /* synthetic */ rp1$b(rp1$a rp1_a) {
        this();
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return compare((pp1) obj, (pp1) obj2);
    }
}
