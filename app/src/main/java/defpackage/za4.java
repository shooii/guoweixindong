package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class za4 implements eh1 {
    public final hz3 a;
    public final hz3 b;
    public final hz3 c;
    public final hz3 d;

    public za4(hz3 hz3Var, hz3 hz3Var2, hz3 hz3Var3, hz3 hz3Var4) {
        this.a = hz3Var;
        this.b = hz3Var2;
        this.c = hz3Var3;
        this.d = hz3Var4;
    }

    public static za4 a(hz3 hz3Var, hz3 hz3Var2, hz3 hz3Var3, hz3 hz3Var4) {
        return new za4(hz3Var, hz3Var2, hz3Var3, hz3Var4);
    }

    public static ya4 c(hc0 hc0Var, hc0 hc0Var2, Object obj, Object obj2) {
        return new ya4(hc0Var, hc0Var2, (w91) obj, (md4) obj2);
    }

    public ya4 b() {
        return c((hc0) this.a.get(), (hc0) this.b.get(), this.c.get(), this.d.get());
    }

    @Override // defpackage.hz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
