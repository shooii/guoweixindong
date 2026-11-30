package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hd4 implements eh1 {
    public final hz3 a;
    public final hz3 b;
    public final hz3 c;
    public final hz3 d;

    public hd4(hz3 hz3Var, hz3 hz3Var2, hz3 hz3Var3, hz3 hz3Var4) {
        this.a = hz3Var;
        this.b = hz3Var2;
        this.c = hz3Var3;
        this.d = hz3Var4;
    }

    public static hd4 a(hz3 hz3Var, hz3 hz3Var2, hz3 hz3Var3, hz3 hz3Var4) {
        return new hd4(hz3Var, hz3Var2, hz3Var3, hz3Var4);
    }

    public static nh5 c(Context context, v91 v91Var, bd4 bd4Var, hc0 hc0Var) {
        return (nh5) dw3.c(gd4.a(context, v91Var, bd4Var, hc0Var), "Cannot return null from a non-@Nullable @Provides method");
    }

    public nh5 b() {
        return c((Context) this.a.get(), (v91) this.b.get(), (bd4) this.c.get(), (hc0) this.d.get());
    }

    @Override // defpackage.hz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
