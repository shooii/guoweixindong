package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zx2 implements eh1 {
    public final hz3 a;
    public final hz3 b;

    public zx2(hz3 hz3Var, hz3 hz3Var2) {
        this.a = hz3Var;
        this.b = hz3Var2;
    }

    public static zx2 a(hz3 hz3Var, hz3 hz3Var2) {
        return new zx2(hz3Var, hz3Var2);
    }

    public static yx2 c(Context context, Object obj) {
        return new yx2(context, (il0) obj);
    }

    public yx2 b() {
        return c((Context) this.a.get(), this.b.get());
    }

    @Override // defpackage.hz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
