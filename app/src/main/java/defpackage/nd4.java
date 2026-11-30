package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nd4 implements eh1 {
    public final hz3 a;
    public final hz3 b;
    public final hz3 c;

    public nd4(hz3 hz3Var, hz3 hz3Var2, hz3 hz3Var3) {
        this.a = hz3Var;
        this.b = hz3Var2;
        this.c = hz3Var3;
    }

    public static nd4 a(hz3 hz3Var, hz3 hz3Var2, hz3 hz3Var3) {
        return new nd4(hz3Var, hz3Var2, hz3Var3);
    }

    public static md4 c(Context context, String str, int i) {
        return new md4(context, str, i);
    }

    public md4 b() {
        return c((Context) this.a.get(), (String) this.b.get(), ((Integer) this.c.get()).intValue());
    }

    @Override // defpackage.hz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
