package defpackage;

import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wc5$a extends u20 {
    public final WeakReference a;

    public wc5$a(wc5 wc5Var) {
        this.a = new WeakReference(wc5Var);
    }

    @Override // defpackage.u20
    public void b(int i, f30 f30Var) {
        wc5 wc5Var = (wc5) this.a.get();
        if (wc5Var != null) {
            Iterator it = wc5Var.a.iterator();
            while (it.hasNext()) {
                wc5.P(f30Var, ((c75) it.next()).z(), i);
            }
        }
    }
}
