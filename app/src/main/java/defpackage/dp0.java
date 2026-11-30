package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class dp0 implements a84 {
    public q34 a;
    public List b = new ArrayList();

    public dp0(q34 q34Var) {
        this.a = q34Var;
    }

    @Override // defpackage.a84
    public void a(z74 z74Var) {
        this.b.add(z74Var);
    }

    public w74 b(hq hqVar) {
        this.b.clear();
        try {
            q34 q34Var = this.a;
            return q34Var instanceof v23 ? ((v23) q34Var).d(hqVar) : q34Var.b(hqVar);
        } catch (Exception unused) {
            return null;
        } finally {
            this.a.reset();
        }
    }

    public w74 c(wp2 wp2Var) {
        return b(e(wp2Var));
    }

    public List d() {
        return new ArrayList(this.b);
    }

    public hq e(wp2 wp2Var) {
        return new hq(new x42(wp2Var));
    }
}
