package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class iw4 implements sk2 {
    public final Set a = Collections.newSetFromMap(new WeakHashMap());

    public void h() {
        this.a.clear();
    }

    public List i() {
        return b85.i(this.a);
    }

    public void j(dw4 dw4Var) {
        this.a.add(dw4Var);
    }

    public void k(dw4 dw4Var) {
        this.a.remove(dw4Var);
    }

    @Override // defpackage.sk2
    public void onDestroy() {
        Iterator it = b85.i(this.a).iterator();
        while (it.hasNext()) {
            ((dw4) it.next()).onDestroy();
        }
    }

    @Override // defpackage.sk2
    public void onStart() {
        Iterator it = b85.i(this.a).iterator();
        while (it.hasNext()) {
            ((dw4) it.next()).onStart();
        }
    }

    @Override // defpackage.sk2
    public void onStop() {
        Iterator it = b85.i(this.a).iterator();
        while (it.hasNext()) {
            ((dw4) it.next()).onStop();
        }
    }
}
