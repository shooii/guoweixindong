package defpackage;

import androidx.lifecycle.g;
import androidx.lifecycle.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class f3$c {
    public final g a;
    public final List b;

    public f3$c(g gVar) {
        gVar.getClass();
        this.a = gVar;
        this.b = new ArrayList();
    }

    public final void a(i iVar) {
        iVar.getClass();
        this.a.a(iVar);
        this.b.add(iVar);
    }

    public final void b() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            this.a.c((i) it.next());
        }
        this.b.clear();
    }
}
