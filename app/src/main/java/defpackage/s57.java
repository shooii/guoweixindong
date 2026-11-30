package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class s57 {
    public t57 a;
    public Integer b;

    public static /* bridge */ /* synthetic */ t57 c(s57 s57Var) {
        return s57Var.a;
    }

    public static /* bridge */ /* synthetic */ Integer e(s57 s57Var) {
        return s57Var.b;
    }

    public final s57 a(t57 t57Var) {
        this.a = t57Var;
        return this;
    }

    public final s57 b(Integer num) {
        this.b = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final v57 d() {
        return new v57(this, null);
    }
}
