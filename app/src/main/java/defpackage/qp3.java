package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class qp3 {
    public final List a;
    public final List b;
    public final j92 c;
    public final List d;

    public qp3(qp3$b qp3_b) {
        this.a = u21.l(qp3$b.a(qp3_b), qp3$b.b(qp3_b));
        j92 j92VarC = qp3$b.c(qp3_b);
        this.c = j92VarC;
        this.d = qp3$b.d(qp3_b);
        List listE = qp3$b.e(qp3_b);
        this.b = listE;
        j92VarC.a(new i92(listE, Collections.EMPTY_MAP));
    }

    public final u21 a() {
        return new u21(this.a, this.c, this.b);
    }

    public b53 b(String str) {
        if (str != null) {
            return c(a().u(str));
        }
        lj5.a("input must not be null");
        return null;
    }

    public final b53 c(b53 b53Var) {
        Iterator it = this.d.iterator();
        if (!it.hasNext()) {
            return b53Var;
        }
        ch5.a(it.next());
        throw null;
    }

    public /* synthetic */ qp3(qp3$b qp3_b, qp3$a qp3_a) {
        this(qp3_b);
    }
}
