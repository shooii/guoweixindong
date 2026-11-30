package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lk0 {
    public final Set a = new CopyOnWriteArraySet();
    public volatile Context b;

    public final void a(ul3 ul3Var) {
        ul3Var.getClass();
        Context context = this.b;
        if (context != null) {
            ul3Var.a(context);
        }
        this.a.add(ul3Var);
    }

    public final void b() {
        this.b = null;
    }

    public final void c(Context context) {
        context.getClass();
        this.b = context;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ul3) it.next()).a(context);
        }
    }
}
