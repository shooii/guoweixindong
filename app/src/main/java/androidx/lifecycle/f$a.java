package androidx.lifecycle;

import defpackage.hb5;
import defpackage.nb5;
import defpackage.ob5;
import defpackage.tb4;
import defpackage.tb4$a;
import defpackage.yb4;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class f$a implements tb4$a {
    @Override // defpackage.tb4$a
    public void a(yb4 yb4Var) {
        yb4Var.getClass();
        if (!(yb4Var instanceof ob5)) {
            bl3.a("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ", yb4Var);
            return;
        }
        nb5 nb5VarI = ((ob5) yb4Var).i();
        tb4 tb4VarJ = yb4Var.j();
        Iterator it = nb5VarI.c().iterator();
        while (it.hasNext()) {
            hb5 hb5VarB = nb5VarI.b((String) it.next());
            if (hb5VarB != null) {
                f.a(hb5VarB, tb4VarJ, yb4Var.getLifecycle());
            }
        }
        if (nb5VarI.c().isEmpty()) {
            return;
        }
        tb4VarJ.d(f$a.class);
    }
}
