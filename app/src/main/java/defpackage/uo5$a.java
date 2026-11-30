package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class uo5$a implements Runnable {
    public final /* synthetic */ uo5 a;

    public uo5$a(uo5 uo5Var) {
        this.a = uo5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kp5 kp5Var;
        try {
            uo5 uo5Var = this.a;
            if (uo5Var.f == null || (kp5Var = uo5Var.d) == null) {
                return;
            }
            un5.k(kp5Var.d());
        } catch (Throwable th) {
            xp5.h(th, "cl", "upwr");
        }
    }
}
