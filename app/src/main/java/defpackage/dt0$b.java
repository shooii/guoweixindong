package defpackage;

import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dt0$b {
    public boolean d;
    public final HashMap a = new HashMap();
    public UUID b = ev.d;
    public va1$c c = vu1.d;
    public int[] e = new int[0];
    public boolean f = true;
    public nm2 g = new wt0();
    public long h = 300000;

    public dt0 a(bu2 bu2Var) {
        return new dt0(this.b, this.c, bu2Var, this.a, this.d, this.e, this.f, this.g, this.h, null);
    }

    public dt0$b b(nm2 nm2Var) {
        this.g = (nm2) fw3.n(nm2Var);
        return this;
    }

    public dt0$b c(boolean z) {
        this.d = z;
        return this;
    }

    public dt0$b d(boolean z) {
        this.f = z;
        return this;
    }

    public dt0$b e(int... iArr) {
        for (int i : iArr) {
            boolean z = true;
            if (i != 2 && i != 1) {
                z = false;
            }
            fw3.d(z);
        }
        this.e = (int[]) iArr.clone();
        return this;
    }

    public dt0$b f(UUID uuid, va1$c va1_c) {
        this.b = (UUID) fw3.n(uuid);
        this.c = (va1$c) fw3.n(va1_c);
        return this;
    }
}
