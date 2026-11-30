package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class en0 implements e21$b {
    public final e81 a;
    public final Object b;
    public final jn3 c;

    public en0(e81 e81Var, Object obj, jn3 jn3Var) {
        this.a = e81Var;
        this.b = obj;
        this.c = jn3Var;
    }

    @Override // defpackage.e21$b
    public boolean a(File file) {
        return this.a.a(this.b, file, this.c);
    }
}
