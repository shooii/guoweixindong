package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fd4 implements eh1 {
    public final hz3 a;

    public fd4(hz3 hz3Var) {
        this.a = hz3Var;
    }

    public static bd4 a(hc0 hc0Var) {
        return (bd4) dw3.c(ed4.a(hc0Var), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static fd4 b(hz3 hz3Var) {
        return new fd4(hz3Var);
    }

    public bd4 c() {
        return a((hc0) this.a.get());
    }

    @Override // defpackage.hz3
    public /* bridge */ /* synthetic */ Object get() {
        return c();
    }
}
