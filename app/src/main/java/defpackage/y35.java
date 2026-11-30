package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class y35 implements eh1 {
    public final hz3 a;
    public final hz3 b;
    public final hz3 c;
    public final hz3 d;
    public final hz3 e;

    public y35(hz3 hz3Var, hz3 hz3Var2, hz3 hz3Var3, hz3 hz3Var4, hz3 hz3Var5) {
        this.a = hz3Var;
        this.b = hz3Var2;
        this.c = hz3Var3;
        this.d = hz3Var4;
        this.e = hz3Var5;
    }

    public static y35 a(hz3 hz3Var, hz3 hz3Var2, hz3 hz3Var3, hz3 hz3Var4, hz3 hz3Var5) {
        return new y35(hz3Var, hz3Var2, hz3Var3, hz3Var4, hz3Var5);
    }

    public static w35 c(hc0 hc0Var, hc0 hc0Var2, ad4 ad4Var, u65 u65Var, lh5 lh5Var) {
        return new w35(hc0Var, hc0Var2, ad4Var, u65Var, lh5Var);
    }

    public w35 b() {
        return c((hc0) this.a.get(), (hc0) this.b.get(), (ad4) this.c.get(), (u65) this.d.get(), (lh5) this.e.get());
    }

    @Override // defpackage.hz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
