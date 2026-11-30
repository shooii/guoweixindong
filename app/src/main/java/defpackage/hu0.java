package defpackage;

import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hu0 implements ad4 {
    public static final Logger f = Logger.getLogger(w35.class.getName());
    public final nh5 a;
    public final Executor b;
    public final gm c;
    public final v91 d;
    public final ku4 e;

    public hu0(Executor executor, gm gmVar, nh5 nh5Var, v91 v91Var, ku4 ku4Var) {
        this.b = executor;
        this.c = gmVar;
        this.a = nh5Var;
        this.d = v91Var;
        this.e = ku4Var;
    }

    public static /* synthetic */ Object b(hu0 hu0Var, q35 q35Var, q91 q91Var) {
        hu0Var.d.N(q35Var, q91Var);
        hu0Var.a.a(q35Var, 1);
        return null;
    }

    public static /* synthetic */ void c(hu0 hu0Var, q35 q35Var, z35 z35Var, q91 q91Var) {
        try {
            p35 p35Var = hu0Var.c.get(q35Var.b());
            if (p35Var == null) {
                String str = String.format("Transport backend '%s' is not registered", q35Var.b());
                f.warning(str);
                z35Var.a(new IllegalArgumentException(str));
            } else {
                hu0Var.e.a(gu0.a(hu0Var, q35Var, p35Var.a(q91Var)));
                z35Var.a(null);
            }
        } catch (Exception e) {
            f.warning("Error scheduling event " + e.getMessage());
            z35Var.a(e);
        }
    }

    @Override // defpackage.ad4
    public void a(q35 q35Var, q91 q91Var, z35 z35Var) {
        this.b.execute(fu0.a(this, q35Var, z35Var, q91Var));
    }
}
