package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class en {
    public final int a;
    public final boolean b;
    public final Executor c;

    public /* synthetic */ en(int i, boolean z, Executor executor, qi5 qi5Var, nv5 nv5Var) {
        this.a = i;
        this.b = z;
        this.c = executor;
    }

    public final int a() {
        return this.a;
    }

    public final qi5 b() {
        return null;
    }

    public final Executor c() {
        return this.c;
    }

    public final boolean d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof en)) {
            return false;
        }
        en enVar = (en) obj;
        return this.a == enVar.a && this.b == enVar.b && bi3.a(this.c, enVar.c) && bi3.a(null, null);
    }

    public int hashCode() {
        return bi3.b(Integer.valueOf(this.a), Boolean.valueOf(this.b), this.c, null);
    }
}
