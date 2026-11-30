package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class lw4 {
    public final uh1[] a;
    public final boolean b;
    public final int c;

    public lw4(uh1[] uh1VarArr, boolean z, int i) {
        this.a = uh1VarArr;
        boolean z2 = false;
        if (uh1VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static lw4$a a() {
        return new lw4$a(null);
    }

    public abstract void b(pa$b pa_b, mw4 mw4Var);

    public boolean c() {
        return this.b;
    }

    public final int d() {
        return this.c;
    }

    public final uh1[] e() {
        return this.a;
    }
}
