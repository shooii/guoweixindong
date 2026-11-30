package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jl0 implements eh1 {
    public final hz3 a;
    public final hz3 b;
    public final hz3 c;

    public jl0(hz3 hz3Var, hz3 hz3Var2, hz3 hz3Var3) {
        this.a = hz3Var;
        this.b = hz3Var2;
        this.c = hz3Var3;
    }

    public static jl0 a(hz3 hz3Var, hz3 hz3Var2, hz3 hz3Var3) {
        return new jl0(hz3Var, hz3Var2, hz3Var3);
    }

    public static il0 c(Context context, hc0 hc0Var, hc0 hc0Var2) {
        return new il0(context, hc0Var, hc0Var2);
    }

    public il0 b() {
        return c((Context) this.a.get(), (hc0) this.b.get(), (hc0) this.c.get());
    }

    @Override // defpackage.hz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
