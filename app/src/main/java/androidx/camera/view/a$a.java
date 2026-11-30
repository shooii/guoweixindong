package androidx.camera.view;

import defpackage.kw1;
import defpackage.u20;
import defpackage.v40;
import defpackage.w40;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$a implements kw1 {
    public final /* synthetic */ List a;
    public final /* synthetic */ v40 b;
    public final /* synthetic */ a c;

    public a$a(a aVar, List list, v40 v40Var) {
        this.c = aVar;
        this.a = list;
        this.b = v40Var;
    }

    @Override // defpackage.kw1
    public void a(Throwable th) {
        this.c.e = null;
        if (this.a.isEmpty()) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((w40) this.b).r((u20) it.next());
        }
        this.a.clear();
    }

    public void b(Void r1) {
        this.c.e = null;
    }

    @Override // defpackage.kw1
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        b((Void) obj);
    }
}
