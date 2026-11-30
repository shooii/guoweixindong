package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class v20$a extends u20 {
    public final List a = new ArrayList();

    public v20$a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u20 u20Var = (u20) it.next();
            if (!(u20Var instanceof v20$b)) {
                this.a.add(u20Var);
            }
        }
    }

    @Override // defpackage.u20
    public void a(int i) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((u20) it.next()).a(i);
        }
    }

    @Override // defpackage.u20
    public void b(int i, f30 f30Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((u20) it.next()).b(i, f30Var);
        }
    }

    @Override // defpackage.u20
    public void c(int i, w20 w20Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((u20) it.next()).c(i, w20Var);
        }
    }

    @Override // defpackage.u20
    public void d(int i) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((u20) it.next()).d(i);
        }
    }

    public List e() {
        return this.a;
    }
}
