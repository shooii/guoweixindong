package defpackage;

import android.net.Uri;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ht0 implements h41 {
    public final Object a = new Object();
    public eu2$f b;
    public f41 c;
    public pn0$a d;
    public String e;
    public nm2 f;

    @Override // defpackage.h41
    public f41 a(eu2 eu2Var) {
        f41 f41Var;
        fw3.n(eu2Var.b);
        eu2$f eu2_f = eu2Var.b.c;
        if (eu2_f == null) {
            return f41.a;
        }
        synchronized (this.a) {
            try {
                if (!eu2_f.equals(this.b)) {
                    this.b = eu2_f;
                    this.c = b(eu2_f);
                }
                f41Var = (f41) fw3.n(this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return f41Var;
    }

    public final f41 b(eu2$f eu2_f) {
        pn0$a pn0_aD = this.d;
        if (pn0_aD == null) {
            pn0_aD = new qt0$b().d(this.e);
        }
        Uri uri = eu2_f.c;
        o42 o42Var = new o42(uri == null ? null : uri.toString(), eu2_f.h, pn0_aD);
        e65 it = eu2_f.e.entrySet().iterator();
        while (it.hasNext()) {
            Map$Entry map$Entry = (Map$Entry) it.next();
            o42Var.c((String) map$Entry.getKey(), (String) map$Entry.getValue());
        }
        dt0$b dt0_bE = new dt0$b().f(eu2_f.a, vu1.d).c(eu2_f.f).d(eu2_f.g).e(qc2.n(eu2_f.j));
        nm2 nm2Var = this.f;
        if (nm2Var != null) {
            dt0_bE.b(nm2Var);
        }
        dt0 dt0VarA = dt0_bE.a(o42Var);
        dt0VarA.E(0, eu2_f.a());
        return dt0VarA;
    }
}
