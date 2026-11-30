package defpackage;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wm4 implements a74 {
    public final l31 a;
    public final od b;

    public wm4(l31 l31Var, od odVar) {
        this.a = l31Var;
        this.b = odVar;
    }

    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ boolean a(Object obj, jn3 jn3Var) {
        return d((InputStream) obj, jn3Var);
    }

    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ u64 b(Object obj, int i, int i2, jn3 jn3Var) {
        return c((InputStream) obj, i, i2, jn3Var);
    }

    public u64 c(InputStream inputStream, int i, int i2, jn3 jn3Var) {
        boolean z;
        d44 d44Var;
        if (inputStream instanceof d44) {
            d44Var = (d44) inputStream;
            z = false;
        } else {
            z = true;
            d44Var = new d44(inputStream, this.b);
        }
        ca1 ca1VarB = ca1.b(d44Var);
        try {
            return this.a.f(new nr2(ca1VarB), i, i2, jn3Var, new wm4$a(d44Var, ca1VarB));
        } finally {
            ca1VarB.e();
            if (z) {
                d44Var.e();
            }
        }
    }

    public boolean d(InputStream inputStream, jn3 jn3Var) {
        return this.a.p(inputStream);
    }
}
