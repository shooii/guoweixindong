package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mh5 implements eh1 {
    public final hz3 a;
    public final hz3 b;
    public final hz3 c;
    public final hz3 d;

    public mh5(hz3 hz3Var, hz3 hz3Var2, hz3 hz3Var3, hz3 hz3Var4) {
        this.a = hz3Var;
        this.b = hz3Var2;
        this.c = hz3Var3;
        this.d = hz3Var4;
    }

    public static mh5 a(hz3 hz3Var, hz3 hz3Var2, hz3 hz3Var3, hz3 hz3Var4) {
        return new mh5(hz3Var, hz3Var2, hz3Var3, hz3Var4);
    }

    public static lh5 c(Executor executor, v91 v91Var, nh5 nh5Var, ku4 ku4Var) {
        return new lh5(executor, v91Var, nh5Var, ku4Var);
    }

    public lh5 b() {
        return c((Executor) this.a.get(), (v91) this.b.get(), (nh5) this.c.get(), (ku4) this.d.get());
    }

    @Override // defpackage.hz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
