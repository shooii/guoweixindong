package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class v65 implements eh1 {
    public final hz3 a;
    public final hz3 b;
    public final hz3 c;
    public final hz3 d;
    public final hz3 e;
    public final hz3 f;
    public final hz3 g;

    public v65(hz3 hz3Var, hz3 hz3Var2, hz3 hz3Var3, hz3 hz3Var4, hz3 hz3Var5, hz3 hz3Var6, hz3 hz3Var7) {
        this.a = hz3Var;
        this.b = hz3Var2;
        this.c = hz3Var3;
        this.d = hz3Var4;
        this.e = hz3Var5;
        this.f = hz3Var6;
        this.g = hz3Var7;
    }

    public static v65 a(hz3 hz3Var, hz3 hz3Var2, hz3 hz3Var3, hz3 hz3Var4, hz3 hz3Var5, hz3 hz3Var6, hz3 hz3Var7) {
        return new v65(hz3Var, hz3Var2, hz3Var3, hz3Var4, hz3Var5, hz3Var6, hz3Var7);
    }

    public static u65 c(Context context, gm gmVar, v91 v91Var, nh5 nh5Var, Executor executor, ku4 ku4Var, hc0 hc0Var) {
        return new u65(context, gmVar, v91Var, nh5Var, executor, ku4Var, hc0Var);
    }

    public u65 b() {
        return c((Context) this.a.get(), (gm) this.b.get(), (v91) this.c.get(), (nh5) this.d.get(), (Executor) this.e.get(), (ku4) this.f.get(), (hc0) this.g.get());
    }

    @Override // defpackage.hz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
