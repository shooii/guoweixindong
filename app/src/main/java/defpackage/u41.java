package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class u41 implements Runnable {
    public final /* synthetic */ a51 a;
    public final /* synthetic */ l51 b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ iy$a d;

    public /* synthetic */ u41(a51 a51Var, l51 l51Var, Map map, iy$a iy_a) {
        this.a = a51Var;
        this.b = l51Var;
        this.c = map;
        this.d = iy_a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a51.k(this.a, this.b, this.c, this.d);
    }
}
