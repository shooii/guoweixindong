package defpackage;

import com.google.common.collect.p;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dt0$g implements ct0$a {
    public final Set a = new HashSet();
    public ct0 b;
    public final /* synthetic */ dt0 c;

    public dt0$g(dt0 dt0Var) {
        this.c = dt0Var;
    }

    @Override // defpackage.ct0$a
    public void a(Exception exc, boolean z) {
        this.b = null;
        p pVarCopyOf = p.copyOf(this.a);
        this.a.clear();
        e65 it = pVarCopyOf.iterator();
        while (it.hasNext()) {
            ((ct0) it.next()).F(exc, z);
        }
    }

    @Override // defpackage.ct0$a
    public void b() {
        this.b = null;
        p pVarCopyOf = p.copyOf(this.a);
        this.a.clear();
        e65 it = pVarCopyOf.iterator();
        while (it.hasNext()) {
            ((ct0) it.next()).E();
        }
    }

    @Override // defpackage.ct0$a
    public void c(ct0 ct0Var) {
        this.a.add(ct0Var);
        if (this.b != null) {
            return;
        }
        this.b = ct0Var;
        ct0Var.J();
    }

    public void d(ct0 ct0Var) {
        this.a.remove(ct0Var);
        if (this.b == ct0Var) {
            this.b = null;
            if (this.a.isEmpty()) {
                return;
            }
            ct0 ct0Var2 = (ct0) this.a.iterator().next();
            this.b = ct0Var2;
            ct0Var2.J();
        }
    }
}
