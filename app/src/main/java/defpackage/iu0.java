package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class iu0 implements eh1 {
    public final hz3 a;
    public final hz3 b;
    public final hz3 c;
    public final hz3 d;
    public final hz3 e;

    public iu0(hz3 hz3Var, hz3 hz3Var2, hz3 hz3Var3, hz3 hz3Var4, hz3 hz3Var5) {
        this.a = hz3Var;
        this.b = hz3Var2;
        this.c = hz3Var3;
        this.d = hz3Var4;
        this.e = hz3Var5;
    }

    public static iu0 a(hz3 hz3Var, hz3 hz3Var2, hz3 hz3Var3, hz3 hz3Var4, hz3 hz3Var5) {
        return new iu0(hz3Var, hz3Var2, hz3Var3, hz3Var4, hz3Var5);
    }

    public static hu0 c(Executor executor, gm gmVar, nh5 nh5Var, v91 v91Var, ku4 ku4Var) {
        return new hu0(executor, gmVar, nh5Var, v91Var, ku4Var);
    }

    public hu0 b() {
        return c((Executor) this.a.get(), (gm) this.b.get(), (nh5) this.c.get(), (v91) this.d.get(), (ku4) this.e.get());
    }

    @Override // defpackage.hz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
