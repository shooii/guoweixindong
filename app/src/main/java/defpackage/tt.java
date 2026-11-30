package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class tt {
    public final fx4 a;
    public final int b;
    public final boolean c;
    public final tt d;
    public final ix0 e;
    public boolean f = true;
    public boolean g = false;

    public tt(fx4 fx4Var, int i, tt ttVar, ix0 ix0Var, boolean z) {
        this.a = fx4Var;
        this.b = i;
        this.c = z;
        this.d = ttVar;
        this.e = ix0Var;
    }

    public static tt a(fx4 fx4Var, int i, tt ttVar, ix0 ix0Var) {
        return new tt(fx4Var, i, ttVar, ix0Var, true);
    }

    public static tt b(fx4 fx4Var, int i, tt ttVar, ix0 ix0Var) {
        return new tt(fx4Var, i, ttVar, ix0Var, false);
    }
}
