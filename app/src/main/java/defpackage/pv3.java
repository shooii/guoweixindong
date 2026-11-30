package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class pv3 {
    public static final int a = l14.b;
    public static final int b = l14.a;

    public static final void a(View view) {
        view.getClass();
        Iterator it = gb5.a(view).iterator();
        while (it.hasNext()) {
            c((View) it.next()).a();
        }
    }

    public static final void b(ViewGroup viewGroup) {
        viewGroup.getClass();
        Iterator it = cb5.a(viewGroup).iterator();
        while (it.hasNext()) {
            c((View) it.next()).a();
        }
    }

    public static final qv3 c(View view) {
        int i = a;
        qv3 qv3Var = (qv3) view.getTag(i);
        if (qv3Var != null) {
            return qv3Var;
        }
        qv3 qv3Var2 = new qv3();
        view.setTag(i, qv3Var2);
        return qv3Var2;
    }

    public static final void d(View view, boolean z) {
        view.getClass();
        view.setTag(b, Boolean.valueOf(z));
    }
}
