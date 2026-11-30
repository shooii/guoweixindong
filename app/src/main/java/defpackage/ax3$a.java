package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ax3$a implements Comparator {
    public final /* synthetic */ xi4 a;
    public final /* synthetic */ ax3 b;

    public ax3$a(ax3 ax3Var, xi4 xi4Var) {
        this.b = ax3Var;
        this.a = xi4Var;
    }

    public int a(xi4 xi4Var, xi4 xi4Var2) {
        return Float.compare(this.b.c(xi4Var2, this.a), this.b.c(xi4Var, this.a));
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return a((xi4) obj, (xi4) obj2);
    }
}
