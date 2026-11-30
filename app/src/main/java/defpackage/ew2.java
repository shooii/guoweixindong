package defpackage;

import androidx.lifecycle.l;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ew2 extends f33 {
    public cb4 l = new cb4();

    @Override // androidx.lifecycle.l
    public void j() {
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            ((ew2$a) ((Map$Entry) it.next()).getValue()).a();
        }
    }

    @Override // androidx.lifecycle.l
    public void k() {
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            ((ew2$a) ((Map$Entry) it.next()).getValue()).b();
        }
    }

    public void o(l lVar, aj3 aj3Var) {
        if (lVar == null) {
            lj5.a("source cannot be null");
            return;
        }
        ew2$a ew2_a = new ew2$a(lVar, aj3Var);
        ew2$a ew2_a2 = (ew2$a) this.l.h(lVar, ew2_a);
        if (ew2_a2 != null && ew2_a2.b != aj3Var) {
            xm5.a("This source was already added with the different observer");
        } else if (ew2_a2 == null && g()) {
            ew2_a.a();
        }
    }

    public void p(l lVar) {
        ew2$a ew2_a = (ew2$a) this.l.i(lVar);
        if (ew2_a != null) {
            ew2_a.b();
        }
    }
}
