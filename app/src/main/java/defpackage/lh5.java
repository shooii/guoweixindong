package defpackage;

import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lh5 {
    public final Executor a;
    public final v91 b;
    public final nh5 c;
    public final ku4 d;

    public lh5(Executor executor, v91 v91Var, nh5 nh5Var, ku4 ku4Var) {
        this.a = executor;
        this.b = v91Var;
        this.c = nh5Var;
        this.d = ku4Var;
    }

    public static /* synthetic */ Object b(lh5 lh5Var) {
        Iterator it = lh5Var.b.v().iterator();
        while (it.hasNext()) {
            lh5Var.c.a((q35) it.next(), 1);
        }
        return null;
    }

    public static /* synthetic */ void c(lh5 lh5Var) {
        lh5Var.d.a(kh5.a(lh5Var));
    }

    public void a() {
        this.a.execute(jh5.a(this));
    }
}
