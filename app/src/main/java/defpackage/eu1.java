package defpackage;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class eu1 {
    public static final eu1 a;
    public static final gu1 b;
    public static final gu1 c;

    static {
        eu1 eu1Var = new eu1();
        a = eu1Var;
        b = new fu1();
        c = eu1Var.b();
    }

    public static final void a(ws1 ws1Var, ws1 ws1Var2, boolean z, nd ndVar, boolean z2) {
        ws1Var.getClass();
        ws1Var2.getClass();
        ndVar.getClass();
        if (z) {
            ws1Var2.y();
        } else {
            ws1Var.y();
        }
    }

    public static final void c(nd ndVar, nd ndVar2) {
        ndVar.getClass();
        ndVar2.getClass();
        int size = ndVar.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (!ndVar2.containsKey((String) ndVar.j(size))) {
                ndVar.h(size);
            }
        }
    }

    public static final void d(List list, int i) {
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i);
        }
    }

    public final gu1 b() {
        try {
            return (gu1) hu1.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
