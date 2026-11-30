package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class m81$d {
    public final y64 a;
    public final Executor b;

    public m81$d(y64 y64Var, Executor executor) {
        this.a = y64Var;
        this.b = executor;
    }

    public boolean equals(Object obj) {
        if (obj instanceof m81$d) {
            return this.a.equals(((m81$d) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
