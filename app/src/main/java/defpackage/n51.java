package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class n51 extends wy1 {
    public static final n51$a i = new n51$a(null);
    public static final l51 j;
    public final l51 g;
    public final li1 h;

    static {
        l51 l51Var = l51.d;
        l51Var.getClass();
        j = l51Var;
    }

    public n51(l51 l51Var) {
        l51Var.getClass();
        this.g = l51Var;
        this.h = li1.DYNAMIC_RANGE;
    }

    @Override // defpackage.wy1
    public li1 b() {
        return this.h;
    }

    @Override // defpackage.wy1
    public boolean c(w40 w40Var, lf4 lf4Var) {
        w40Var.getClass();
        lf4Var.getClass();
        Set setD = w40Var.d();
        setD.getClass();
        wn2.a("DynamicRangeFeature", "isSupportedIndividually: cameraInfoSupportedDynamicRanges = " + setD + ", this = " + this);
        if (!setD.contains(this.g)) {
            return false;
        }
        for (c75 c75Var : lf4Var.j()) {
            Set setA = c75Var.A(w40Var);
            wn2.a("DynamicRangeFeature", "isSupportedIndividually: useCaseSupportedDynamicRanges = " + setA + ", this = " + this + ", useCases = " + c75Var);
            if (setA != null && !setA.contains(this.g)) {
                return false;
            }
        }
        return true;
    }

    public final l51 e() {
        return this.g;
    }

    public String toString() {
        return "DynamicRangeFeature(dynamicRange=" + this.g + ')';
    }
}
