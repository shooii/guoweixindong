package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class x94 {
    public final Map a;
    public final iz3 b;

    public x94(jz0 jz0Var, iz3 iz3Var) {
        this.a = jz0Var;
        this.b = iz3Var;
    }

    public u94 a(String str) {
        iz0 iz0Var = (iz0) this.a.get(str);
        if (iz0Var != null) {
            return iz0Var.a();
        }
        synchronized (this.a) {
            try {
                iz0 iz0Var2 = (iz0) this.a.get(str);
                if (iz0Var2 != null) {
                    return iz0Var2.a();
                }
                iz0 iz0VarBuild = ((iz0$a) this.b.get()).a(str).build();
                u94 u94VarA = iz0VarBuild.a();
                this.a.put(str, iz0VarBuild);
                return u94VarA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
